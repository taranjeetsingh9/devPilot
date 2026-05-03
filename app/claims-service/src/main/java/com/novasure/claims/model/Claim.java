package com.novasure.claims.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Claim Entity - Maps to COBOL CLMCPY.cpy copybook
 * 
 * This entity represents an insurance claim in the NovaSure system.
 * Field mappings correspond to COBOL copybook CLMCPY.cpy (lines 17-179).
 * 
 * IMPORTANT COBOL Compatibility Notes:
 * - All field names match COBOL copybook structure
 * - Date fields use LocalDate (COBOL YYYYMMDD format)
 * - Amounts use BigDecimal (COBOL PIC 9(09)V99)
 * - String lengths match COBOL PIC X(n) definitions
 * - SSN stored as String (COBOL PIC 9(09)) - TODO: Encrypt per NS-1204
 * 
 * Known Issues from COBOL Integration:
 * - Names truncated at 30 chars (COBOL limitation - NS-3344)
 * - Amounts capped at $999,999.99 (packed decimal issue - NS-2891)
 * - Dates must be YYYYMMDD format (COBOL quirk - NS-4521)
 * 
 * Audit Trail:
 * - Uses Spring Data JPA auditing (@CreatedBy, @LastModifiedBy)
 * - Full audit history maintained in AuditService
 * - 7-year retention for regulatory compliance
 * 
 * @author David Chen
 * @author Sarah Patel
 * @version 2.3.1
 * @since 1.0.0
 */
@Entity
@Table(name = "claims", indexes = {
    @Index(name = "idx_claim_policy", columnList = "policyNumber"),
    @Index(name = "idx_claim_status", columnList = "status"),
    @Index(name = "idx_claim_date", columnList = "claimDate"),
    @Index(name = "idx_claim_sla", columnList = "status,receivedDate"),
    @Index(name = "idx_claim_amount", columnList = "claimedAmount")
})
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Claim {

    // ========================================================================
    // PRIMARY KEY & IDENTIFIERS (COBOL: CLM-HDR)
    // ========================================================================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Claim ID - Unique identifier
     * COBOL: CLM-ID PIC X(12)
     * Format: CLM-YYYY-NNNNNN
     */
    @Column(name = "claim_id", unique = true, nullable = false, length = 12)
    @NotBlank(message = "Claim ID is required")
    @Pattern(regexp = "CLM-\\d{4}-\\d{6}", message = "Claim ID must match format CLM-YYYY-NNNNNN")
    private String claimId;
    
    /**
     * Claim Number - Legacy numeric identifier
     * COBOL: CLM-NUM PIC 9(10)
     * TODO: Consolidate with claimId per NS-2891 (Dave 2015)
     */
    @Column(name = "claim_number", length = 10)
    private String claimNumber;
    
    // ========================================================================
    // STATUS & TYPE (COBOL: CLM-HDR)
    // ========================================================================
    
    /**
     * Claim Status
     * COBOL: CLM-STS PIC X(02)
     * Maps to ClaimStatus enum with COBOL code conversion
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @NotNull(message = "Claim status is required")
    private ClaimStatus status;
    
    /**
     * Claim Type
     * COBOL: CLM-TP PIC X(03)
     * Values: MED, HOS, DEN, VIS, LIF, DIS
     */
    @Column(name = "claim_type", nullable = false, length = 10)
    @NotBlank(message = "Claim type is required")
    @Pattern(regexp = "MEDICAL|HOSPITAL|DENTAL|VISION|LIFE|DISABILITY", 
             message = "Invalid claim type")
    private String claimType;
    
    /**
     * Claim Subtype
     * COBOL: CLM-SUBTP PIC X(04)
     * See wiki for subtype codes (which wiki? - Sarah 2021)
     */
    @Column(name = "claim_subtype", length = 10)
    private String claimSubtype;
    
    /**
     * Priority Level
     * COBOL: CLM-PRI PIC 9(01)
     * 1=LOW, 2=MEDIUM, 3=HIGH, 4=URGENT, 5=CRITICAL
     */
    @Column(name = "priority")
    @Min(value = 1, message = "Priority must be between 1 and 5")
    @Max(value = 5, message = "Priority must be between 1 and 5")
    @Builder.Default
    private Integer priority = 2; // Default to MEDIUM
    
    // ========================================================================
    // DATES (COBOL: CLM-HDR)
    // ========================================================================
    
    /**
     * Claim Date - Date of service/incident
     * COBOL: CLMT-DT PIC 9(08) YYYYMMDD
     */
    @Column(name = "claim_date", nullable = false)
    @NotNull(message = "Claim date is required")
    @PastOrPresent(message = "Claim date cannot be in the future")
    private LocalDate claimDate;
    
    /**
     * Received Date - When claim was received by NovaSure
     * COBOL: CLM-RCV-DT PIC 9(08)
     */
    @Column(name = "received_date", nullable = false)
    @NotNull(message = "Received date is required")
    private LocalDate receivedDate;
    
    /**
     * Processed Date - When claim was adjudicated
     * COBOL: CLM-PROC-DT PIC 9(08)
     */
    @Column(name = "processed_date")
    private LocalDate processedDate;
    
    /**
     * Paid Date - When payment was issued
     * COBOL: CLM-PAID-DT PIC 9(08)
     * Sometimes null - handle in code (COBOL comment line 40)
     */
    @Column(name = "paid_date")
    private LocalDate paidDate;
    
    /**
     * Close Date - When claim was closed
     * COBOL: CLM-CLOSE-DT PIC 9(08)
     */
    @Column(name = "close_date")
    private LocalDate closeDate;
    
    // ========================================================================
    // CLAIMANT INFORMATION (COBOL: CLMT-INFO)
    // ========================================================================
    
    /**
     * Claimant ID
     * COBOL: CLMT-ID PIC X(15)
     */
    @Column(name = "claimant_id", nullable = false, length = 15)
    @NotBlank(message = "Claimant ID is required")
    private String claimantId;
    
    /**
     * Policy Number - Links to Policy entity
     * COBOL: CLMT-POL-NUM PIC X(20)
     */
    @Column(name = "policy_number", nullable = false, length = 20)
    @NotBlank(message = "Policy number is required")
    private String policyNumber;
    
    /**
     * Policy relationship - Lazy loaded
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "policy_number", referencedColumnName = "policy_number", 
                insertable = false, updatable = false)
    private Policy policy;
    
    /**
     * Claimant First Name
     * COBOL: CLMT-FNAME PIC X(30)
     * WARNING: COBOL truncates at 30 chars (NS-3344)
     */
    @Column(name = "first_name", nullable = false, length = 30)
    @NotBlank(message = "First name is required")
    @Size(max = 30, message = "First name cannot exceed 30 characters (COBOL limitation)")
    private String firstName;
    
    /**
     * Claimant Last Name
     * COBOL: CLMT-LNAME PIC X(40)
     */
    @Column(name = "last_name", nullable = false, length = 40)
    @NotBlank(message = "Last name is required")
    @Size(max = 40, message = "Last name cannot exceed 40 characters")
    private String lastName;
    
    /**
     * Middle Initial
     * COBOL: CLMT-MI PIC X(01)
     */
    @Column(name = "middle_initial", length = 1)
    @Size(max = 1, message = "Middle initial must be 1 character")
    private String middleInitial;
    
    /**
     * Date of Birth
     * COBOL: CLMT-DOB PIC 9(08)
     */
    @Column(name = "date_of_birth", nullable = false)
    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;
    
    /**
     * Social Security Number
     * COBOL: CLMT-SSN PIC 9(09)
     * TODO: Encrypt this field per NS-1204 (Dave 2015)
     * TODO: Still not encrypted (Sarah 2021)
     * SECURITY RISK: Stored in plain text!
     */
    @Column(name = "ssn", length = 9)
    @Pattern(regexp = "\\d{9}", message = "SSN must be 9 digits")
    private String ssn;
    
    /**
     * Phone Number
     * COBOL: CLMT-PHONE PIC X(15)
     */
    @Column(name = "phone", length = 15)
    @Pattern(regexp = "\\d{10,15}", message = "Phone must be 10-15 digits")
    private String phone;
    
    /**
     * Email Address
     * COBOL: CLMT-EMAIL PIC X(60)
     * Added 2017 - not validated anywhere (COBOL comment line 57)
     */
    @Column(name = "email", length = 60)
    @Email(message = "Invalid email format")
    @Size(max = 60, message = "Email cannot exceed 60 characters")
    private String email;
    
    // ========================================================================
    // ADDRESS (COBOL: CLMT-ADDR)
    // ========================================================================
    
    @Column(name = "address_line1", length = 50)
    @Size(max = 50, message = "Address line 1 cannot exceed 50 characters")
    private String addressLine1;
    
    @Column(name = "address_line2", length = 50)
    @Size(max = 50, message = "Address line 2 cannot exceed 50 characters")
    private String addressLine2;
    
    @Column(name = "city", length = 30)
    @Size(max = 30, message = "City cannot exceed 30 characters")
    private String city;
    
    @Column(name = "state", length = 2)
    @Size(min = 2, max = 2, message = "State must be 2 characters")
    private String state;
    
    @Column(name = "zip_code", length = 10)
    @Pattern(regexp = "\\d{5}(-\\d{4})?", message = "ZIP must be 5 or 9 digits")
    private String zipCode;
    
    @Column(name = "country", length = 3)
    @Size(max = 3, message = "Country code must be 3 characters")
    @Builder.Default
    private String country = "USA"; // Always USA for now (COBOL comment line 69)
    
    // ========================================================================
    // FINANCIAL INFORMATION (COBOL: CLM-FIN)
    // ========================================================================
    
    /**
     * Claimed Amount
     * COBOL: CLM-AMT PIC 9(09)V99
     * WARNING: COBOL caps at $999,999.99 due to packed decimal (NS-2891)
     */
    @Column(name = "claimed_amount", nullable = false, precision = 11, scale = 2)
    @NotNull(message = "Claimed amount is required")
    @DecimalMin(value = "0.01", message = "Claimed amount must be positive")
    @DecimalMax(value = "999999.99", message = "Amount exceeds COBOL limit of $999,999.99")
    private BigDecimal claimedAmount;
    
    /**
     * Approved Amount
     * COBOL: CLM-APPR-AMT PIC 9(09)V99
     * May be less than claimed amount
     */
    @Column(name = "approved_amount", precision = 11, scale = 2)
    @DecimalMin(value = "0.00", message = "Approved amount cannot be negative")
    private BigDecimal approvedAmount;
    
    /**
     * Paid Amount
     * COBOL: CLM-PAID-AMT PIC 9(09)V99
     * Should match approved but sometimes doesn't (COBOL comment line 78)
     */
    @Column(name = "paid_amount", precision = 11, scale = 2)
    @DecimalMin(value = "0.00", message = "Paid amount cannot be negative")
    private BigDecimal paidAmount;
    
    /**
     * Deductible Applied
     * COBOL: CLM-DED PIC 9(07)V99
     */
    @Column(name = "deductible", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Deductible cannot be negative")
    @Builder.Default
    private BigDecimal deductible = BigDecimal.ZERO;
    
    /**
     * Coinsurance Percentage
     * COBOL: CLM-COINS PIC 9(03)V99
     */
    @Column(name = "coinsurance_percent", precision = 5, scale = 2)
    @DecimalMin(value = "0.00", message = "Coinsurance cannot be negative")
    @DecimalMax(value = "100.00", message = "Coinsurance cannot exceed 100%")
    @Builder.Default
    private BigDecimal coinsurancePercent = BigDecimal.ZERO;
    
    /**
     * Copay Amount
     * COBOL: CLM-COPAY PIC 9(05)V99
     */
    @Column(name = "copay", precision = 7, scale = 2)
    @DecimalMin(value = "0.00", message = "Copay cannot be negative")
    @Builder.Default
    private BigDecimal copay = BigDecimal.ZERO;
    
    /**
     * Out of Pocket Amount
     * COBOL: CLM-OOP PIC 9(07)V99
     */
    @Column(name = "out_of_pocket", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Out of pocket cannot be negative")
    @Builder.Default
    private BigDecimal outOfPocket = BigDecimal.ZERO;
    
    /**
     * Tax Amount
     * COBOL: CLM-TAX PIC 9(07)V99
     * Only for certain states (COBOL comment line 88)
     */
    @Column(name = "tax_amount", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Tax cannot be negative")
    @Builder.Default
    private BigDecimal taxAmount = BigDecimal.ZERO;
    
    /**
     * Currency Code
     * COBOL: CLM-CURR PIC X(03)
     * Always USD but field exists (COBOL comment line 90)
     */
    @Column(name = "currency", length = 3)
    @Builder.Default
    private String currency = "USD";
    
    // ========================================================================
    // PROVIDER INFORMATION (COBOL: PROV-INFO)
    // ========================================================================
    
    @Column(name = "provider_id", length = 15)
    private String providerId;
    
    @Column(name = "provider_npi", length = 10)
    @Pattern(regexp = "\\d{10}", message = "NPI must be 10 digits")
    private String providerNpi;
    
    @Column(name = "provider_name", length = 60)
    @Size(max = 60, message = "Provider name cannot exceed 60 characters")
    private String providerName;
    
    @Column(name = "provider_tax_id", length = 12)
    private String providerTaxId;
    
    @Column(name = "provider_specialty", length = 4)
    private String providerSpecialty;
    
    // ========================================================================
    // ADJUDICATION (COBOL: ADJ-INFO)
    // ========================================================================
    
    @Column(name = "adjudication_code", length = 4)
    private String adjudicationCode;
    
    @Column(name = "adjudication_reason", length = 200)
    @Size(max = 200, message = "Adjudication reason cannot exceed 200 characters")
    private String adjudicationReason;
    
    @Column(name = "adjudicated_by", length = 30)
    @Size(max = 30, message = "Adjudicator name cannot exceed 30 characters")
    private String adjudicatedBy;
    
    @Column(name = "adjudication_date")
    private LocalDate adjudicationDate;
    
    @Column(name = "adjudication_notes", length = 500)
    @Size(max = 500, message = "Notes cannot exceed 500 characters")
    private String adjudicationNotes;
    
    // ========================================================================
    // SYSTEM FIELDS (COBOL: SYS-INFO)
    // ========================================================================
    
    @CreatedDate
    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;
    
    @CreatedBy
    @Column(name = "created_by", length = 20, updatable = false)
    private String createdBy;
    
    @LastModifiedDate
    @Column(name = "updated_date")
    private LocalDateTime updatedDate;
    
    @LastModifiedBy
    @Column(name = "updated_by", length = 20)
    private String updatedBy;
    
    /**
     * Record Version - Increments on each update
     * COBOL: REC-VER PIC 9(05)
     */
    @Version
    @Column(name = "version")
    private Integer version;
    
    /**
     * Record Source
     * COBOL: REC-SRC PIC X(10)
     * Values: WEB, BATCH, API, MANUAL
     */
    @Column(name = "record_source", length = 10)
    @Builder.Default
    private String recordSource = "API";
    
    /**
     * Soft Delete Flag
     * COBOL: REC-DEL-FLG PIC X(01)
     */
    @Column(name = "deleted")
    @Builder.Default
    private Boolean deleted = false;
    
    // ========================================================================
    // INTEGRATION FLAGS (COBOL: INTEG-FLAGS)
    // ========================================================================
    
    @Column(name = "sent_to_billing")
    @Builder.Default
    private Boolean sentToBilling = false;
    
    @Column(name = "sent_to_fraud")
    @Builder.Default
    private Boolean sentToFraud = false;
    
    @Column(name = "sent_to_policy")
    @Builder.Default
    private Boolean sentToPolicy = false;
    
    @Column(name = "sent_to_customer")
    @Builder.Default
    private Boolean sentToCustomer = false;
    
    @Column(name = "sent_to_reporting")
    @Builder.Default
    private Boolean sentToReporting = false;
    
    @Column(name = "sent_to_compliance")
    @Builder.Default
    private Boolean sentToCompliance = false;
    
    // ========================================================================
    // CALCULATED FIELDS (Not in COBOL)
    // ========================================================================
    
    /**
     * Check if claim is over SLA threshold
     * Standard SLA: 5 days, Urgent: 24 hours
     * 
     * @return true if claim exceeds SLA
     */
    public boolean isOverSLA() {
        if (status.isTerminal()) {
            return false; // Terminal states don't have SLA
        }
        
        LocalDate now = LocalDate.now();
        long daysOpen = ChronoUnit.DAYS.between(receivedDate, now);
        
        // Urgent claims: 24 hours (1 day)
        if (priority >= 4) {
            return daysOpen > 1;
        }
        
        // Standard claims: 5 days
        return daysOpen > 5;
    }
    
    /**
     * Check if claim requires escalation
     * Escalation triggers:
     * - Amount > $50,000 (NS-4521)
     * - Over SLA by 4+ days
     * - Already flagged for fraud
     * 
     * @return true if escalation is required
     */
    public boolean requiresEscalation() {
        // Already escalated
        if (status == ClaimStatus.ESCALATED) {
            return false;
        }
        
        // High amount threshold
        if (claimedAmount.compareTo(new BigDecimal("50000.00")) > 0) {
            return true;
        }
        
        // SLA breach
        if (receivedDate != null) {
            long daysOpen = ChronoUnit.DAYS.between(receivedDate, LocalDate.now());
            if (daysOpen > 4 && status == ClaimStatus.UNDER_REVIEW) {
                return true;
            }
        }
        
        // Fraud flag
        return sentToFraud && status == ClaimStatus.UNDER_REVIEW;
    }
    
    /**
     * Get full claimant name
     * 
     * @return formatted full name
     */
    public String getFullName() {
        StringBuilder name = new StringBuilder(firstName);
        if (middleInitial != null && !middleInitial.isEmpty()) {
            name.append(" ").append(middleInitial).append(".");
        }
        name.append(" ").append(lastName);
        return name.toString();
    }
    
    /**
     * Get days since received
     * 
     * @return number of days claim has been open
     */
    public long getDaysSinceReceived() {
        if (receivedDate == null) {
            return 0;
        }
        return ChronoUnit.DAYS.between(receivedDate, LocalDate.now());
    }
    
    /**
     * Check if eligible for auto-approval
     * Auto-approve if amount <= $500 (NS-2891)
     * 
     * @return true if eligible for auto-approval
     */
    public boolean isEligibleForAutoApproval() {
        return claimedAmount.compareTo(new BigDecimal("500.00")) <= 0
            && status == ClaimStatus.PENDING
            && !sentToFraud;
    }
}

// Made with Bob
