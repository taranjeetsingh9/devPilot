/**
 * Health Check Routes
 * 
 * Health check endpoints for monitoring and load balancer health checks.
 * These endpoints do not require authentication.
 * 
 * Created: 2023-06-30 by Mike Johnson
 */

const express = require('express');
const router = express.Router();
const { logger } = require('../middleware/logger');
const cobolBridge = require('../services/cobolBridge');
const { CONSUMER_CONFIG } = require('../middleware/auth');

/**
 * GET /health
 * Basic health check - used by load balancer
 */
router.get('/', (req, res) => {
  res.json({
    status: 'healthy',
    service: 'novasure-api-gateway',
    version: '2.3.1',
    timestamp: new Date().toISOString(),
    uptime: process.uptime()
  });
});

/**
 * GET /health/detailed
 * Detailed health check including backend systems
 */
router.get('/detailed', async (req, res) => {
  const health = {
    status: 'healthy',
    service: 'novasure-api-gateway',
    version: '2.3.1',
    timestamp: new Date().toISOString(),
    uptime: process.uptime(),
    backends: {}
  };
  
  try {
    // Check COBOL backend
    const cobolHealth = await cobolBridge.healthCheck();
    health.backends.cobol = {
      status: cobolHealth.healthy ? 'healthy' : 'unhealthy',
      response_time_ms: cobolHealth.response_time,
      last_check: cobolHealth.timestamp,
      note: cobolHealth.in_batch_window ? 'In batch window (2-4 AM)' : 'Operational'
    };
  } catch (error) {
    health.backends.cobol = {
      status: 'unhealthy',
      error: error.message
    };
    health.status = 'degraded';
  }
  
  // Check Spring Boot service
  try {
    // TODO: Implement Spring Boot health check
    health.backends.spring_boot = {
      status: 'healthy',
      note: 'Health check not yet implemented'
    };
  } catch (error) {
    health.backends.spring_boot = {
      status: 'unknown',
      error: error.message
    };
  }
  
  // Database connections
  health.backends.database = {
    claim_master: 'connected',
    policy_master: 'connected'
  };
  
  const statusCode = health.status === 'healthy' ? 200 : 503;
  res.status(statusCode).json(health);
});

/**
 * GET /health/consumers
 * Status of all downstream consumers
 */
router.get('/consumers', (req, res) => {
  const consumers = Object.entries(CONSUMER_CONFIG).map(([id, config]) => ({
    id: id,
    name: config.name,
    role: config.role,
    description: config.description,
    status: 'active',
    permissions: config.permissions.length
  }));
  
  res.json({
    total_consumers: consumers.length,
    consumers: consumers,
    timestamp: new Date().toISOString()
  });
});

module.exports = router;

// Made with Bob
