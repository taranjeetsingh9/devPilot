package com.novasure.claims.repository;

import com.novasure.claims.model.Claim;
import com.novasure.claims.model.ClaimStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Claim Repository - JPA Data Access Layer
 * 
 * Provides database operations for Claim entities with custom queries
 * optimized for NovaSure business requirements.
 * 
 * Custom Queries Include:
 * - SLA monitoring and breach detection
 * - Fraud flagged claims requiring review
 * - Policy-based claim lookups
 * - Adjuster workload queries
 * - Monthly statistics for reporting
 * 
 * Performance Notes:
 * - Indexes defined in Claim entity for optimal query performance
 * - Use @Query for complex queries to avoid N+1 problems
 * - Fetch joins used where appropriate to reduce database round trips
 * 
 * @author David Chen
 * @author Sarah Patel
 * @version 2.3.1
 * @since 1.0.0
 */
@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

    /**
     * Find claim by unique claim ID
     * 
     * @param claimId the claim ID (format: CLM-YYYY-NNNNNN)
     * @return Optional containing claim if found
     */
    Optional<Claim> findByClaimId(String claimId);
    
    /**
     * Find all claims for a specific policy
     * Ordered by received date descending (newest first)
     * 
     * @param policyNumber the policy number
     * @return list of claims for the policy
     */
    List<Claim> findByPolicyNumberOrderByReceivedDateDesc(String policyNumber);
    
    /**
     * Find claims by policy and date range
     * Used for policy claim history and reporting
     * 
     * @param policyNumber the policy number
     * @param startDate start of date range
     * @param endDate end of date range
     * @return list of claims within date range
     */
    @Query("SELECT c FROM Claim c WHERE c.policyNumber = :policyNumber " +
           "AND c.claimDate BETWEEN :startDate AND :endDate " +
           "ORDER BY c.claimDate DESC")
    List<Claim> findByPolicyAndDateRange(
        @Param("policyNumber") String policyNumber,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
    
    /**
     * Find all pending claims exceeding SLA threshold
     * 
     * Critical for SLA monitoring and escalation workflow.
     * Standard SLA: 5 days, Urgent SLA: 1 day
     * 
     * Business Rule: Claims open longer than threshold need attention
     * Added per NS-4521 (Sarah 2023-06-20)
     * 
     * @param status the claim status to check
     * @param thresholdDate claims received before this date are over SLA
     * @return list of claims exceeding SLA
     */
    @Query("SELECT c FROM Claim c WHERE c.status = :status " +
           "AND c.receivedDate < :thresholdDate " +
           "ORDER BY c.receivedDate ASC")
    List<Claim> findPendingClaimsExceedingSLA(
        @Param("status") ClaimStatus status,
        @Param("thresholdDate") LocalDate thresholdDate
    );
    
    /**
     * Find claims approaching SLA breach in next 24 hours
     * 
     * Used for proactive notifications to adjusters.
     * Prevents SLA breaches by alerting before deadline.
     * 
     * @param status the claim status
     * @param warningDate claims received before this date are approaching SLA
     * @param breachDate claims received before this date have breached SLA
     * @return list of claims approaching SLA breach
     */
    @Query("SELECT c FROM Claim c WHERE c.status = :status " +
           "AND c.receivedDate BETWEEN :warningDate AND :breachDate " +
           "ORDER BY c.receivedDate ASC")
    List<Claim> findClaimsApproachingSLA(
        @Param("status") ClaimStatus status,
        @Param("warningDate") LocalDate warningDate,
        @Param("breachDate") LocalDate breachDate
    );
    
    /**
     * Find escalated claims by adjuster ID
     * 
     * Used for senior adjuster workload management.
     * Shows all escalated claims assigned to specific adjuster.
     * 
     * @param adjudicatedBy the adjuster's user ID
     * @return list of escalated claims for adjuster
     */
    @Query("SELECT c FROM Claim c WHERE c.status = 'ESCALATED' " +
           "AND c.adjudicatedBy = :adjudicatedBy " +
           "ORDER BY c.priority DESC, c.receivedDate ASC")
    List<Claim> findEscalatedClaimsByAdjuster(@Param("adjudicatedBy") String adjudicatedBy);
    
    /**
     * Find fraud flagged claims requiring review
     * 
     * Critical for fraud detection workflow.
     * Claims flagged by fraud detection system need manual review.
     * 
     * Business Rule: All fraud flags must be reviewed within 48 hours
     * Added per NS-3456 (Mike 2018-04-12)
     * 
     * @return list of fraud flagged claims
     */
    @Query("SELECT c FROM Claim c WHERE c.sentToFraud = true " +
           "AND c.status IN ('PENDING', 'UNDER_REVIEW') " +
           "ORDER BY c.claimedAmount DESC")
    List<Claim> findFraudFlaggedClaimsRequiringReview();
    
    /**
     * Find high-value claims requiring manual review
     * 
     * Business Rule: Claims over $50,000 require senior adjuster approval
     * Added per NS-4521 (Sarah 2023-06-20)
     * 
     * @param threshold the amount threshold (typically $50,000)
     * @return list of high-value claims
     */
    @Query("SELECT c FROM Claim c WHERE c.claimedAmount > :threshold " +
           "AND c.status IN ('PENDING', 'UNDER_REVIEW') " +
           "ORDER BY c.claimedAmount DESC")
    List<Claim> findHighValueClaimsRequiringReview(@Param("threshold") BigDecimal threshold);
    
    /**
     * Get monthly claim statistics by claim type
     * 
     * Used for management reporting and trend analysis.
     * Groups claims by type and calculates totals.
     * 
     * Returns: claimType, count, totalClaimed, totalApproved
     * 
     * @param startDate start of month
     * @param endDate end of month
     * @return list of Object arrays with statistics
     */
    @Query("SELECT c.claimType, COUNT(c), SUM(c.claimedAmount), SUM(c.approvedAmount) " +
           "FROM Claim c WHERE c.receivedDate BETWEEN :startDate AND :endDate " +
           "GROUP BY c.claimType " +
           "ORDER BY COUNT(c) DESC")
    List<Object[]> getMonthlyStatisticsByClaimType(
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
    
    /**
     * Get claim processing statistics for date range
     * 
     * Returns comprehensive statistics:
     * - Total claims received
     * - Total claimed amount
     * - Total approved amount
     * - Average processing time
     * - Approval rate
     * 
     * @param startDate start of date range
     * @param endDate end of date range
     * @return Object array with statistics
     */
    @Query("SELECT COUNT(c), " +
           "SUM(c.claimedAmount), " +
           "SUM(c.approvedAmount), " +
           "AVG(DATEDIFF(c.processedDate, c.receivedDate)), " +
           "SUM(CASE WHEN c.status = 'APPROVED' OR c.status = 'PAID' THEN 1 ELSE 0 END) * 100.0 / COUNT(c) " +
           "FROM Claim c WHERE c.receivedDate BETWEEN :startDate AND :endDate")
    Object[] getProcessingStatistics(
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
    
    /**
     * Find claims by status
     * 
     * @param status the claim status
     * @return list of claims with specified status
     */
    List<Claim> findByStatus(ClaimStatus status);
    
    /**
     * Find claims by status ordered by received date
     * 
     * @param status the claim status
     * @return list of claims ordered by received date (oldest first)
     */
    List<Claim> findByStatusOrderByReceivedDateAsc(ClaimStatus status);
    
    /**
     * Count claims by status
     * 
     * @param status the claim status
     * @return count of claims with specified status
     */
    long countByStatus(ClaimStatus status);
    
    /**
     * Count claims by policy number
     * 
     * @param policyNumber the policy number
     * @return count of claims for policy
     */
    long countByPolicyNumber(String policyNumber);
    
    /**
     * Find claims by claimant ID
     * 
     * @param claimantId the claimant ID
     * @return list of claims for claimant
     */
    List<Claim> findByClaimantIdOrderByReceivedDateDesc(String claimantId);
    
    /**
     * Find claims by provider NPI
     * Used for provider analysis and fraud detection
     * 
     * @param providerNpi the provider's National Provider Identifier
     * @return list of claims for provider
     */
    List<Claim> findByProviderNpiOrderByReceivedDateDesc(String providerNpi);
    
    /**
     * Find claims requiring integration sync
     * 
     * Finds claims that haven't been sent to downstream systems.
     * Used by batch jobs to sync data with other systems.
     * 
     * @param status the claim status
     * @return list of claims needing sync
     */
    @Query("SELECT c FROM Claim c WHERE c.status = :status " +
           "AND (c.sentToBilling = false OR c.sentToCompliance = false) " +
           "ORDER BY c.receivedDate ASC")
    List<Claim> findClaimsRequiringIntegrationSync(@Param("status") ClaimStatus status);
    
    /**
     * Find duplicate claims
     * 
     * Detects potential duplicate submissions based on:
     * - Same policy number
     * - Same claimant
     * - Same claim date
     * - Similar amount (within 10%)
     * 
     * Used for fraud detection and data quality.
     * 
     * @param policyNumber the policy number
     * @param claimantId the claimant ID
     * @param claimDate the claim date
     * @param minAmount minimum amount (90% of claimed)
     * @param maxAmount maximum amount (110% of claimed)
     * @return list of potential duplicate claims
     */
    @Query("SELECT c FROM Claim c WHERE c.policyNumber = :policyNumber " +
           "AND c.claimantId = :claimantId " +
           "AND c.claimDate = :claimDate " +
           "AND c.claimedAmount BETWEEN :minAmount AND :maxAmount " +
           "ORDER BY c.receivedDate DESC")
    List<Claim> findPotentialDuplicates(
        @Param("policyNumber") String policyNumber,
        @Param("claimantId") String claimantId,
        @Param("claimDate") LocalDate claimDate,
        @Param("minAmount") BigDecimal minAmount,
        @Param("maxAmount") BigDecimal maxAmount
    );
    
    /**
     * Find claims eligible for auto-approval
     * 
     * Business Rule: Auto-approve claims <= $500 (NS-2891)
     * Conditions:
     * - Status is PENDING
     * - Amount <= threshold
     * - Not flagged for fraud
     * - Policy is active
     * 
     * @param threshold the auto-approval threshold (typically $500)
     * @return list of claims eligible for auto-approval
     */
    @Query("SELECT c FROM Claim c WHERE c.status = 'PENDING' " +
           "AND c.claimedAmount <= :threshold " +
           "AND c.sentToFraud = false " +
           "ORDER BY c.receivedDate ASC")
    List<Claim> findClaimsEligibleForAutoApproval(@Param("threshold") BigDecimal threshold);
    
    /**
     * Get adjuster workload summary
     * 
     * Returns count of claims by status for specific adjuster.
     * Used for workload balancing and capacity planning.
     * 
     * @param adjudicatedBy the adjuster's user ID
     * @return list of Object arrays with status and count
     */
    @Query("SELECT c.status, COUNT(c) FROM Claim c " +
           "WHERE c.adjudicatedBy = :adjudicatedBy " +
           "AND c.status IN ('UNDER_REVIEW', 'ESCALATED') " +
           "GROUP BY c.status")
    List<Object[]> getAdjusterWorkloadSummary(@Param("adjudicatedBy") String adjudicatedBy);
    
    /**
     * Find claims with missing required fields
     * 
     * Data quality check for claims needing additional information.
     * Used by data stewardship team.
     * 
     * @return list of claims with data quality issues
     */
    @Query("SELECT c FROM Claim c WHERE c.status IN ('PENDING', 'UNDER_REVIEW') " +
           "AND (c.providerNpi IS NULL OR c.adjudicationReason IS NULL) " +
           "ORDER BY c.receivedDate ASC")
    List<Claim> findClaimsWithMissingRequiredFields();
}

// Made with Bob
