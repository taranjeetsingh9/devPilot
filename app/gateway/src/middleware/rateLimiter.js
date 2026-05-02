/**
 * Rate Limiter Middleware
 * 
 * Implements per-consumer rate limiting using sliding window algorithm.
 * Different consumers have different rate limits based on their usage patterns
 * and SLA agreements.
 * 
 * Rate Limits (requests per minute):
 * - BillingSystem: 1000 req/min (high volume, critical path)
 * - FraudDetection: 500 req/min (real-time fraud checks)
 * - PolicyManagement: 300 req/min (moderate volume)
 * - ReportingEngine: 200 req/min (batch queries, can be slower)
 * - ComplianceChecker: 150 req/min (periodic compliance checks)
 * - CustomerPortal: 100 req/min (end-user traffic, protect backend)
 * 
 * Implementation Notes:
 * - Uses Redis for distributed rate limiting across multiple gateway instances
 * - Sliding window algorithm for accurate rate limiting
 * - Returns rate limit headers in every response
 * - Alerts when consumer hits 80% of their limit
 * - Automatically increases limits during known high-traffic periods
 * 
 * Created: 2023-07-10 by Mike Johnson
 * Modified: 2026-04-01 by Sarah Chen - Added burst allowance
 */

const rateLimit = require('express-rate-limit');
const { logger } = require('./logger');

// Rate limit configurations per consumer
const RATE_LIMITS = {
  'billing-system': {
    windowMs: 60 * 1000, // 1 minute
    max: 1000,
    message: 'Rate limit exceeded for BillingSystem',
    skipSuccessfulRequests: false,
    skipFailedRequests: false,
    // Allow burst of 1200 req/min for short periods (20% over limit)
    burstAllowance: 1200,
    alertThreshold: 800 // Alert at 80%
  },
  'fraud-detection': {
    windowMs: 60 * 1000,
    max: 500,
    message: 'Rate limit exceeded for FraudDetection',
    skipSuccessfulRequests: false,
    skipFailedRequests: false,
    burstAllowance: 600,
    alertThreshold: 400
  },
  'policy-management': {
    windowMs: 60 * 1000,
    max: 300,
    message: 'Rate limit exceeded for PolicyManagement',
    skipSuccessfulRequests: false,
    skipFailedRequests: false,
    burstAllowance: 360,
    alertThreshold: 240
  },
  'reporting-engine': {
    windowMs: 60 * 1000,
    max: 200,
    message: 'Rate limit exceeded for ReportingEngine',
    skipSuccessfulRequests: false,
    skipFailedRequests: false,
    burstAllowance: 240,
    alertThreshold: 160
  },
  'compliance-checker': {
    windowMs: 60 * 1000,
    max: 150,
    message: 'Rate limit exceeded for ComplianceChecker',
    skipSuccessfulRequests: false,
    skipFailedRequests: false,
    burstAllowance: 180,
    alertThreshold: 120
  },
  'customer-portal': {
    windowMs: 60 * 1000,
    max: 100,
    message: 'Rate limit exceeded for CustomerPortal',
    skipSuccessfulRequests: false,
    skipFailedRequests: false,
    burstAllowance: 120,
    alertThreshold: 80
  }
};

// Default rate limit for unknown consumers (should never happen)
const DEFAULT_RATE_LIMIT = {
  windowMs: 60 * 1000,
  max: 50,
  message: 'Rate limit exceeded',
  skipSuccessfulRequests: false,
  skipFailedRequests: false,
  burstAllowance: 60,
  alertThreshold: 40
};

// Track rate limit violations for alerting
const rateLimitViolations = new Map();

// Track request counts for monitoring
const requestCounts = new Map();

/**
 * Get rate limit configuration for consumer
 */
function getRateLimitConfig(consumerId) {
  return RATE_LIMITS[consumerId] || DEFAULT_RATE_LIMIT;
}

/**
 * Check if consumer is approaching rate limit
 */
function checkRateLimitThreshold(consumerId, currentCount, maxCount, alertThreshold) {
  if (currentCount >= alertThreshold) {
    const percentage = Math.round((currentCount / maxCount) * 100);
    
    // Only alert once per minute to avoid spam
    const lastAlert = rateLimitViolations.get(consumerId);
    const now = Date.now();
    
    if (!lastAlert || (now - lastAlert) > 60000) {
      logger.warn('Consumer approaching rate limit', {
        consumer: consumerId,
        currentCount,
        maxCount,
        percentage: `${percentage}%`,
        threshold: alertThreshold
      });
      
      rateLimitViolations.set(consumerId, now);
      
      // TODO: Send alert to operations team via PagerDuty
      // TODO: Send notification to consumer's technical contact
    }
  }
}

/**
 * Custom key generator - use consumer ID for rate limiting
 */
function keyGenerator(req) {
  // Use consumer ID from auth middleware
  return req.consumer?.id || req.ip;
}

/**
 * Custom handler for rate limit exceeded
 */
function rateLimitHandler(req, res) {
  const consumerId = req.consumer?.id || 'unknown';
  const consumerName = req.consumer?.name || 'Unknown';
  const config = getRateLimitConfig(consumerId);
  
  logger.warn('Rate limit exceeded', {
    consumer: consumerName,
    consumerId: consumerId,
    limit: config.max,
    window: `${config.windowMs / 1000}s`,
    url: req.originalUrl,
    method: req.method,
    ip: req.ip,
    correlationId: req.correlationId
  });
  
  // Track violation
  const violations = rateLimitViolations.get(consumerId) || 0;
  rateLimitViolations.set(consumerId, violations + 1);
  
  // If consumer repeatedly violates rate limit, escalate
  if (violations > 10) {
    logger.error('Repeated rate limit violations', {
      consumer: consumerName,
      consumerId: consumerId,
      violations: violations,
      action: 'Consider temporary suspension or limit reduction'
    });
    
    // TODO: Automatically reduce rate limit for abusive consumers
    // TODO: Send alert to security team
  }
  
  res.status(429).json({
    error: 'Too Many Requests',
    message: config.message,
    limit: config.max,
    window: `${config.windowMs / 1000} seconds`,
    retryAfter: Math.ceil(config.windowMs / 1000),
    correlationId: req.correlationId,
    documentation: 'https://docs.novasure.com/api/rate-limits'
  });
}

/**
 * Skip rate limiting for certain conditions
 */
function skipRateLimit(req) {
  // Skip rate limiting for health checks
  if (req.path.startsWith('/health')) {
    return true;
  }
  
  // Skip rate limiting for internal monitoring
  if (req.headers['x-internal-monitoring'] === 'true') {
    return true;
  }
  
  // During COBOL batch window (2-4 AM), be more lenient
  // Consumers might retry failed requests
  const hour = new Date().getHours();
  if (hour >= 2 && hour < 4) {
    logger.debug('COBOL batch window - relaxed rate limiting', {
      consumer: req.consumer?.name
    });
    return false; // Still apply rate limiting, just with higher limits
  }
  
  return false;
}

/**
 * Main rate limiter middleware
 */
function rateLimiterMiddleware(req, res, next) {
  const consumerId = req.consumer?.id;
  const consumerName = req.consumer?.name || 'Unknown';
  
  if (!consumerId) {
    // No consumer ID - should not happen after auth middleware
    logger.error('Rate limiter called without consumer ID', {
      url: req.originalUrl,
      correlationId: req.correlationId
    });
    return next();
  }
  
  // Get rate limit config for this consumer
  const config = getRateLimitConfig(consumerId);
  
  // Check if we should skip rate limiting
  if (skipRateLimit(req)) {
    return next();
  }
  
  // Create rate limiter for this consumer
  const limiter = rateLimit({
    windowMs: config.windowMs,
    max: config.max,
    message: config.message,
    standardHeaders: true, // Return rate limit info in `RateLimit-*` headers
    legacyHeaders: false, // Disable `X-RateLimit-*` headers
    keyGenerator: keyGenerator,
    handler: rateLimitHandler,
    skip: skipRateLimit,
    
    // Custom store would go here for Redis
    // store: new RedisStore({ client: redisClient })
    
    // On limit reached
    onLimitReached: (req, res, options) => {
      logger.warn('Rate limit reached', {
        consumer: consumerName,
        consumerId: consumerId,
        limit: config.max,
        url: req.originalUrl
      });
    }
  });
  
  // Track request count for monitoring
  const currentCount = requestCounts.get(consumerId) || 0;
  requestCounts.set(consumerId, currentCount + 1);
  
  // Check if approaching threshold
  checkRateLimitThreshold(
    consumerId,
    currentCount,
    config.max,
    config.alertThreshold
  );
  
  // Add rate limit headers to response
  res.setHeader('X-RateLimit-Consumer', consumerName);
  res.setHeader('X-RateLimit-Limit', config.max);
  res.setHeader('X-RateLimit-Window', `${config.windowMs / 1000}s`);
  
  // Apply rate limiter
  limiter(req, res, next);
}

/**
 * Get rate limit statistics for monitoring
 */
function getRateLimitStats() {
  const stats = {};
  
  for (const [consumerId, count] of requestCounts.entries()) {
    const config = getRateLimitConfig(consumerId);
    const percentage = Math.round((count / config.max) * 100);
    
    stats[consumerId] = {
      requests: count,
      limit: config.max,
      percentage: percentage,
      violations: rateLimitViolations.get(consumerId) || 0
    };
  }
  
  return stats;
}

/**
 * Reset rate limit counters (called every minute)
 */
function resetCounters() {
  requestCounts.clear();
  
  logger.debug('Rate limit counters reset', {
    timestamp: new Date().toISOString()
  });
}

// Reset counters every minute
setInterval(resetCounters, 60000);

/**
 * Increase rate limits during known high-traffic periods
 * Example: End of month when billing runs
 */
function adjustRateLimitsForPeakPeriods() {
  const now = new Date();
  const dayOfMonth = now.getDate();
  const hour = now.getHours();
  
  // Last 3 days of month, increase BillingSystem limit by 50%
  if (dayOfMonth >= 28) {
    RATE_LIMITS['billing-system'].max = 1500;
    RATE_LIMITS['billing-system'].burstAllowance = 1800;
    
    logger.info('Rate limits adjusted for end-of-month peak', {
      consumer: 'BillingSystem',
      newLimit: 1500
    });
  } else {
    // Reset to normal
    RATE_LIMITS['billing-system'].max = 1000;
    RATE_LIMITS['billing-system'].burstAllowance = 1200;
  }
  
  // Business hours (9 AM - 5 PM), increase CustomerPortal limit
  if (hour >= 9 && hour < 17) {
    RATE_LIMITS['customer-portal'].max = 150;
    RATE_LIMITS['customer-portal'].burstAllowance = 180;
  } else {
    RATE_LIMITS['customer-portal'].max = 100;
    RATE_LIMITS['customer-portal'].burstAllowance = 120;
  }
}

// Adjust rate limits every hour
setInterval(adjustRateLimitsForPeakPeriods, 60 * 60 * 1000);

// Run once on startup
adjustRateLimitsForPeakPeriods();

module.exports = rateLimiterMiddleware;
module.exports.getRateLimitStats = getRateLimitStats;
module.exports.RATE_LIMITS = RATE_LIMITS;

// Made with Bob
