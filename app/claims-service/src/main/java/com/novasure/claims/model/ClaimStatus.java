package com.novasure.claims.model;

import lombok.Getter;

/**
 * Claim Status Enumeration with COBOL Code Mapping
 * 
 * Maps modern Java enum values to legacy COBOL status codes used in mainframe.
 * COBOL uses 2-character codes (CLM-STS field in CLMCPY.cpy).
 * 
 * IMPORTANT: These mappings MUST match COBOL copybook CLMCPY.cpy lines 23-26
 * Any changes require coordination with mainframe team and downstream systems.
 * 
 * Status Flow:
 * PENDING -> UNDER_REVIEW -> [APPROVED|REJECTED|ESCALATED]
 *         -> WITHDRAWN (customer initiated)
 * APPROVED -> PAID
 * 
 * Terminal States: APPROVED, REJECTED, WITHDRAWN, PAID
 * Non-Terminal States: PENDING, UNDER_REVIEW, ESCALATED
 * 
 * History:
 * - 2009: Original 5 statuses (Dave Mitchell)
 * - 2018: Added ESCALATED for senior adjuster review (NS-3456)
 * - 2019: Added WITHDRAWN for customer cancellations (NS-3890)
 * - 2021: Clarified terminal state logic (NS-4521)
 * 
 * @author David Chen
 * @author Sarah Patel
 * @version 2.3.1
 * @since 1.0.0
 */
@Getter
public enum ClaimStatus {
    
    /**
     * PENDING - Initial state when claim is submitted
     * COBOL Code: P (was '01' before 2015 refactor - NS-2891)
     * Next States: UNDER_REVIEW, WITHDRAWN
     * Terminal: No
     */
    PENDING(
        "P", 
        "Pending Initial Review",
        "Claim has been submitted and is awaiting initial validation and assignment to adjuster.",
        false
    ),
    
    /**
     * UNDER_REVIEW - Claim is being actively reviewed by adjuster
     * COBOL Code: U (was '02' before 2015 refactor)
     * Next States: APPROVED, REJECTED, ESCALATED, WITHDRAWN
     * Terminal: No
     * 
     * Note: Most claims spend 2-3 days in this state per SLA
     */
    UNDER_REVIEW(
        "U",
        "Under Review",
        "Claim is being reviewed by claims adjuster. Additional documentation may be requested.",
        false
    ),
    
    /**
     * APPROVED - Claim has been approved for payment
     * COBOL Code: A (was '03' before 2015 refactor)
     * Next States: PAID
     * Terminal: Yes (from business perspective, but transitions to PAID)
     * 
     * Note: Auto-approved if amount <= $500 (NS-2891)
     * Triggers: BillingSystem, CustomerPortal, FraudDetection events
     */
    APPROVED(
        "A",
        "Approved",
        "Claim has been approved and is queued for payment processing.",
        true
    ),
    
    /**
     * REJECTED - Claim has been denied
     * COBOL Code: R (was '04' before 2015 refactor)
     * Next States: None (terminal)
     * Terminal: Yes
     * 
     * Reasons include: policy not active, claim outside coverage, fraud detected
     * Triggers: CustomerPortal, ReportingEngine, ComplianceSystem events
     */
    REJECTED(
        "R",
        "Rejected",
        "Claim has been rejected. See adjudication notes for detailed reason.",
        true
    ),
    
    /**
     * ESCALATED - Claim escalated to senior adjuster or management
     * COBOL Code: E (added 2018 - NS-3456)
     * Next States: APPROVED, REJECTED
     * Terminal: No
     * 
     * Escalation triggers:
     * - Amount > $50,000 (NS-4521)
     * - Fraud suspicion
     * - Policy interpretation needed
     * - SLA breach imminent (>4 days in UNDER_REVIEW)
     * - Customer complaint
     * 
     * Triggers: PolicyManagementSystem event
     */
    ESCALATED(
        "E",
        "Escalated",
        "Claim has been escalated to senior adjuster or management for special handling.",
        false
    ),
    
    /**
     * WITHDRAWN - Customer withdrew the claim
     * COBOL Code: W (added 2019 - NS-3890)
     * Next States: None (terminal)
     * Terminal: Yes
     * 
     * Common reasons: duplicate submission, resolved directly with provider, 
     * customer changed mind, submitted to wrong insurance
     */
    WITHDRAWN(
        "W",
        "Withdrawn",
        "Claim has been withdrawn by the customer or policyholder.",
        true
    ),
    
    /**
     * PAID - Payment has been issued
     * COBOL Code: X (was '05' before 2015 refactor)
     * Next States: None (terminal)
     * Terminal: Yes
     * 
     * Note: COBOL uses 'X' not 'P' to avoid confusion with PENDING
     * This is the final state for successful claims
     * Triggers: ReportingEngine, ComplianceSystem events
     */
    PAID(
        "X",
        "Paid",
        "Payment has been issued. Check number or ACH details available in payment records.",
        true
    );
    
    /**
     * COBOL status code (2 characters in legacy system, 1 char in modern)
     * Must match CLM-STS field in CLMCPY.cpy
     */
    private final String cobolCode;
    
    /**
     * Human-readable status name for UI display
     */
    private final String displayName;
    
    /**
     * Detailed description for customer portal and adjuster notes
     */
    private final String description;
    
    /**
     * Whether this is a terminal state (no further transitions possible)
     * Terminal states: APPROVED, REJECTED, WITHDRAWN, PAID
     */
    private final boolean terminal;
    
    /**
     * Constructor
     */
    ClaimStatus(String cobolCode, String displayName, String description, boolean terminal) {
        this.cobolCode = cobolCode;
        this.displayName = displayName;
        this.description = description;
        this.terminal = terminal;
    }
    
    /**
     * Convert COBOL status code to enum value
     * 
     * @param cobolCode COBOL status code from mainframe
     * @return ClaimStatus enum value
     * @throws IllegalArgumentException if code is not recognized
     */
    public static ClaimStatus fromCobolCode(String cobolCode) {
        if (cobolCode == null || cobolCode.trim().isEmpty()) {
            throw new IllegalArgumentException("COBOL code cannot be null or empty");
        }
        
        String normalizedCode = cobolCode.trim().toUpperCase();
        
        for (ClaimStatus status : values()) {
            if (status.cobolCode.equals(normalizedCode)) {
                return status;
            }
        }
        
        // Handle legacy codes for backward compatibility
        // Before 2015 refactor, COBOL used numeric codes
        return switch (normalizedCode) {
            case "01" -> PENDING;
            case "02" -> UNDER_REVIEW;
            case "03" -> APPROVED;
            case "04" -> REJECTED;
            case "05" -> PAID;
            default -> throw new IllegalArgumentException(
                "Unknown COBOL status code: " + cobolCode + 
                ". Valid codes: P, U, A, R, E, W, X (or legacy: 01-05)"
            );
        };
    }
    
    /**
     * Check if transition to target status is valid
     * Enforces business rules for status transitions
     * 
     * @param targetStatus the status to transition to
     * @return true if transition is allowed
     */
    public boolean canTransitionTo(ClaimStatus targetStatus) {
        // Cannot transition from terminal states
        if (this.terminal) {
            return false;
        }
        
        // Define valid transitions
        return switch (this) {
            case PENDING -> targetStatus == UNDER_REVIEW || targetStatus == WITHDRAWN;
            case UNDER_REVIEW -> targetStatus == APPROVED || 
                                 targetStatus == REJECTED || 
                                 targetStatus == ESCALATED || 
                                 targetStatus == WITHDRAWN;
            case ESCALATED -> targetStatus == APPROVED || targetStatus == REJECTED;
            case APPROVED -> targetStatus == PAID;
            default -> false;
        };
    }
    
    /**
     * Check if this status requires adjuster action
     * Used for workload management and SLA tracking
     * 
     * @return true if adjuster action is required
     */
    public boolean requiresAdjusterAction() {
        return this == UNDER_REVIEW || this == ESCALATED;
    }
    
    /**
     * Check if this status is eligible for customer withdrawal
     * 
     * @return true if customer can withdraw claim in this status
     */
    public boolean canBeWithdrawn() {
        return !this.terminal || this == APPROVED; // Can withdraw before payment
    }
    
    /**
     * Get CSS class for UI styling
     * Used by customer portal and adjuster dashboard
     * 
     * @return CSS class name
     */
    public String getCssClass() {
        return switch (this) {
            case PENDING -> "status-pending";
            case UNDER_REVIEW -> "status-in-progress";
            case APPROVED -> "status-success";
            case REJECTED -> "status-danger";
            case ESCALATED -> "status-warning";
            case WITHDRAWN -> "status-secondary";
            case PAID -> "status-success-complete";
        };
    }
}

// Made with Bob
