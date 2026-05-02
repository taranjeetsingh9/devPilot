/**
 * Claim Routes
 * 
 * REST API endpoints for claim operations.
 * These routes sit in front of the legacy COBOL backend and modern Spring Boot service.
 * 
 * Primary Consumers per Endpoint:
 * - POST /submit: BillingSystem, PolicyManagement, CustomerPortal
 * - GET /:claimId/status: ALL consumers (most frequently called)
 * - GET /:claimId/history: ComplianceChecker, CustomerPortal
 * - PUT /:claimId/escalate: FraudDetection, PolicyManagement
 * - POST /bulk-submit: BillingSystem only (batch processing)
 * - DELETE /:claimId/withdraw: CustomerPortal, PolicyManagement
 * 
 * Created: 2023-07-15 by Sarah Chen
 * Modified: 2026-04-25 by Mike Johnson - Added bulk submit endpoint
 */

const express = require('express');
const { body, param, query, validationResult } = require('express-validator');
const router = express.Router();

const { requirePermission, requireRole } = require('../middleware/auth');
const { logger, logBusinessEvent } = require('../middleware/logger');
const cobolBridge = require('../services/cobolBridge');
const claimTransformer = require('../services/claimTransformer');

/**
 * Validation error handler
 */
function handleValidationErrors(req, res, next) {
  const errors = validationResult(req);
  if (!errors.isEmpty()) {
    logger.warn('Validation failed', {
      errors: errors.array(),
      consumer: req.consumer?.name,
      url: req.originalUrl,
      correlationId: req.correlationId
    });
    
    return res.status(400).json({
      error: 'Validation Error',
      message: 'Request validation failed',
      errors: errors.array(),
      correlationId: req.correlationId
    });
  }
  next();
}

/**
 * POST /api/v2/claims/submit
 * Submit a new claim
 * 
 * Primary Consumers: BillingSystem, PolicyManagement, CustomerPortal
 * Permission Required: claims:write or claims:submit
 */
router.post('/submit',
  requirePermission('claims:write'),
  [
    body('policy_number').notEmpty().matches(/^POL-\d{4}-\d{8}$/),
    body('claim_type').isIn(['MED', 'HOS', 'DEN', 'VIS', 'LIF', 'DIS']),
    body('claim_amount').isFloat({ min: 0.01, max: 999999.99 }),
    body('claim_date').isISO8601(),
    body('claimant.first_name').notEmpty().isLength({ max: 30 }),
    body('claimant.last_name').notEmpty().isLength({ max: 40 }),
    body('claimant.dob').isISO8601(),
    body('provider.id').notEmpty(),
    body('provider.npi').isNumeric().isLength({ min: 10, max: 10 }),
    body('diagnosis_codes').isArray({ min: 1, max: 5 }),
    body('procedure_codes').isArray({ min: 1, max: 10 })
  ],
  handleValidationErrors,
  async (req, res) => {
    const startTime = Date.now();
    
    try {
      logger.info('Claim submission started', {
        consumer: req.consumer.name,
        policyNumber: req.body.policy_number,
        claimType: req.body.claim_type,
        correlationId: req.correlationId
      });
      
      // Transform modern REST format to COBOL format
      const cobolRequest = claimTransformer.toCobolFormat(req.body);
      
      // Call COBOL backend for validation and processing
      // COBOL is still the source of truth for claim processing
      const cobolResponse = await cobolBridge.submitClaim(cobolRequest, req.correlationId);
      
      // Transform COBOL response back to modern format
      const response = claimTransformer.fromCobolFormat(cobolResponse);
      
      // Log business event for audit trail
      logBusinessEvent('CLAIM_SUBMITTED', {
        claimId: response.claim_id,
        policyNumber: req.body.policy_number,
        amount: req.body.claim_amount,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      const duration = Date.now() - startTime;
      
      logger.info('Claim submission completed', {
        claimId: response.claim_id,
        status: response.status,
        duration: `${duration}ms`,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      res.status(201).json({
        success: true,
        claim_id: response.claim_id,
        status: response.status,
        message: response.message,
        processing_time_ms: duration,
        correlationId: req.correlationId
      });
      
    } catch (error) {
      logger.error('Claim submission failed', {
        error: error.message,
        consumer: req.consumer.name,
        policyNumber: req.body.policy_number,
        correlationId: req.correlationId
      });
      
      res.status(error.statusCode || 500).json({
        error: 'Claim Submission Failed',
        message: error.message,
        correlationId: req.correlationId
      });
    }
  }
);

/**
 * GET /api/v2/claims/:claimId/status
 * Get claim status
 * 
 * Primary Consumers: ALL (most frequently called endpoint)
 * Permission Required: claims:read
 * 
 * This is the most heavily used endpoint - called by all 6 consumers.
 * Performance is critical here. We cache COBOL responses for 30 seconds.
 */
router.get('/:claimId/status',
  requirePermission('claims:read'),
  [
    param('claimId').matches(/^CLM-\d{4}-\d{8}$/)
  ],
  handleValidationErrors,
  async (req, res) => {
    const startTime = Date.now();
    
    try {
      const { claimId } = req.params;
      
      logger.debug('Claim status request', {
        claimId: claimId,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      // Check cache first (30 second TTL)
      // TODO: Implement Redis caching
      
      // Call COBOL backend
      const cobolResponse = await cobolBridge.getClaimStatus(claimId, req.correlationId);
      
      // Transform response
      const response = claimTransformer.fromCobolFormat(cobolResponse);
      
      const duration = Date.now() - startTime;
      
      res.json({
        claim_id: response.claim_id,
        status: response.status,
        status_description: response.status_description,
        claim_amount: response.claim_amount,
        approved_amount: response.approved_amount,
        claim_date: response.claim_date,
        processing_date: response.processing_date,
        last_updated: response.last_updated,
        processing_time_ms: duration,
        correlationId: req.correlationId
      });
      
    } catch (error) {
      logger.error('Get claim status failed', {
        error: error.message,
        claimId: req.params.claimId,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      res.status(error.statusCode || 500).json({
        error: 'Failed to retrieve claim status',
        message: error.message,
        correlationId: req.correlationId
      });
    }
  }
);

/**
 * GET /api/v2/claims/:claimId/history
 * Get full claim history and audit trail
 * 
 * Primary Consumers: ComplianceChecker, CustomerPortal
 * Permission Required: claims:read or claims:audit
 */
router.get('/:claimId/history',
  requirePermission('claims:read'),
  [
    param('claimId').matches(/^CLM-\d{4}-\d{8}$/)
  ],
  handleValidationErrors,
  async (req, res) => {
    try {
      const { claimId } = req.params;
      
      logger.info('Claim history request', {
        claimId: claimId,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      // Get full claim history from COBOL
      const cobolResponse = await cobolBridge.getClaimHistory(claimId, req.correlationId);
      
      // Transform response
      const response = claimTransformer.fromCobolFormat(cobolResponse);
      
      res.json({
        claim_id: response.claim_id,
        current_status: response.status,
        history: response.history,
        audit_trail: response.audit_trail,
        correlationId: req.correlationId
      });
      
    } catch (error) {
      logger.error('Get claim history failed', {
        error: error.message,
        claimId: req.params.claimId,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      res.status(error.statusCode || 500).json({
        error: 'Failed to retrieve claim history',
        message: error.message,
        correlationId: req.correlationId
      });
    }
  }
);

/**
 * PUT /api/v2/claims/:claimId/escalate
 * Escalate claim to senior adjuster
 * 
 * Primary Consumers: FraudDetection, PolicyManagement
 * Permission Required: claims:escalate
 */
router.put('/:claimId/escalate',
  requirePermission('claims:escalate'),
  [
    param('claimId').matches(/^CLM-\d{4}-\d{8}$/),
    body('reason').notEmpty().isLength({ max: 500 }),
    body('priority').optional().isIn(['NORMAL', 'HIGH', 'URGENT'])
  ],
  handleValidationErrors,
  async (req, res) => {
    try {
      const { claimId } = req.params;
      const { reason, priority = 'NORMAL' } = req.body;
      
      logger.info('Claim escalation request', {
        claimId: claimId,
        reason: reason,
        priority: priority,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      // Call COBOL backend to escalate claim
      const cobolResponse = await cobolBridge.escalateClaim(
        claimId,
        reason,
        priority,
        req.consumer.name,
        req.correlationId
      );
      
      // Log business event
      logBusinessEvent('CLAIM_ESCALATED', {
        claimId: claimId,
        reason: reason,
        priority: priority,
        escalatedBy: req.consumer.name,
        correlationId: req.correlationId
      });
      
      res.json({
        success: true,
        claim_id: claimId,
        status: 'ESCALATED',
        message: 'Claim escalated successfully',
        assigned_to: cobolResponse.assigned_adjuster,
        correlationId: req.correlationId
      });
      
    } catch (error) {
      logger.error('Claim escalation failed', {
        error: error.message,
        claimId: req.params.claimId,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      res.status(error.statusCode || 500).json({
        error: 'Failed to escalate claim',
        message: error.message,
        correlationId: req.correlationId
      });
    }
  }
);

/**
 * POST /api/v2/claims/bulk-submit
 * Submit multiple claims in batch
 * 
 * Primary Consumer: BillingSystem only
 * Permission Required: claims:bulk-submit (ADMIN only)
 * 
 * This endpoint is used by BillingSystem for end-of-day batch processing.
 * Can submit up to 1000 claims in a single request.
 */
router.post('/bulk-submit',
  requireRole('ADMIN'),
  requirePermission('claims:bulk-submit'),
  [
    body('claims').isArray({ min: 1, max: 1000 }),
    body('batch_id').notEmpty()
  ],
  handleValidationErrors,
  async (req, res) => {
    const startTime = Date.now();
    
    try {
      const { claims, batch_id } = req.body;
      
      logger.info('Bulk claim submission started', {
        batchId: batch_id,
        claimCount: claims.length,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      // Process claims in batches of 100 to avoid overwhelming COBOL
      const results = await cobolBridge.bulkSubmitClaims(
        claims,
        batch_id,
        req.correlationId
      );
      
      const duration = Date.now() - startTime;
      
      // Log business event
      logBusinessEvent('BULK_CLAIMS_SUBMITTED', {
        batchId: batch_id,
        totalClaims: claims.length,
        successful: results.successful,
        failed: results.failed,
        consumer: req.consumer.name,
        duration: `${duration}ms`,
        correlationId: req.correlationId
      });
      
      logger.info('Bulk claim submission completed', {
        batchId: batch_id,
        totalClaims: claims.length,
        successful: results.successful,
        failed: results.failed,
        duration: `${duration}ms`,
        correlationId: req.correlationId
      });
      
      res.status(201).json({
        success: true,
        batch_id: batch_id,
        total_claims: claims.length,
        successful: results.successful,
        failed: results.failed,
        results: results.details,
        processing_time_ms: duration,
        correlationId: req.correlationId
      });
      
    } catch (error) {
      logger.error('Bulk claim submission failed', {
        error: error.message,
        batchId: req.body.batch_id,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      res.status(error.statusCode || 500).json({
        error: 'Bulk submission failed',
        message: error.message,
        correlationId: req.correlationId
      });
    }
  }
);

/**
 * DELETE /api/v2/claims/:claimId/withdraw
 * Withdraw a claim
 * 
 * Primary Consumers: CustomerPortal, PolicyManagement
 * Permission Required: claims:write
 */
router.delete('/:claimId/withdraw',
  requirePermission('claims:write'),
  [
    param('claimId').matches(/^CLM-\d{4}-\d{8}$/),
    body('reason').notEmpty().isLength({ max: 500 })
  ],
  handleValidationErrors,
  async (req, res) => {
    try {
      const { claimId } = req.params;
      const { reason } = req.body;
      
      logger.info('Claim withdrawal request', {
        claimId: claimId,
        reason: reason,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      // Call COBOL backend to withdraw claim
      await cobolBridge.withdrawClaim(
        claimId,
        reason,
        req.consumer.name,
        req.correlationId
      );
      
      // Log business event
      logBusinessEvent('CLAIM_WITHDRAWN', {
        claimId: claimId,
        reason: reason,
        withdrawnBy: req.consumer.name,
        correlationId: req.correlationId
      });
      
      res.json({
        success: true,
        claim_id: claimId,
        status: 'WITHDRAWN',
        message: 'Claim withdrawn successfully',
        correlationId: req.correlationId
      });
      
    } catch (error) {
      logger.error('Claim withdrawal failed', {
        error: error.message,
        claimId: req.params.claimId,
        consumer: req.consumer.name,
        correlationId: req.correlationId
      });
      
      res.status(error.statusCode || 500).json({
        error: 'Failed to withdraw claim',
        message: error.message,
        correlationId: req.correlationId
      });
    }
  }
);

module.exports = router;

// Made with Bob
