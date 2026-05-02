/**
 * Policy Routes
 * 
 * REST API endpoints for policy operations.
 * 
 * Primary Consumers per Endpoint:
 * - GET /:policyId: PolicyManagement, CustomerPortal, BillingSystem
 * - GET /:policyId/claims: CustomerPortal, ReportingEngine
 * - POST /:policyId/validate: PolicyManagement, BillingSystem
 * - GET /search: PolicyManagement, ComplianceChecker
 * - PUT /:policyId/update-coverage: PolicyManagement only
 * 
 * Created: 2023-07-20 by Sarah Chen
 */

const express = require('express');
const { param, query, body, validationResult } = require('express-validator');
const router = express.Router();

const { requirePermission } = require('../middleware/auth');
const { logger } = require('../middleware/logger');
const cobolBridge = require('../services/cobolBridge');

/**
 * GET /api/v2/policies/:policyId
 * Get policy details
 */
router.get('/:policyId',
  requirePermission('policies:read'),
  [
    param('policyId').matches(/^POL-\d{4}-\d{8}$/)
  ],
  async (req, res) => {
    try {
      const { policyId } = req.params;
      
      logger.info('Policy details request', {
        policyId: policyId,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      const policyData = await cobolBridge.getPolicyDetails(policyId, req.correlationId);
      
      res.json({
        policy_number: policyData.policy_number,
        status: policyData.status,
        policy_type: policyData.policy_type,
        coverage_level: policyData.coverage_level,
        effective_date: policyData.effective_date,
        expiry_date: policyData.expiry_date,
        premium_amount: policyData.premium_amount,
        deductible: policyData.deductible,
        out_of_pocket_max: policyData.out_of_pocket_max,
        correlationId: req.correlationId
      });
      
    } catch (error) {
      logger.error('Get policy details failed', {
        error: error.message,
        policyId: req.params.policyId,
        correlationId: req.correlationId
      });
      
      res.status(error.statusCode || 500).json({
        error: 'Failed to retrieve policy',
        message: error.message,
        correlationId: req.correlationId
      });
    }
  }
);

/**
 * GET /api/v2/policies/:policyId/claims
 * Get all claims for a policy
 */
router.get('/:policyId/claims',
  requirePermission('policies:read'),
  [
    param('policyId').matches(/^POL-\d{4}-\d{8}$/),
    query('status').optional().isIn(['PENDING', 'APPROVED', 'REJECTED', 'PAID']),
    query('from_date').optional().isISO8601(),
    query('to_date').optional().isISO8601()
  ],
  async (req, res) => {
    try {
      const { policyId } = req.params;
      const { status, from_date, to_date } = req.query;
      
      logger.info('Policy claims request', {
        policyId: policyId,
        filters: { status, from_date, to_date },
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      const claims = await cobolBridge.getPolicyClaims(
        policyId,
        { status, from_date, to_date },
        req.correlationId
      );
      
      res.json({
        policy_number: policyId,
        total_claims: claims.length,
        claims: claims,
        correlationId: req.correlationId
      });
      
    } catch (error) {
      logger.error('Get policy claims failed', {
        error: error.message,
        policyId: req.params.policyId,
        correlationId: req.correlationId
      });
      
      res.status(error.statusCode || 500).json({
        error: 'Failed to retrieve policy claims',
        message: error.message,
        correlationId: req.correlationId
      });
    }
  }
);

/**
 * POST /api/v2/policies/:policyId/validate
 * Validate policy eligibility for claim
 */
router.post('/:policyId/validate',
  requirePermission('policies:validate'),
  [
    param('policyId').matches(/^POL-\d{4}-\d{8}$/),
    body('claim_date').isISO8601(),
    body('claim_type').isIn(['MED', 'HOS', 'DEN', 'VIS', 'LIF', 'DIS'])
  ],
  async (req, res) => {
    try {
      const { policyId } = req.params;
      const { claim_date, claim_type } = req.body;
      
      const validation = await cobolBridge.validatePolicy(
        policyId,
        claim_date,
        claim_type,
        req.correlationId
      );
      
      res.json({
        policy_number: policyId,
        is_valid: validation.is_valid,
        validation_errors: validation.errors,
        coverage_details: validation.coverage,
        correlationId: req.correlationId
      });
      
    } catch (error) {
      res.status(error.statusCode || 500).json({
        error: 'Policy validation failed',
        message: error.message,
        correlationId: req.correlationId
      });
    }
  }
);

module.exports = router;

// Made with Bob
