/**
 * NovaSure Insurance API Gateway
 * 
 * Modern REST API gateway that sits in front of legacy COBOL mainframe system.
 * Implements the strangler fig pattern - gradually replacing COBOL with modern
 * microservices while keeping the mainframe operational.
 * 
 * Started: 2023-06-15 by Sarah Chen
 * Last Modified: 2026-04-20 by Mike Johnson
 * 
 * Architecture:
 * - Express.js REST API
 * - JWT authentication for all consumers
 * - Rate limiting per consumer type
 * - Request/response transformation for COBOL compatibility
 * - Circuit breaker for COBOL backend failures
 * - Comprehensive logging and monitoring
 * 
 * Downstream Consumers (6):
 * 1. BillingSystem - High volume, needs fast response
 * 2. FraudDetection - Real-time fraud checks
 * 3. PolicyManagement - Policy CRUD operations
 * 4. CustomerPortal - End-user facing, needs good UX
 * 5. ReportingEngine - Batch queries, can be slower
 * 6. ComplianceChecker - Regulatory compliance checks
 */

require('dotenv').config();
require('express-async-errors');

const express = require('express');
const helmet = require('helmet');
const cors = require('cors');
const compression = require('compression');
const { v4: uuidv4 } = require('uuid');

// Middleware
const authMiddleware = require('./middleware/auth');
const rateLimiterMiddleware = require('./middleware/rateLimiter');
const loggerMiddleware = require('./middleware/logger');
const logger = require('./middleware/logger').logger;

// Routes
const claimRoutes = require('./routes/claimRoutes');
const policyRoutes = require('./routes/policyRoutes');
const healthRoutes = require('./routes/healthRoutes');

// Configuration
const PORT = process.env.PORT || 3000;
const NODE_ENV = process.env.NODE_ENV || 'development';
const COBOL_BACKEND_URL = process.env.COBOL_BACKEND_URL || 'http://mainframe-proxy.novasure.com:8080';
const SPRING_BOOT_URL = process.env.SPRING_BOOT_URL || 'http://localhost:8081';

// Initialize Express app
const app = express();

// Trust proxy - we're behind NovaSure's load balancer
app.set('trust proxy', 1);

// Security middleware - helmet protects against common vulnerabilities
app.use(helmet({
  contentSecurityPolicy: {
    directives: {
      defaultSrc: ["'self'"],
      styleSrc: ["'self'", "'unsafe-inline'"],
      scriptSrc: ["'self'"],
      imgSrc: ["'self'", "data:", "https:"],
    },
  },
  hsts: {
    maxAge: 31536000,
    includeSubDomains: true,
    preload: true
  }
}));

// CORS - only allow NovaSure internal domains
// CustomerPortal runs on portal.novasure.com
// BillingSystem runs on billing.novasure.internal
// Other consumers are service-to-service (no CORS needed)
const corsOptions = {
  origin: function (origin, callback) {
    const allowedOrigins = [
      'https://portal.novasure.com',
      'https://portal-sit.novasure.com',
      'https://portal-dev.novasure.com',
      'http://localhost:3001', // Local development
      'http://localhost:4200'  // Angular dev server
    ];
    
    // Allow requests with no origin (like mobile apps or Postman)
    if (!origin) return callback(null, true);
    
    if (allowedOrigins.indexOf(origin) !== -1) {
      callback(null, true);
    } else {
      logger.warn(`CORS blocked request from origin: ${origin}`);
      callback(new Error('Not allowed by CORS'));
    }
  },
  credentials: true,
  methods: ['GET', 'POST', 'PUT', 'DELETE', 'OPTIONS'],
  allowedHeaders: ['Content-Type', 'Authorization', 'X-Consumer-ID', 'X-Correlation-ID'],
  exposedHeaders: ['X-RateLimit-Limit', 'X-RateLimit-Remaining', 'X-RateLimit-Reset']
};

app.use(cors(corsOptions));

// Compression - reduce response size
app.use(compression());

// Body parsing middleware
app.use(express.json({ limit: '10mb' }));
app.use(express.urlencoded({ extended: true, limit: '10mb' }));

// Add correlation ID to every request for distributed tracing
app.use((req, res, next) => {
  req.correlationId = req.headers['x-correlation-id'] || uuidv4();
  res.setHeader('X-Correlation-ID', req.correlationId);
  next();
});

// Request logging middleware
app.use(loggerMiddleware);

// Health check routes (no auth required - used by load balancer)
app.use('/health', healthRoutes);

// API version info (no auth required)
app.get('/api/version', (req, res) => {
  res.json({
    service: 'NovaSure API Gateway',
    version: '2.3.1',
    environment: NODE_ENV,
    uptime: process.uptime(),
    timestamp: new Date().toISOString(),
    backends: {
      cobol: COBOL_BACKEND_URL,
      springBoot: SPRING_BOOT_URL
    },
    // Note: COBOL backend is the source of truth for claim processing
    // Spring Boot service handles modern features like document management
    note: 'Strangler fig pattern in progress - gradually migrating from COBOL'
  });
});

// Apply authentication to all API routes
app.use('/api', authMiddleware);

// Apply rate limiting to all API routes
app.use('/api', rateLimiterMiddleware);

// Mount API routes
app.use('/api/v2/claims', claimRoutes);
app.use('/api/v2/policies', policyRoutes);

// Root endpoint
app.get('/', (req, res) => {
  res.json({
    message: 'NovaSure Insurance API Gateway',
    version: '2.3.1',
    documentation: '/api/docs',
    health: '/health',
    status: 'operational'
  });
});

// 404 handler - route not found
app.use((req, res) => {
  logger.warn(`404 - Route not found: ${req.method} ${req.originalUrl}`, {
    correlationId: req.correlationId,
    consumer: req.consumer?.id
  });
  
  res.status(404).json({
    error: 'Not Found',
    message: `Route ${req.method} ${req.originalUrl} not found`,
    timestamp: new Date().toISOString(),
    correlationId: req.correlationId
  });
});

// Global error handler
app.use((err, req, res, next) => {
  // Log the error with full context
  logger.error('Unhandled error', {
    error: err.message,
    stack: err.stack,
    correlationId: req.correlationId,
    consumer: req.consumer?.id,
    method: req.method,
    url: req.originalUrl,
    body: req.body
  });

  // Don't leak error details in production
  const isDevelopment = NODE_ENV === 'development';
  
  // Determine status code
  const statusCode = err.statusCode || err.status || 500;
  
  // Send error response
  res.status(statusCode).json({
    error: err.name || 'Internal Server Error',
    message: isDevelopment ? err.message : 'An unexpected error occurred',
    correlationId: req.correlationId,
    timestamp: new Date().toISOString(),
    ...(isDevelopment && { stack: err.stack })
  });
});

// Start server
let server;

function startServer() {
  server = app.listen(PORT, () => {
    logger.info(`🚀 NovaSure API Gateway started`, {
      port: PORT,
      environment: NODE_ENV,
      nodeVersion: process.version,
      pid: process.pid,
      cobolBackend: COBOL_BACKEND_URL,
      springBootBackend: SPRING_BOOT_URL
    });
    
    logger.info('📋 Supported consumers:', {
      consumers: [
        'BillingSystem (1000 req/min)',
        'FraudDetection (500 req/min)',
        'PolicyManagement (300 req/min)',
        'CustomerPortal (100 req/min)',
        'ReportingEngine (200 req/min)',
        'ComplianceChecker (150 req/min)'
      ]
    });
    
    // Log COBOL batch window schedule
    logger.info('⏰ COBOL Batch Window: 02:00-04:00 AM EST daily', {
      note: 'During batch window, requests will be queued or return cached data'
    });
  });
}

// Graceful shutdown handling
function gracefulShutdown(signal) {
  logger.info(`${signal} received, starting graceful shutdown...`);
  
  // Stop accepting new connections
  server.close(() => {
    logger.info('HTTP server closed');
    
    // Close database connections, Redis, etc.
    // TODO: Add cleanup for Redis connection pool
    // TODO: Add cleanup for any open COBOL connections
    
    logger.info('Graceful shutdown complete');
    process.exit(0);
  });
  
  // Force shutdown after 30 seconds
  setTimeout(() => {
    logger.error('Forced shutdown after timeout');
    process.exit(1);
  }, 30000);
}

// Handle shutdown signals
process.on('SIGTERM', () => gracefulShutdown('SIGTERM'));
process.on('SIGINT', () => gracefulShutdown('SIGINT'));

// Handle uncaught exceptions
process.on('uncaughtException', (err) => {
  logger.error('Uncaught Exception', {
    error: err.message,
    stack: err.stack
  });
  
  // In production, we should restart the process
  if (NODE_ENV === 'production') {
    gracefulShutdown('UNCAUGHT_EXCEPTION');
  }
});

// Handle unhandled promise rejections
process.on('unhandledRejection', (reason, promise) => {
  logger.error('Unhandled Promise Rejection', {
    reason: reason,
    promise: promise
  });
  
  // In production, we should restart the process
  if (NODE_ENV === 'production') {
    gracefulShutdown('UNHANDLED_REJECTION');
  }
});

// Start the server
startServer();

// Export for testing
module.exports = app;

// Made with Bob
