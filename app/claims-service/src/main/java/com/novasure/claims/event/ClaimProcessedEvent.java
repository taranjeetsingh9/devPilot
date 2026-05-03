package com.novasure.claims.event;

import com.novasure.claims.model.Claim;
import com.novasure.claims.model.ClaimStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Claim Processed Event
 * 
 * Event published when a claim undergoes a significant state change.
 * Used for event-driven architecture to notify downstream systems.
 * 
 * Event Types:
 * - ClaimSubmitted: New claim received
 * - ClaimApproved: Claim approved for payment
 * - ClaimRejected: Claim denied
 * - ClaimEscalated: Claim escalated to senior adjuster
 * - ClaimPaid: Payment issued
 * 
 * Downstream Consumers (6 systems):
 * 1. FraudDetectionService - Listens to: ClaimSubmitted, ClaimApproved
 * 2. BillingSystem - Listens to: ClaimApproved, ClaimPaid
 * 3. CustomerPortal - Listens to: All events
 * 4. PolicyManagementSystem - Listens to: ClaimEscalated, ClaimApproved
 * 5. ReportingEngine - Listens to: ClaimPaid, ClaimRejected
 * 6. ComplianceSystem - Listens to: All events
 * 
 * Event Flow Example:
 * 1. Claim submitted -> ClaimSubmitted event -> FraudDetection, CustomerPortal, Compliance
 * 2. Fraud check passes -> ClaimApproved event -> Billing, CustomerPortal, Policy, Compliance
 * 3. Payment issued -> ClaimPaid event -> Billing, CustomerPortal, Reporting, Compliance
 * 
 * Performance Notes:
 * - Events published asynchronously to avoid blocking main thread
 * - Failed event delivery retried 3 times with exponential backoff
 * - Events persisted to event store for audit trail
 * 
 * @author David Chen
 * @author Sarah Patel
 * @version 2.3.1
 * @since 2.2.0
 */
@Data
@Builder
public class ClaimProcessedEvent {

    /**
     * Event Type enumeration
     */
    public enum EventType {
        CLAIM_SUBMITTED,
        CLAIM_APPROVED,
        CLAIM_REJECTED,
        CLAIM_ESCALATED,
        CLAIM_PAID,
        CLAIM_WITHDRAWN
    }
    
    // ========================================================================
    // EVENT METADATA
    // ========================================================================
    
    /**
     * Unique event ID for tracking and deduplication
     * Generated using UUID to ensure uniqueness across distributed systems
     */
    @Builder.Default
    private String eventId = UUID.randomUUID().toString();
    
    /**
     * Event type
     */
    private EventType eventType;
    
    /**
     * Event timestamp
     */
    @Builder.Default
    private LocalDateTime eventTimestamp = LocalDateTime.now();
    
    /**
     * Correlation ID for request tracing
     * Links all events and logs for a single claim processing request
     * Format: REQ-{timestamp}-{random}
     */
    private String correlationId;
    
    /**
     * Source service that generated the event
     */
    @Builder.Default
    private String sourceService = "claims-service";
    
    /**
     * Event version for schema evolution
     */
    @Builder.Default
    private String eventVersion = "2.3.1";
    
    // ========================================================================
    // CLAIM SNAPSHOT
    // ========================================================================
    
    /**
     * Claim ID
     */
    private String claimId;
    
    /**
     * Policy Number
     */
    private String policyNumber;
    
    /**
     * Claimant ID
     */
    private String claimantId;
    
    /**
     * Claimant Full Name
     */
    private String claimantName;
    
    /**
     * Current claim status
     */
    private ClaimStatus currentStatus;
    
    /**
     * Previous claim status (for state transition tracking)
     */
    private ClaimStatus previousStatus;
    
    /**
     * Claim Type (MEDICAL, HOSPITAL, DENTAL, etc.)
     */
    private String claimType;
    
    /**
     * Claimed Amount
     */
    private BigDecimal claimedAmount;
    
    /**
     * Approved Amount (may be null if not yet approved)
     */
    private BigDecimal approvedAmount;
    
    /**
     * Paid Amount (may be null if not yet paid)
     */
    private BigDecimal paidAmount;
    
    // ========================================================================
    // PROCESSING METADATA
    // ========================================================================
    
    /**
     * User who performed the action
     * Could be: adjuster ID, system user, or "AUTO" for automated actions
     */
    private String processedBy;
    
    /**
     * Processing duration in milliseconds
     * Time taken from claim submission to current state
     */
    private Long processingDurationMs;
    
    /**
     * Adjudication reason (for rejections or special handling)
     */
    private String adjudicationReason;
    
    /**
     * Whether this was an automated decision
     * True for auto-approvals, false for manual adjudication
     */
    @Builder.Default
    private Boolean automated = false;
    
    /**
     * SLA status at time of event
     * True if claim is over SLA threshold
     */
    @Builder.Default
    private Boolean overSLA = false;
    
    /**
     * Days since claim was received
     */
    private Long daysSinceReceived;
    
    // ========================================================================
    // CONSUMER NOTIFICATION LIST
    // ========================================================================
    
    /**
     * List of downstream systems that should receive this event
     * Populated based on event type and business rules
     */
    @Builder.Default
    private List<String> targetConsumers = new ArrayList<>();
    
    /**
     * Priority level for event delivery
     * HIGH: Deliver immediately (fraud, compliance)
     * MEDIUM: Deliver within 1 minute (customer portal)
     * LOW: Deliver within 5 minutes (reporting)
     */
    public enum Priority {
        HIGH, MEDIUM, LOW
    }
    
    @Builder.Default
    private Priority priority = Priority.MEDIUM;
    
    // ========================================================================
    // ADDITIONAL CONTEXT
    // ========================================================================
    
    /**
     * Integration flags snapshot
     * Tracks which downstream systems have been notified
     */
    @Builder.Default
    private Boolean sentToBilling = false;
    
    @Builder.Default
    private Boolean sentToFraud = false;
    
    @Builder.Default
    private Boolean sentToPolicy = false;
    
    @Builder.Default
    private Boolean sentToCustomer = false;
    
    @Builder.Default
    private Boolean sentToReporting = false;
    
    @Builder.Default
    private Boolean sentToCompliance = false;
    
    /**
     * Additional metadata as key-value pairs
     * For extensibility without schema changes
     */
    @Builder.Default
    private java.util.Map<String, String> additionalMetadata = new java.util.HashMap<>();
    
    // ========================================================================
    // FACTORY METHODS
    // ========================================================================
    
    /**
     * Create ClaimSubmitted event from Claim entity
     * 
     * Notifies: FraudDetectionService, CustomerPortal, ComplianceSystem
     * 
     * @param claim the claim entity
     * @param correlationId request correlation ID
     * @return ClaimProcessedEvent
     */
    public static ClaimProcessedEvent claimSubmitted(Claim claim, String correlationId) {
        return ClaimProcessedEvent.builder()
            .eventType(EventType.CLAIM_SUBMITTED)
            .correlationId(correlationId)
            .claimId(claim.getClaimId())
            .policyNumber(claim.getPolicyNumber())
            .claimantId(claim.getClaimantId())
            .claimantName(claim.getFullName())
            .currentStatus(claim.getStatus())
            .previousStatus(null)
            .claimType(claim.getClaimType())
            .claimedAmount(claim.getClaimedAmount())
            .processedBy(claim.getCreatedBy())
            .automated(false)
            .overSLA(false)
            .daysSinceReceived(0L)
            .targetConsumers(List.of("FraudDetectionService", "CustomerPortal", "ComplianceSystem"))
            .priority(Priority.HIGH)
            .build();
    }
    
    /**
     * Create ClaimApproved event from Claim entity
     * 
     * Notifies: BillingSystem, CustomerPortal, PolicyManagementSystem, 
     *           FraudDetectionService, ComplianceSystem
     * 
     * @param claim the claim entity
     * @param correlationId request correlation ID
     * @param processingDurationMs processing time in milliseconds
     * @return ClaimProcessedEvent
     */
    public static ClaimProcessedEvent claimApproved(Claim claim, String correlationId, Long processingDurationMs) {
        return ClaimProcessedEvent.builder()
            .eventType(EventType.CLAIM_APPROVED)
            .correlationId(correlationId)
            .claimId(claim.getClaimId())
            .policyNumber(claim.getPolicyNumber())
            .claimantId(claim.getClaimantId())
            .claimantName(claim.getFullName())
            .currentStatus(ClaimStatus.APPROVED)
            .previousStatus(ClaimStatus.UNDER_REVIEW)
            .claimType(claim.getClaimType())
            .claimedAmount(claim.getClaimedAmount())
            .approvedAmount(claim.getApprovedAmount())
            .processedBy(claim.getAdjudicatedBy())
            .processingDurationMs(processingDurationMs)
            .automated(claim.isEligibleForAutoApproval())
            .overSLA(claim.isOverSLA())
            .daysSinceReceived(claim.getDaysSinceReceived())
            .targetConsumers(List.of("BillingSystem", "CustomerPortal", "PolicyManagementSystem", 
                                     "FraudDetectionService", "ComplianceSystem"))
            .priority(Priority.HIGH)
            .build();
    }
    
    /**
     * Create ClaimRejected event from Claim entity
     * 
     * Notifies: CustomerPortal, ReportingEngine, ComplianceSystem
     * 
     * @param claim the claim entity
     * @param correlationId request correlation ID
     * @param reason rejection reason
     * @return ClaimProcessedEvent
     */
    public static ClaimProcessedEvent claimRejected(Claim claim, String correlationId, String reason) {
        return ClaimProcessedEvent.builder()
            .eventType(EventType.CLAIM_REJECTED)
            .correlationId(correlationId)
            .claimId(claim.getClaimId())
            .policyNumber(claim.getPolicyNumber())
            .claimantId(claim.getClaimantId())
            .claimantName(claim.getFullName())
            .currentStatus(ClaimStatus.REJECTED)
            .previousStatus(ClaimStatus.UNDER_REVIEW)
            .claimType(claim.getClaimType())
            .claimedAmount(claim.getClaimedAmount())
            .processedBy(claim.getAdjudicatedBy())
            .adjudicationReason(reason)
            .automated(false)
            .overSLA(claim.isOverSLA())
            .daysSinceReceived(claim.getDaysSinceReceived())
            .targetConsumers(List.of("CustomerPortal", "ReportingEngine", "ComplianceSystem"))
            .priority(Priority.HIGH)
            .build();
    }
    
    /**
     * Create ClaimEscalated event from Claim entity
     * 
     * Notifies: PolicyManagementSystem, ComplianceSystem
     * 
     * @param claim the claim entity
     * @param correlationId request correlation ID
     * @param escalationReason reason for escalation
     * @return ClaimProcessedEvent
     */
    public static ClaimProcessedEvent claimEscalated(Claim claim, String correlationId, String escalationReason) {
        return ClaimProcessedEvent.builder()
            .eventType(EventType.CLAIM_ESCALATED)
            .correlationId(correlationId)
            .claimId(claim.getClaimId())
            .policyNumber(claim.getPolicyNumber())
            .claimantId(claim.getClaimantId())
            .claimantName(claim.getFullName())
            .currentStatus(ClaimStatus.ESCALATED)
            .previousStatus(ClaimStatus.UNDER_REVIEW)
            .claimType(claim.getClaimType())
            .claimedAmount(claim.getClaimedAmount())
            .processedBy(claim.getAdjudicatedBy())
            .adjudicationReason(escalationReason)
            .automated(false)
            .overSLA(claim.isOverSLA())
            .daysSinceReceived(claim.getDaysSinceReceived())
            .targetConsumers(List.of("PolicyManagementSystem", "ComplianceSystem"))
            .priority(Priority.MEDIUM)
            .build();
    }
    
    /**
     * Create ClaimPaid event from Claim entity
     * 
     * Notifies: BillingSystem, CustomerPortal, ReportingEngine, ComplianceSystem
     * 
     * @param claim the claim entity
     * @param correlationId request correlation ID
     * @return ClaimProcessedEvent
     */
    public static ClaimProcessedEvent claimPaid(Claim claim, String correlationId) {
        return ClaimProcessedEvent.builder()
            .eventType(EventType.CLAIM_PAID)
            .correlationId(correlationId)
            .claimId(claim.getClaimId())
            .policyNumber(claim.getPolicyNumber())
            .claimantId(claim.getClaimantId())
            .claimantName(claim.getFullName())
            .currentStatus(ClaimStatus.PAID)
            .previousStatus(ClaimStatus.APPROVED)
            .claimType(claim.getClaimType())
            .claimedAmount(claim.getClaimedAmount())
            .approvedAmount(claim.getApprovedAmount())
            .paidAmount(claim.getPaidAmount())
            .processedBy("BILLING_SYSTEM")
            .automated(true)
            .overSLA(false)
            .daysSinceReceived(claim.getDaysSinceReceived())
            .targetConsumers(List.of("BillingSystem", "CustomerPortal", "ReportingEngine", "ComplianceSystem"))
            .priority(Priority.MEDIUM)
            .build();
    }
    
    /**
     * Get event description for logging
     * 
     * @return human-readable event description
     */
    public String getEventDescription() {
        return String.format("%s: Claim %s (%s) - %s -> %s - Amount: $%s",
            eventType,
            claimId,
            claimType,
            previousStatus != null ? previousStatus : "NEW",
            currentStatus,
            claimedAmount
        );
    }
}

// Made with Bob
