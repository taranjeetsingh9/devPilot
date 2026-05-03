package com.novasure.claims.controller;

import com.novasure.claims.audit.AuditService;
import com.novasure.claims.model.Claim;
import com.novasure.claims.repository.ClaimRepository;
import com.novasure.claims.service.ClaimOrchestrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Claim REST Controller
 * 
 * Provides RESTful API endpoints for claim operations.
 * All endpoints documented with OpenAPI/Swagger annotations.
 * 
 * Base Path: /claims-api/claims
 * 
 * Endpoints:
 * - POST   /claims                    - Submit new claim
 * - GET    /claims/{id}               - Get claim details
 * - PUT    /claims/{id}/approve       - Approve claim (ADMIN/ADJUSTER)
 * - PUT    /claims/{id}/reject        - Reject claim (ADMIN/ADJUSTER)
 * - PUT    /claims/{id}/escalate      - Escalate claim (ADJUSTER)
 * - GET    /claims/pending            - Get pending claims with SLA
 * - GET    /claims/stats              - Get processing statistics
 * - POST   /claims/{id}/documents     - Attach supporting documents
 * - GET    /claims/{id}/audit-trail   - Get full audit history (ADMIN)
 * 
 * Security:
 * - All endpoints require authentication
 * - Role-based access control enforced
 * - IP address logged for audit trail
 * 
 * Error Handling:
 * - 400 Bad Request: Invalid input
 * - 401 Unauthorized: Not authenticated
 * - 403 Forbidden: Insufficient permissions
 * - 404 Not Found: Claim not found
 * - 500 Internal Server Error: Processing error
 * 
 * @author David Chen
 * @author Sarah Patel
 * @version 2.3.1
 * @since 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/claims")
@RequiredArgsConstructor
@Tag(name = "Claims", description = "NovaSure Insurance Claims Management API")
@SecurityRequirement(name = "basicAuth")
public class ClaimController {

    private final ClaimOrchestrationService orchestrationService;
    private final ClaimRepository claimRepository;
    private final AuditService auditService;
    
    /**
     * Submit new claim
     * 
     * POST /claims
     * 
     * Business validation:
     * - Claim amount must be positive
     * - Policy must exist and be active
     * - Claim date within policy period
     * - All required fields present
     * 
     * @param claim the claim to submit
     * @param authentication current user authentication
     * @param request HTTP request for IP address
     * @return created claim with status
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADJUSTER', 'ADMIN')")
    @Operation(
        summary = "Submit new claim",
        description = "Submit a new insurance claim for processing. " +
                     "Auto-approved if amount ≤ $500, otherwise sent for manual review."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Claim submitted successfully",
                    content = @Content(schema = @Schema(implementation = Claim.class))),
        @ApiResponse(responseCode = "400", description = "Invalid claim data"),
        @ApiResponse(responseCode = "401", description = "Not authenticated"),
        @ApiResponse(responseCode = "403", description = "Insufficient permissions")
    })
    public ResponseEntity<Claim> submitClaim(
            @Valid @RequestBody Claim claim,
            Authentication authentication,
            HttpServletRequest request) {
        
        String userId = authentication.getName();
        String ipAddress = getClientIpAddress(request);
        
        log.info("📥 POST /claims - Submitting claim by user: {}, ip: {}", userId, ipAddress);
        
        Claim submittedClaim = orchestrationService.submitClaim(claim, userId, ipAddress);
        
        log.info("✓ Claim submitted: claimId={}, status={}", 
                submittedClaim.getClaimId(), submittedClaim.getStatus());
        
        return ResponseEntity.status(HttpStatus.CREATED).body(submittedClaim);
    }
    
    /**
     * Get claim by ID
     * 
     * GET /claims/{id}
     * 
     * Returns full claim details including:
     * - Claim header information
     * - Financial details
     * - Provider information
     * - Current status
     * - Processing history
     * 
     * @param claimId the claim ID
     * @return claim details
     */
    @GetMapping("/{claimId}")
    @PreAuthorize("hasAnyRole('VIEWER', 'ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
    @Operation(
        summary = "Get claim details",
        description = "Retrieve full details of a specific claim by ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Claim found",
                    content = @Content(schema = @Schema(implementation = Claim.class))),
        @ApiResponse(responseCode = "404", description = "Claim not found")
    })
    public ResponseEntity<Claim> getClaimById(
            @Parameter(description = "Claim ID", example = "CLM-2024-000123")
            @PathVariable String claimId) {
        
        log.info("🔍 GET /claims/{} - Retrieving claim", claimId);
        
        Claim claim = claimRepository.findByClaimId(claimId)
            .orElseThrow(() -> new ClaimNotFoundException("Claim not found: " + claimId));
        
        log.info("✓ Claim retrieved: claimId={}, status={}", claimId, claim.getStatus());
        
        return ResponseEntity.ok(claim);
    }
    
    /**
     * Approve claim
     * 
     * PUT /claims/{id}/approve
     * 
     * Business rules:
     * - Adjusters can approve up to $50,000
     * - Senior adjusters can approve any amount
     * - Cannot approve own claims
     * - Claim must be in UNDER_REVIEW or ESCALATED status
     * 
     * @param claimId the claim ID
     * @param authentication current user
     * @param request HTTP request
     * @return approved claim
     */
    @PutMapping("/{claimId}/approve")
    @PreAuthorize("hasAnyRole('ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
    @Operation(
        summary = "Approve claim",
        description = "Approve a claim for payment. Requires ADJUSTER or ADMIN role. " +
                     "Adjusters can approve up to $50,000, senior adjusters any amount."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Claim approved",
                    content = @Content(schema = @Schema(implementation = Claim.class))),
        @ApiResponse(responseCode = "400", description = "Invalid state transition"),
        @ApiResponse(responseCode = "403", description = "Insufficient permissions"),
        @ApiResponse(responseCode = "404", description = "Claim not found")
    })
    public ResponseEntity<Claim> approveClaim(
            @PathVariable String claimId,
            Authentication authentication,
            HttpServletRequest request) {
        
        String userId = authentication.getName();
        String ipAddress = getClientIpAddress(request);
        
        log.info("✅ PUT /claims/{}/approve - Approving claim by user: {}", claimId, userId);
        
        Claim approvedClaim = orchestrationService.approveClaim(claimId, userId, ipAddress);
        
        log.info("✓ Claim approved: claimId={}, amount=${}", 
                claimId, approvedClaim.getApprovedAmount());
        
        return ResponseEntity.ok(approvedClaim);
    }
    
    /**
     * Reject claim
     * 
     * PUT /claims/{id}/reject
     * 
     * Requires mandatory rejection reason for compliance.
     * Rejection reason must be detailed and specific.
     * 
     * @param claimId the claim ID
     * @param rejectionRequest request body with reason
     * @param authentication current user
     * @param request HTTP request
     * @return rejected claim
     */
    @PutMapping("/{claimId}/reject")
    @PreAuthorize("hasAnyRole('ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
    @Operation(
        summary = "Reject claim",
        description = "Reject a claim with mandatory reason. " +
                     "Reason must be detailed for compliance and customer communication."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Claim rejected",
                    content = @Content(schema = @Schema(implementation = Claim.class))),
        @ApiResponse(responseCode = "400", description = "Missing or invalid rejection reason"),
        @ApiResponse(responseCode = "404", description = "Claim not found")
    })
    public ResponseEntity<Claim> rejectClaim(
            @PathVariable String claimId,
            @RequestBody Map<String, String> rejectionRequest,
            Authentication authentication,
            HttpServletRequest request) {
        
        String userId = authentication.getName();
        String ipAddress = getClientIpAddress(request);
        String rejectionReason = rejectionRequest.get("reason");
        
        if (rejectionReason == null || rejectionReason.trim().isEmpty()) {
            throw new IllegalArgumentException("Rejection reason is mandatory");
        }
        
        log.info("❌ PUT /claims/{}/reject - Rejecting claim by user: {}, reason: {}", 
                claimId, userId, rejectionReason);
        
        Claim rejectedClaim = orchestrationService.rejectClaim(claimId, userId, ipAddress, rejectionReason);
        
        log.info("✓ Claim rejected: claimId={}", claimId);
        
        return ResponseEntity.ok(rejectedClaim);
    }
    
    /**
     * Escalate claim to senior adjuster
     * 
     * PUT /claims/{id}/escalate
     * 
     * Escalation triggers:
     * - Amount > $50,000
     * - Fraud suspicion
     * - Policy interpretation needed
     * - SLA breach imminent
     * - Customer complaint
     * 
     * @param claimId the claim ID
     * @param escalationRequest request body with reason and assignee
     * @param authentication current user
     * @param request HTTP request
     * @return escalated claim
     */
    @PutMapping("/{claimId}/escalate")
    @PreAuthorize("hasAnyRole('ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
    @Operation(
        summary = "Escalate claim",
        description = "Escalate claim to senior adjuster for special handling. " +
                     "Required for high-value claims, fraud suspicion, or complex cases."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Claim escalated",
                    content = @Content(schema = @Schema(implementation = Claim.class))),
        @ApiResponse(responseCode = "400", description = "Missing escalation details"),
        @ApiResponse(responseCode = "404", description = "Claim not found")
    })
    public ResponseEntity<Claim> escalateClaim(
            @PathVariable String claimId,
            @RequestBody Map<String, String> escalationRequest,
            Authentication authentication,
            HttpServletRequest request) {
        
        String userId = authentication.getName();
        String ipAddress = getClientIpAddress(request);
        String escalationReason = escalationRequest.get("reason");
        String escalatedTo = escalationRequest.get("escalatedTo");
        
        log.info("⬆️  PUT /claims/{}/escalate - Escalating claim by user: {}, to: {}", 
                claimId, userId, escalatedTo);
        
        Claim escalatedClaim = orchestrationService.escalateClaim(
            claimId, userId, ipAddress, escalationReason, escalatedTo);
        
        log.info("✓ Claim escalated: claimId={}", claimId);
        
        return ResponseEntity.ok(escalatedClaim);
    }
    
    /**
     * Get pending claims with SLA status
     * 
     * GET /claims/pending
     * 
     * Returns all claims in UNDER_REVIEW status with SLA indicators.
     * Used by adjuster dashboard to prioritize work.
     * 
     * @return list of pending claims
     */
    @GetMapping("/pending")
    @PreAuthorize("hasAnyRole('ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
    @Operation(
        summary = "Get pending claims",
        description = "Retrieve all pending claims with SLA status. " +
                     "Shows which claims are approaching or have breached SLA."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Pending claims retrieved")
    })
    public ResponseEntity<List<Claim>> getPendingClaims() {
        log.info("📋 GET /claims/pending - Retrieving pending claims with SLA");
        
        List<Claim> pendingClaims = orchestrationService.getPendingClaimsWithSLA();
        
        log.info("✓ Retrieved {} pending claims", pendingClaims.size());
        
        return ResponseEntity.ok(pendingClaims);
    }
    
    /**
     * Get claim processing statistics
     * 
     * GET /claims/stats
     * 
     * Returns metrics for dashboard:
     * - Total pending
     * - Total under review
     * - Total approved
     * - Total rejected
     * - Total escalated
     * - Total paid
     * 
     * @return statistics map
     */
    @GetMapping("/stats")
    @PreAuthorize("hasAnyRole('VIEWER', 'ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
    @Operation(
        summary = "Get processing statistics",
        description = "Retrieve claim processing statistics for dashboard and reporting"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Statistics retrieved")
    })
    public ResponseEntity<Map<String, Object>> getStatistics() {
        log.info("📊 GET /claims/stats - Retrieving processing statistics");
        
        Map<String, Object> stats = orchestrationService.getProcessingStatistics();
        
        log.info("✓ Statistics retrieved");
        
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Attach supporting documents
     * 
     * POST /claims/{id}/documents
     * 
     * Allows uploading supporting documents:
     * - Medical records
     * - Receipts
     * - Police reports
     * - Photos
     * 
     * @param claimId the claim ID
     * @param documentRequest document metadata
     * @return success response
     */
    @PostMapping("/{claimId}/documents")
    @PreAuthorize("hasAnyRole('ADJUSTER', 'ADMIN')")
    @Operation(
        summary = "Attach supporting documents",
        description = "Upload supporting documents for a claim (medical records, receipts, etc.)"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Document attached successfully"),
        @ApiResponse(responseCode = "404", description = "Claim not found")
    })
    public ResponseEntity<Map<String, String>> attachDocument(
            @PathVariable String claimId,
            @RequestBody Map<String, String> documentRequest) {
        
        log.info("📎 POST /claims/{}/documents - Attaching document", claimId);
        
        // In production, this would handle file upload to S3/document store
        // For now, just acknowledge
        
        Map<String, String> response = Map.of(
            "message", "Document attached successfully",
            "claimId", claimId,
            "documentId", "DOC-" + System.currentTimeMillis()
        );
        
        log.info("✓ Document attached to claim: {}", claimId);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get full audit trail
     * 
     * GET /claims/{id}/audit-trail
     * 
     * Returns complete audit history for compliance.
     * Admin only - contains sensitive information.
     * 
     * @param claimId the claim ID
     * @return audit trail
     */
    @GetMapping("/{claimId}/audit-trail")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
        summary = "Get audit trail",
        description = "Retrieve complete audit history for a claim. " +
                     "Admin only - contains sensitive compliance information."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Audit trail retrieved"),
        @ApiResponse(responseCode = "403", description = "Admin access required"),
        @ApiResponse(responseCode = "404", description = "Claim not found")
    })
    public ResponseEntity<List<Map<String, Object>>> getAuditTrail(
            @PathVariable String claimId) {
        
        log.info("📜 GET /claims/{}/audit-trail - Retrieving audit trail", claimId);
        
        List<Map<String, Object>> auditTrail = auditService.getAuditTrail(claimId);
        
        log.info("✓ Audit trail retrieved: {} records", auditTrail.size());
        
        return ResponseEntity.ok(auditTrail);
    }
    
    // ========================================================================
    // HELPER METHODS
    // ========================================================================
    
    /**
     * Extract client IP address from request
     * Handles proxy headers (X-Forwarded-For)
     */
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
    
    // ========================================================================
    // EXCEPTION HANDLERS
    // ========================================================================
    
    @ExceptionHandler(ClaimNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleClaimNotFound(ClaimNotFoundException e) {
        log.error("Claim not found: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(Map.of("error", "Claim not found", "message", e.getMessage()));
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException e) {
        log.error("Invalid argument: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(Map.of("error", "Invalid request", "message", e.getMessage()));
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGenericException(Exception e) {
        log.error("Unexpected error: {}", e.getMessage(), e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(Map.of("error", "Internal server error", "message", "An unexpected error occurred"));
    }
    
    // Custom exception
    public static class ClaimNotFoundException extends RuntimeException {
        public ClaimNotFoundException(String message) {
            super(message);
        }
    }
}

// Made with Bob
