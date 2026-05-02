/**
 * Logger Middleware
 * 
 * Comprehensive logging using Winston with structured JSON format.
 * Logs are sent to multiple transports:
 * - Console (development)
 * - Daily rotating files (production)
 * - CloudWatch (production - TODO)
 * - Elasticsearch (production - TODO)
 * 
 * Log Levels:
 * - error: Errors that need immediate attention
 * - warn: Warning conditions (rate limits, auth failures)
 * - info: General informational messages
 * - http: HTTP request/response logging
 * - debug: Detailed debug information
 * 
 * Sensitive Data Masking:
 * - Policy numbers: POL-****-****5678
 * - Claim IDs: CLM-****-****1234
 * - SSNs: ***-**-1234
 * - Credit cards: ****-****-****-1234
 * - Claim amounts: Masked in logs, full value in audit logs
 * 
 * Created: 2023-06-25 by Sarah Chen
 * Modified: 2026-04-10 by Mike Johnson - Added correlation ID tracking
 */

const winston = require('winston');
const DailyRotateFile = require('winston-daily-rotate-file');
const path = require('path');

const NODE_ENV = process.env.NODE_ENV || 'development';
const LOG_LEVEL = process.env.LOG_LEVEL || (NODE_ENV === 'production' ? 'info' : 'debug');

/**
 * Custom log format with timestamp and correlation ID
 */
const logFormat = winston.format.combine(
  winston.format.timestamp({ format: 'YYYY-MM-DD HH:mm:ss.SSS' }),
  winston.format.errors({ stack: true }),
  winston.format.splat(),
  winston.format.json()
);

/**
 * Console format for development (more readable)
 */
const consoleFormat = winston.format.combine(
  winston.format.colorize(),
  winston.format.timestamp({ format: 'HH:mm:ss' }),
  winston.format.printf(({ timestamp, level, message, ...meta }) => {
    let metaStr = '';
    if (Object.keys(meta).length > 0) {
      metaStr = '\n' + JSON.stringify(meta, null, 2);
    }
    return `${timestamp} [${level}]: ${message}${metaStr}`;
  })
);

/**
 * Create Winston logger instance
 */
const logger = winston.createLogger({
  level: LOG_LEVEL,
  format: logFormat,
  defaultMeta: {
    service: 'novasure-api-gateway',
    environment: NODE_ENV,
    version: '2.3.1'
  },
  transports: []
});

/**
 * Add console transport for development
 */
if (NODE_ENV === 'development') {
  logger.add(new winston.transports.Console({
    format: consoleFormat
  }));
} else {
  // Production: JSON format to console (captured by container orchestration)
  logger.add(new winston.transports.Console({
    format: logFormat
  }));
}

/**
 * Add file transports for production
 */
if (NODE_ENV === 'production') {
  // Error logs - separate file for errors only
  logger.add(new DailyRotateFile({
    filename: path.join('logs', 'error-%DATE%.log'),
    datePattern: 'YYYY-MM-DD',
    level: 'error',
    maxSize: '20m',
    maxFiles: '30d',
    format: logFormat
  }));
  
  // Combined logs - all levels
  logger.add(new DailyRotateFile({
    filename: path.join('logs', 'combined-%DATE%.log'),
    datePattern: 'YYYY-MM-DD',
    maxSize: '20m',
    maxFiles: '14d',
    format: logFormat
  }));
  
  // Audit logs - separate file for compliance
  logger.add(new DailyRotateFile({
    filename: path.join('logs', 'audit-%DATE%.log'),
    datePattern: 'YYYY-MM-DD',
    maxSize: '50m',
    maxFiles: '90d', // Keep audit logs for 90 days (regulatory requirement)
    format: logFormat,
    level: 'info'
  }));
}

/**
 * Mask sensitive data in logs
 */
function maskSensitiveData(data) {
  if (!data) return data;
  
  let masked = JSON.stringify(data);
  
  // Mask policy numbers: POL-2020-12345678 -> POL-****-****5678
  masked = masked.replace(/POL-\d{4}-\d{8}/g, (match) => {
    const last4 = match.slice(-4);
    return `POL-****-****${last4}`;
  });
  
  // Mask claim IDs: CLM-2020-00001234 -> CLM-****-****1234
  masked = masked.replace(/CLM-\d{4}-\d{8}/g, (match) => {
    const last4 = match.slice(-4);
    return `CLM-****-****${last4}`;
  });
  
  // Mask SSNs: 123-45-6789 -> ***-**-6789
  masked = masked.replace(/\d{3}-\d{2}-\d{4}/g, (match) => {
    const last4 = match.slice(-4);
    return `***-**-${last4}`;
  });
  
  // Mask credit cards: 1234-5678-9012-3456 -> ****-****-****-3456
  masked = masked.replace(/\d{4}-\d{4}-\d{4}-\d{4}/g, (match) => {
    const last4 = match.slice(-4);
    return `****-****-****-${last4}`;
  });
  
  // Mask claim amounts in regular logs (keep full value in audit logs)
  // This is a simplified approach - in production we'd have separate audit logs
  if (!data.isAuditLog) {
    masked = masked.replace(/"claim_amount":\s*[\d.]+/g, '"claim_amount": "[MASKED]"');
    masked = masked.replace(/"amount":\s*[\d.]+/g, '"amount": "[MASKED]"');
  }
  
  return JSON.parse(masked);
}

/**
 * HTTP request logging middleware
 */
function loggerMiddleware(req, res, next) {
  const startTime = Date.now();
  
  // Log incoming request
  logger.http('Incoming request', {
    method: req.method,
    url: req.originalUrl,
    ip: req.ip,
    userAgent: req.headers['user-agent'],
    correlationId: req.correlationId,
    consumer: req.consumer?.name || 'unauthenticated'
  });
  
  // Capture response
  const originalSend = res.send;
  res.send = function(data) {
    res.send = originalSend;
    
    const responseTime = Date.now() - startTime;
    const statusCode = res.statusCode;
    
    // Determine log level based on status code
    let logLevel = 'http';
    if (statusCode >= 500) {
      logLevel = 'error';
    } else if (statusCode >= 400) {
      logLevel = 'warn';
    }
    
    // Log response
    logger.log(logLevel, 'Outgoing response', {
      method: req.method,
      url: req.originalUrl,
      statusCode: statusCode,
      responseTime: `${responseTime}ms`,
      correlationId: req.correlationId,
      consumer: req.consumer?.name || 'unauthenticated',
      contentLength: res.get('Content-Length') || 0
    });
    
    // Log slow requests (> 1 second)
    if (responseTime > 1000) {
      logger.warn('Slow request detected', {
        method: req.method,
        url: req.originalUrl,
        responseTime: `${responseTime}ms`,
        correlationId: req.correlationId,
        consumer: req.consumer?.name,
        note: 'Consider optimization or check COBOL backend performance'
      });
    }
    
    // Track response time metrics
    // TODO: Send to Prometheus/CloudWatch
    
    return originalSend.call(this, data);
  };
  
  next();
}

/**
 * Log COBOL backend calls
 * Used by cobolBridge service
 */
function logCobolCall(operation, data, duration, success) {
  const logData = {
    operation: operation,
    duration: `${duration}ms`,
    success: success,
    timestamp: new Date().toISOString(),
    // Mask sensitive data
    data: maskSensitiveData(data)
  };
  
  if (success) {
    logger.info('COBOL backend call successful', logData);
  } else {
    logger.error('COBOL backend call failed', logData);
  }
  
  // Log to separate COBOL integration log for troubleshooting
  // COBOL calls are often the source of performance issues
  logger.debug('COBOL Integration', {
    ...logData,
    note: 'COBOL backend can be slow during batch window (2-4 AM)'
  });
}

/**
 * Log authentication events
 */
function logAuthEvent(event, consumer, success, reason) {
  const logData = {
    event: event,
    consumer: consumer,
    success: success,
    reason: reason,
    timestamp: new Date().toISOString()
  };
  
  if (success) {
    logger.info('Authentication event', logData);
  } else {
    logger.warn('Authentication failed', logData);
  }
  
  // Failed auth attempts might indicate security issues
  if (!success) {
    // TODO: Track failed auth attempts per consumer
    // TODO: Alert security team after N failed attempts
  }
}

/**
 * Log rate limit events
 */
function logRateLimitEvent(consumer, limit, current, exceeded) {
  const percentage = Math.round((current / limit) * 100);
  
  const logData = {
    consumer: consumer,
    limit: limit,
    current: current,
    percentage: `${percentage}%`,
    exceeded: exceeded,
    timestamp: new Date().toISOString()
  };
  
  if (exceeded) {
    logger.warn('Rate limit exceeded', logData);
  } else if (percentage >= 80) {
    logger.warn('Rate limit threshold reached', {
      ...logData,
      note: 'Consumer approaching rate limit'
    });
  } else {
    logger.debug('Rate limit check', logData);
  }
}

/**
 * Log business events for audit trail
 */
function logBusinessEvent(event, data) {
  logger.info('Business event', {
    event: event,
    data: maskSensitiveData({ ...data, isAuditLog: true }),
    timestamp: new Date().toISOString(),
    isAuditLog: true
  });
}

/**
 * Log errors with full context
 */
function logError(error, context = {}) {
  logger.error('Error occurred', {
    error: error.message,
    stack: error.stack,
    code: error.code,
    ...context,
    timestamp: new Date().toISOString()
  });
}

/**
 * Create child logger with additional context
 * Useful for adding request-specific context to all logs
 */
function createChildLogger(context) {
  return logger.child(context);
}

/**
 * Log startup information
 */
function logStartup(config) {
  logger.info('='.repeat(80));
  logger.info('NovaSure API Gateway Starting');
  logger.info('='.repeat(80));
  logger.info('Configuration', {
    environment: NODE_ENV,
    logLevel: LOG_LEVEL,
    port: config.port,
    cobolBackend: config.cobolBackend,
    springBootBackend: config.springBootBackend,
    nodeVersion: process.version,
    pid: process.pid
  });
  logger.info('='.repeat(80));
}

/**
 * Log shutdown information
 */
function logShutdown(reason) {
  logger.info('='.repeat(80));
  logger.info('NovaSure API Gateway Shutting Down', {
    reason: reason,
    uptime: `${Math.floor(process.uptime())}s`,
    timestamp: new Date().toISOString()
  });
  logger.info('='.repeat(80));
}

module.exports = loggerMiddleware;
module.exports.logger = logger;
module.exports.logCobolCall = logCobolCall;
module.exports.logAuthEvent = logAuthEvent;
module.exports.logRateLimitEvent = logRateLimitEvent;
module.exports.logBusinessEvent = logBusinessEvent;
module.exports.logError = logError;
module.exports.createChildLogger = createChildLogger;
module.exports.logStartup = logStartup;
module.exports.logShutdown = logShutdown;
module.exports.maskSensitiveData = maskSensitiveData;

// Made with Bob
