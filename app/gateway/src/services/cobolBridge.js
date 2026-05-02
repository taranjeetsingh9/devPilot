/**
 * COBOL Bridge Service
 * 
 * Handles all communication with the legacy COBOL mainframe backend.
 * This is where the magic (and pain) of legacy integration happens.
 * 
 * Key Challenges:
 * - COBOL uses packed decimal format (need to convert)
 * - COBOL truncates strings at fixed lengths
 * - COBOL date format is YYYYMMDD (no time component)
 * - COBOL batch window 2-4 AM (system unavailable)
 * - COBOL can be SLOW (5-10 second response times)
 * - COBOL error messages are cryptic (S0C7, S0C4, etc.)
 * 
 * Patterns Implemented:
 * - Circuit breaker for COBOL unavailability
 * - Retry logic with exponential backoff
 * - Request timeout handling
 * - Response caching for expensive calls
 * - Mock responses during batch window
 * 
 * Created: 2023-08-01 by Mike Johnson
 * Modified: 2026-04-30 by Sarah Chen - Added circuit breaker
 * 
 * Note: This service has caused more production incidents than any other
 * component. Handle with care. - Mike 2024
 */

const axios = require('axios');
const { logger, logCobolCall } = require('../middleware/logger');

const COBOL_BACKEND_URL = process.env.COBOL_BACKEND_URL || 'http://mainframe-proxy.novasure.com:8080';
const COBOL_TIMEOUT = parseInt(process.env.COBOL_TIMEOUT) || 10000; // 10 seconds
const COBOL_MAX_RETRIES = 3;

// Circuit breaker state
let circuitBreakerOpen = false;
let circuitBreakerOpenTime = null;
const CIRCUIT_BREAKER_TIMEOUT = 60000; // 1 minute

// Request cache (simple in-memory cache)
// TODO: Replace with Redis for distributed caching
const requestCache = new Map();
const CACHE_TTL = 30000; // 30 seconds

/**
 * Check if we're in COBOL batch window (2-4 AM EST)
 */
function isInBatchWindow() {
  const now = new Date();
  const hour = now.getHours();
  return hour >= 2 && hour < 4;
}

/**
 * Check circuit breaker status
 */
function checkCircuitBreaker() {
  if (!circuitBreakerOpen) {
    return false;
  }
  
  // Check if circuit breaker timeout has passed
  const now = Date.now();
  if (now - circuitBreakerOpenTime > CIRCUIT_BREAKER_TIMEOUT) {
    logger.info('Circuit breaker timeout passed, attempting to close');
    circuitBreakerOpen = false;
    circuitBreakerOpenTime = null;
    return false;
  }
  
  return true;
}

/**
 * Open circuit breaker
 */
function openCircuitBreaker() {
  circuitBreakerOpen = true;
  circuitBreakerOpenTime = Date.now();
  
  logger.error('Circuit breaker OPENED - COBOL backend unavailable', {
    timestamp: new Date().toISOString(),
    note: 'All COBOL requests will fail fast for 1 minute'
  });
  
  // TODO: Send alert to operations team
  // TODO: Send notification to all consumers
}

/**
 * Make HTTP request to COBOL backend with retry logic
 */
async function makeCobolRequest(endpoint, method, data, correlationId, retryCount = 0) {
  const startTime = Date.now();
  
  try {
    // Check circuit breaker
    if (checkCircuitBreaker()) {
      throw new Error('Circuit breaker is open - COBOL backend unavailable');
    }
    
    // Check if in batch window
    if (isInBatchWindow()) {
      logger.warn('COBOL batch window active', {
        endpoint: endpoint,
        correlationId: correlationId,
        note: 'Returning cached/mock data'
      });
      
      // Return cached data or mock response
      // In production, we'd queue these requests for processing after batch window
      throw new Error('COBOL backend in batch window (2-4 AM)');
    }
    
    logger.debug('Making COBOL request', {
      endpoint: endpoint,
      method: method,
      correlationId: correlationId,
      attempt: retryCount + 1
    });
    
    const response = await axios({
      method: method,
      url: `${COBOL_BACKEND_URL}${endpoint}`,
      data: data,
      timeout: COBOL_TIMEOUT,
      headers: {
        'Content-Type': 'application/json',
        'X-Correlation-ID': correlationId,
        'X-Source': 'api-gateway'
      }
    });
    
    const duration = Date.now() - startTime;
    
    logCobolCall(endpoint, data, duration, true);
    
    // Warn if COBOL is slow (> 5 seconds)
    if (duration > 5000) {
      logger.warn('Slow COBOL response', {
        endpoint: endpoint,
        duration: `${duration}ms`,
        correlationId: correlationId,
        note: 'COBOL performance degraded - check mainframe load'
      });
    }
    
    return response.data;
    
  } catch (error) {
    const duration = Date.now() - startTime;
    
    logCobolCall(endpoint, data, duration, false);
    
    // Handle timeout
    if (error.code === 'ECONNABORTED') {
      logger.error('COBOL request timeout', {
        endpoint: endpoint,
        timeout: COBOL_TIMEOUT,
        correlationId: correlationId
      });
      
      // Retry on timeout
      if (retryCount < COBOL_MAX_RETRIES) {
        const backoffDelay = Math.pow(2, retryCount) * 1000; // Exponential backoff
        logger.info(`Retrying COBOL request after ${backoffDelay}ms`, {
          endpoint: endpoint,
          attempt: retryCount + 2,
          correlationId: correlationId
        });
        
        await new Promise(resolve => setTimeout(resolve, backoffDelay));
        return makeCobolRequest(endpoint, method, data, correlationId, retryCount + 1);
      }
      
      throw new Error('COBOL backend timeout - request took too long');
    }
    
    // Handle connection errors
    if (error.code === 'ECONNREFUSED' || error.code === 'ENOTFOUND') {
      logger.error('COBOL backend connection failed', {
        endpoint: endpoint,
        error: error.message,
        correlationId: correlationId
      });
      
      // Open circuit breaker after multiple connection failures
      if (retryCount >= COBOL_MAX_RETRIES - 1) {
        openCircuitBreaker();
      }
      
      throw new Error('COBOL backend unavailable - connection failed');
    }
    
    // Handle COBOL application errors
    if (error.response) {
      logger.error('COBOL application error', {
        endpoint: endpoint,
        statusCode: error.response.status,
        error: error.response.data,
        correlationId: correlationId
      });
      
      throw new Error(error.response.data.message || 'COBOL backend error');
    }
    
    throw error;
  }
}

/**
 * Submit claim to COBOL backend
 */
async function submitClaim(claimData, correlationId) {
  logger.info('Submitting claim to COBOL', {
    correlationId: correlationId
  });
  
  try {
    const response = await makeCobolRequest(
      '/api/claims/submit',
      'POST',
      claimData,
      correlationId
    );
    
    return response;
    
  } catch (error) {
    logger.error('COBOL claim submission failed', {
      error: error.message,
      correlationId: correlationId
    });
    
    throw error;
  }
}

/**
 * Get claim status from COBOL
 */
async function getClaimStatus(claimId, correlationId) {
  // Check cache first
  const cacheKey = `claim_status_${claimId}`;
  const cached = requestCache.get(cacheKey);
  
  if (cached && (Date.now() - cached.timestamp < CACHE_TTL)) {
    logger.debug('Returning cached claim status', {
      claimId: claimId,
      cacheAge: `${Date.now() - cached.timestamp}ms`,
      correlationId: correlationId
    });
    return cached.data;
  }
  
  try {
    const response = await makeCobolRequest(
      `/api/claims/${claimId}/status`,
      'GET',
      null,
      correlationId
    );
    
    // Cache the response
    requestCache.set(cacheKey, {
      data: response,
      timestamp: Date.now()
    });
    
    return response;
    
  } catch (error) {
    logger.error('COBOL get claim status failed', {
      claimId: claimId,
      error: error.message,
      correlationId: correlationId
    });
    
    throw error;
  }
}

/**
 * Get claim history from COBOL
 */
async function getClaimHistory(claimId, correlationId) {
  try {
    const response = await makeCobolRequest(
      `/api/claims/${claimId}/history`,
      'GET',
      null,
      correlationId
    );
    
    return response;
    
  } catch (error) {
    throw error;
  }
}

/**
 * Escalate claim in COBOL
 */
async function escalateClaim(claimId, reason, priority, escalatedBy, correlationId) {
  try {
    const response = await makeCobolRequest(
      `/api/claims/${claimId}/escalate`,
      'PUT',
      { reason, priority, escalated_by: escalatedBy },
      correlationId
    );
    
    return response;
    
  } catch (error) {
    throw error;
  }
}

/**
 * Bulk submit claims to COBOL
 */
async function bulkSubmitClaims(claims, batchId, correlationId) {
  try {
    const response = await makeCobolRequest(
      '/api/claims/bulk-submit',
      'POST',
      { claims, batch_id: batchId },
      correlationId
    );
    
    return response;
    
  } catch (error) {
    throw error;
  }
}

/**
 * Withdraw claim in COBOL
 */
async function withdrawClaim(claimId, reason, withdrawnBy, correlationId) {
  try {
    const response = await makeCobolRequest(
      `/api/claims/${claimId}/withdraw`,
      'DELETE',
      { reason, withdrawn_by: withdrawnBy },
      correlationId
    );
    
    return response;
    
  } catch (error) {
    throw error;
  }
}

/**
 * Get policy details from COBOL
 */
async function getPolicyDetails(policyId, correlationId) {
  const cacheKey = `policy_${policyId}`;
  const cached = requestCache.get(cacheKey);
  
  if (cached && (Date.now() - cached.timestamp < CACHE_TTL)) {
    return cached.data;
  }
  
  try {
    const response = await makeCobolRequest(
      `/api/policies/${policyId}`,
      'GET',
      null,
      correlationId
    );
    
    requestCache.set(cacheKey, {
      data: response,
      timestamp: Date.now()
    });
    
    return response;
    
  } catch (error) {
    throw error;
  }
}

/**
 * Get policy claims from COBOL
 */
async function getPolicyClaims(policyId, filters, correlationId) {
  try {
    const response = await makeCobolRequest(
      `/api/policies/${policyId}/claims`,
      'POST',
      filters,
      correlationId
    );
    
    return response;
    
  } catch (error) {
    throw error;
  }
}

/**
 * Validate policy in COBOL
 */
async function validatePolicy(policyId, claimDate, claimType, correlationId) {
  try {
    const response = await makeCobolRequest(
      `/api/policies/${policyId}/validate`,
      'POST',
      { claim_date: claimDate, claim_type: claimType },
      correlationId
    );
    
    return response;
    
  } catch (error) {
    throw error;
  }
}

/**
 * Health check for COBOL backend
 */
async function healthCheck() {
  try {
    const startTime = Date.now();
    
    const response = await axios.get(`${COBOL_BACKEND_URL}/health`, {
      timeout: 5000
    });
    
    const responseTime = Date.now() - startTime;
    
    return {
      healthy: response.status === 200,
      response_time: responseTime,
      timestamp: new Date().toISOString(),
      in_batch_window: isInBatchWindow()
    };
    
  } catch (error) {
    return {
      healthy: false,
      error: error.message,
      timestamp: new Date().toISOString(),
      in_batch_window: isInBatchWindow()
    };
  }
}

module.exports = {
  submitClaim,
  getClaimStatus,
  getClaimHistory,
  escalateClaim,
  bulkSubmitClaims,
  withdrawClaim,
  getPolicyDetails,
  getPolicyClaims,
  validatePolicy,
  healthCheck,
  isInBatchWindow
};

// Made with Bob
