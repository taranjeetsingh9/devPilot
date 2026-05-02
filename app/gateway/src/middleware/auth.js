/**
 * Authentication Middleware
 * 
 * Handles JWT validation and consumer identification for all API requests.
 * Each downstream consumer has a unique JWT with specific claims and permissions.
 * 
 * Consumer Types and Permissions:
 * - BillingSystem: ADMIN - Full access, can approve/reject claims
 * - ComplianceChecker: ADMIN - Full access for regulatory compliance
 * - FraudDetection: WRITE - Can flag claims, read all data
 * - PolicyManagement: WRITE - Can update policies and submit claims
 * - ReportingEngine: READ - Read-only access for analytics
 * - CustomerPortal: READ - Read-only, filtered to user's own data
 * 
 * JWT Claims Structure:
 * {
 *   sub: "consumer-id",
 *   name: "BillingSystem",
 *   role: "ADMIN",
 *   permissions: ["claims:read", "claims:write", "claims:approve"],
 *   iat: 1234567890,
 *   exp: 1234567890
 * }
 * 
 * Created: 2023-06-20 by Sarah Chen
 * Modified: 2026-03-15 by Mike Johnson - Added token refresh logic
 */

const jwt = require('jsonwebtoken');
const { logger } = require('./logger');

// JWT secret - in production this comes from AWS Secrets Manager
const JWT_SECRET = process.env.JWT_SECRET || 'novasure-dev-secret-change-in-production';
const JWT_REFRESH_SECRET = process.env.JWT_REFRESH_SECRET || 'novasure-refresh-secret';

// Token blacklist - in production this would be Redis
// For now, using in-memory Set (will be lost on restart)
// TODO: Move to Redis for distributed blacklist - Mike 2024
const tokenBlacklist = new Set();

/**
 * Consumer configuration with roles and permissions
 * This defines what each consumer can do
 */
const CONSUMER_CONFIG = {
  'billing-system': {
    name: 'BillingSystem',
    role: 'ADMIN',
    permissions: [
      'claims:read',
      'claims:write',
      'claims:approve',
      'claims:reject',
      'claims:bulk-submit',
      'policies:read',
      'policies:write'
    ],
    description: 'Billing system - handles claim payments and invoicing'
  },
  'compliance-checker': {
    name: 'ComplianceChecker',
    role: 'ADMIN',
    permissions: [
      'claims:read',
      'claims:audit',
      'policies:read',
      'policies:audit'
    ],
    description: 'Compliance system - regulatory reporting and audits'
  },
  'fraud-detection': {
    name: 'FraudDetection',
    role: 'WRITE',
    permissions: [
      'claims:read',
      'claims:flag',
      'claims:escalate',
      'policies:read'
    ],
    description: 'Fraud detection system - identifies suspicious claims'
  },
  'policy-management': {
    name: 'PolicyManagement',
    role: 'WRITE',
    permissions: [
      'claims:read',
      'claims:write',
      'policies:read',
      'policies:write',
      'policies:validate'
    ],
    description: 'Policy management system - handles policy CRUD operations'
  },
  'reporting-engine': {
    name: 'ReportingEngine',
    role: 'READ',
    permissions: [
      'claims:read',
      'policies:read',
      'reports:generate'
    ],
    description: 'Reporting engine - analytics and business intelligence'
  },
  'customer-portal': {
    name: 'CustomerPortal',
    role: 'READ',
    permissions: [
      'claims:read:own',
      'claims:submit',
      'policies:read:own'
    ],
    description: 'Customer portal - end-user interface'
  }
};

/**
 * Verify JWT token and extract consumer information
 */
function verifyToken(token) {
  try {
    const decoded = jwt.verify(token, JWT_SECRET);
    
    // Check if token is blacklisted
    if (tokenBlacklist.has(token)) {
      throw new Error('Token has been revoked');
    }
    
    return decoded;
  } catch (error) {
    if (error.name === 'TokenExpiredError') {
      throw new Error('Token has expired');
    } else if (error.name === 'JsonWebTokenError') {
      throw new Error('Invalid token');
    } else {
      throw error;
    }
  }
}

/**
 * Check if consumer has required permission
 */
function hasPermission(consumer, requiredPermission) {
  if (!consumer || !consumer.permissions) {
    return false;
  }
  
  // ADMIN role has all permissions
  if (consumer.role === 'ADMIN') {
    return true;
  }
  
  return consumer.permissions.includes(requiredPermission);
}

/**
 * Authentication middleware
 */
async function authenticate(req, res, next) {
  const startTime = Date.now();
  
  try {
    // Extract token from Authorization header
    const authHeader = req.headers.authorization;
    
    if (!authHeader) {
      logger.warn('Authentication failed: No authorization header', {
        ip: req.ip,
        url: req.originalUrl,
        correlationId: req.correlationId
      });
      
      return res.status(401).json({
        error: 'Unauthorized',
        message: 'No authorization token provided',
        correlationId: req.correlationId
      });
    }
    
    // Expected format: "Bearer <token>"
    const parts = authHeader.split(' ');
    
    if (parts.length !== 2 || parts[0] !== 'Bearer') {
      logger.warn('Authentication failed: Invalid authorization header format', {
        ip: req.ip,
        url: req.originalUrl,
        correlationId: req.correlationId
      });
      
      return res.status(401).json({
        error: 'Unauthorized',
        message: 'Invalid authorization header format. Expected: Bearer <token>',
        correlationId: req.correlationId
      });
    }
    
    const token = parts[1];
    
    // Verify token
    let decoded;
    try {
      decoded = verifyToken(token);
    } catch (error) {
      logger.warn('Authentication failed: Token verification failed', {
        error: error.message,
        ip: req.ip,
        url: req.originalUrl,
        correlationId: req.correlationId
      });
      
      return res.status(401).json({
        error: 'Unauthorized',
        message: error.message,
        correlationId: req.correlationId
      });
    }
    
    // Get consumer configuration
    const consumerConfig = CONSUMER_CONFIG[decoded.sub];
    
    if (!consumerConfig) {
      logger.error('Authentication failed: Unknown consumer', {
        consumerId: decoded.sub,
        ip: req.ip,
        url: req.originalUrl,
        correlationId: req.correlationId
      });
      
      return res.status(403).json({
        error: 'Forbidden',
        message: 'Unknown consumer',
        correlationId: req.correlationId
      });
    }
    
    // Attach consumer info to request
    req.consumer = {
      id: decoded.sub,
      name: consumerConfig.name,
      role: consumerConfig.role,
      permissions: consumerConfig.permissions,
      token: token,
      tokenExpiry: decoded.exp
    };
    
    // Log successful authentication
    const authTime = Date.now() - startTime;
    logger.info('Authentication successful', {
      consumer: req.consumer.name,
      consumerId: req.consumer.id,
      role: req.consumer.role,
      url: req.originalUrl,
      authTime: `${authTime}ms`,
      correlationId: req.correlationId
    });
    
    // Audit log for compliance
    // Every authenticated request is logged for regulatory requirements
    logger.info('AUDIT: API Access', {
      timestamp: new Date().toISOString(),
      consumer: req.consumer.name,
      consumerId: req.consumer.id,
      method: req.method,
      url: req.originalUrl,
      ip: req.ip,
      userAgent: req.headers['user-agent'],
      correlationId: req.correlationId
    });
    
    next();
    
  } catch (error) {
    logger.error('Authentication error', {
      error: error.message,
      stack: error.stack,
      url: req.originalUrl,
      correlationId: req.correlationId
    });
    
    return res.status(500).json({
      error: 'Internal Server Error',
      message: 'Authentication failed',
      correlationId: req.correlationId
    });
  }
}

/**
 * Permission check middleware factory
 * Usage: router.post('/claims', requirePermission('claims:write'), handler)
 */
function requirePermission(permission) {
  return (req, res, next) => {
    if (!req.consumer) {
      return res.status(401).json({
        error: 'Unauthorized',
        message: 'Authentication required',
        correlationId: req.correlationId
      });
    }
    
    if (!hasPermission(req.consumer, permission)) {
      logger.warn('Permission denied', {
        consumer: req.consumer.name,
        requiredPermission: permission,
        consumerPermissions: req.consumer.permissions,
        url: req.originalUrl,
        correlationId: req.correlationId
      });
      
      return res.status(403).json({
        error: 'Forbidden',
        message: `Insufficient permissions. Required: ${permission}`,
        correlationId: req.correlationId
      });
    }
    
    next();
  };
}

/**
 * Role check middleware factory
 * Usage: router.post('/claims/approve', requireRole('ADMIN'), handler)
 */
function requireRole(role) {
  return (req, res, next) => {
    if (!req.consumer) {
      return res.status(401).json({
        error: 'Unauthorized',
        message: 'Authentication required',
        correlationId: req.correlationId
      });
    }
    
    if (req.consumer.role !== role) {
      logger.warn('Role check failed', {
        consumer: req.consumer.name,
        requiredRole: role,
        consumerRole: req.consumer.role,
        url: req.originalUrl,
        correlationId: req.correlationId
      });
      
      return res.status(403).json({
        error: 'Forbidden',
        message: `Insufficient role. Required: ${role}`,
        correlationId: req.correlationId
      });
    }
    
    next();
  };
}

/**
 * Refresh token endpoint
 * Consumers can refresh their tokens before expiry
 */
async function refreshToken(req, res) {
  try {
    const { refreshToken } = req.body;
    
    if (!refreshToken) {
      return res.status(400).json({
        error: 'Bad Request',
        message: 'Refresh token required'
      });
    }
    
    // Verify refresh token
    const decoded = jwt.verify(refreshToken, JWT_REFRESH_SECRET);
    
    // Generate new access token
    const consumerConfig = CONSUMER_CONFIG[decoded.sub];
    
    if (!consumerConfig) {
      return res.status(403).json({
        error: 'Forbidden',
        message: 'Invalid consumer'
      });
    }
    
    const newToken = jwt.sign(
      {
        sub: decoded.sub,
        name: consumerConfig.name,
        role: consumerConfig.role,
        permissions: consumerConfig.permissions
      },
      JWT_SECRET,
      { expiresIn: '1h' }
    );
    
    logger.info('Token refreshed', {
      consumer: consumerConfig.name,
      consumerId: decoded.sub
    });
    
    res.json({
      token: newToken,
      expiresIn: 3600
    });
    
  } catch (error) {
    logger.error('Token refresh failed', {
      error: error.message
    });
    
    res.status(401).json({
      error: 'Unauthorized',
      message: 'Invalid refresh token'
    });
  }
}

/**
 * Revoke token (logout)
 * Adds token to blacklist
 */
async function revokeToken(req, res) {
  try {
    const token = req.consumer.token;
    
    // Add to blacklist
    tokenBlacklist.add(token);
    
    logger.info('Token revoked', {
      consumer: req.consumer.name,
      consumerId: req.consumer.id
    });
    
    res.json({
      message: 'Token revoked successfully'
    });
    
  } catch (error) {
    logger.error('Token revocation failed', {
      error: error.message
    });
    
    res.status(500).json({
      error: 'Internal Server Error',
      message: 'Failed to revoke token'
    });
  }
}

module.exports = {
  authenticate,
  requirePermission,
  requireRole,
  refreshToken,
  revokeToken,
  hasPermission,
  CONSUMER_CONFIG
};

// Made with Bob
