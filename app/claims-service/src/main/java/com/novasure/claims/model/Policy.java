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
import java.util.ArrayList;
import java.util.List;

/**
 * Policy Entity - Maps to COBOL POLCPY.cpy copybook
 * 
 * Represents an insurance policy in the NovaSure system.
 * Field mappings correspond to COBOL copybook POLCPY.cpy (lines 14-203).
 * 
 * IMPORTANT COBOL Compatibility Notes:
 * - Mike Johnson liked full words instead of abbreviations (POLCPY comment line 7)
 * - Different naming convention than CLMCPY (historical inconsistency)
 * - Policy number format: POL-YYYY-NNNNNNNN
 * - Denormalized fields for performance (Mike's idea - line 28)
 * 
 * Coverage Types:
 * - HEALTH: Medical, hospital, dental, vision coverage
 * - AUTO: Vehicle insurance
 * - HOME: Property and homeowner's insurance
 * - LIFE: Life insurance policies
 * 
 * Business Rules:
 * - Policy must be ACTIVE for claims to be processed
 * - Claim date must fall within policy effective/expiry dates
 * - Deductible and out-of-pocket tracking per calendar year
 * - Premium payment grace period varies by policy type
 * 
 * @author David Chen
 * @author Sarah Patel
 * @version 2.3.1
 * @since 1.0.0
 */
@Entity
@Table(name = "policies", indexes = {
    @Index(name = "idx_policy_number", columnList = "policy_number", unique = true),
    @Index(name = "idx_policy_status", columnList = "policy_status"),
    @Index(name = "idx_policy_holder", columnList = "holder_id"),
    @Index(name = "idx_policy_dates", columnList = "policy_effective_date,policy_expiry_date")
})
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Policy {

    // ========================================================================
    // PRIMARY KEY
    // ========================================================================
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // ========================================================================
    // POLICY HEADER (COBOL: POLICY-HEADER)
    // ========================================================================
    
    /**
     * Policy Number - Unique identifier
     * COBOL: POLICY-NUMBER PIC X(20)
     * Format: POL-YYYY-NNNNNNNN
     */
    @Column(name = "policy_number", unique = true, nullable = false, length = 20)
    @NotBlank(message = "Policy number is required")
    @Pattern(regexp = "POL-\\d{4}-\\d{8}", message = "Policy number must match format POL-YYYY-NNNNNNNN")
    private String policyNumber;
    
    /**
     * Policy Status
     * COBOL: POLICY-STATUS PIC X(10)
     * Values: ACTIVE, INACTIVE, SUSPENDED, CANCELLED, LAPSED, EXPIRED, PENDING, TERMINATED
     */
    @Column(name = "policy_status", nullable = false, length = 15)
    @NotBlank(message = "Policy status is required")
    @Pattern(regexp = "ACTIVE|INACTIVE|SUSPENDED|CANCELLED|LAPSED|EXPIRED|PENDING|TERMINATED",
             message = "Invalid policy status")
    private String policyStatus;
    
    /**
     * Policy Type
     * COBOL: POLICY-TYPE PIC X(15)
     * Values: INDIVIDUAL, FAMILY, GROUP, CORPORATE
     */
    @Column(name = "policy_type", nullable = false, length = 15)
    @NotBlank(message = "Policy type is required")
    @Pattern(regexp = "INDIVIDUAL|FAMILY|GROUP|CORPORATE", message = "Invalid policy type")
    private String policyType;
    
    /**
     * Product Code
     * COBOL: PRODUCT-CODE PIC X(10)
     * Links to product master table
     */
    @Column(name = "product_code", length = 10)
    private String productCode;
    
    /**
     * Product Name
     * COBOL: PRODUCT-NAME PIC X(50)
     * Denormalized for performance (Mike's idea - POLCPY line 28)
     */
    @Column(name = "product_name", length = 50)
    @Size(max = 50, message = "Product name cannot exceed 50 characters")
    private String productName;
    
    /**
     * Policy Effective Date
     * COBOL: POLICY-EFFECTIVE-DATE PIC 9(08)
     */
    @Column(name = "policy_effective_date", nullable = false)
    @NotNull(message = "Effective date is required")
    private LocalDate policyEffectiveDate;
    
    /**
     * Policy Expiry Date
     * COBOL: POLICY-EXPIRY-DATE PIC 9(08)
     */
    @Column(name = "policy_expiry_date", nullable = false)
    @NotNull(message = "Expiry date is required")
    private LocalDate policyExpiryDate;
    
    /**
     * Policy Issue Date
     * COBOL: POLICY-ISSUE-DATE PIC 9(08)
     */
    @Column(name = "policy_issue_date")
    private LocalDate policyIssueDate;
    
    /**
     * Policy Cancel Date
     * COBOL: POLICY-CANCEL-DATE PIC 9(08)
     * Only populated if cancelled
     */
    @Column(name = "policy_cancel_date")
    private LocalDate policyCancelDate;
    
    /**
     * Policy Renew Date
     * COBOL: POLICY-RENEW-DATE PIC 9(08)
     */
    @Column(name = "policy_renew_date")
    private LocalDate policyRenewDate;
    
    // ========================================================================
    // POLICYHOLDER INFO (COBOL: POLICYHOLDER)
    // ========================================================================
    
    /**
     * Holder ID
     * COBOL: HOLDER-ID PIC X(15)
     */
    @Column(name = "holder_id", nullable = false, length = 15)
    @NotBlank(message = "Holder ID is required")
    private String holderId;
    
    @Column(name = "holder_first_name", nullable = false, length = 30)
    @NotBlank(message = "Holder first name is required")
    @Size(max = 30, message = "First name cannot exceed 30 characters")
    private String holderFirstName;
    
    @Column(name = "holder_last_name", nullable = false, length = 40)
    @NotBlank(message = "Holder last name is required")
    @Size(max = 40, message = "Last name cannot exceed 40 characters")
    private String holderLastName;
    
    @Column(name = "holder_middle_initial", length = 1)
    @Size(max = 1, message = "Middle initial must be 1 character")
    private String holderMiddleInitial;
    
    @Column(name = "holder_date_of_birth", nullable = false)
    @NotNull(message = "Holder date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private LocalDate holderDateOfBirth;
    
    /**
     * Holder SSN
     * COBOL: HOLDER-SSN PIC 9(09)
     * TODO: Mask this in logs per NS-3344
     */
    @Column(name = "holder_ssn", length = 9)
    @Pattern(regexp = "\\d{9}", message = "SSN must be 9 digits")
    private String holderSsn;
    
    /**
     * Holder Gender
     * COBOL: HOLDER-GENDER PIC X(01)
     * M=MALE, F=FEMALE, O=OTHER, U=UNKNOWN
     */
    @Column(name = "holder_gender", length = 1)
    @Pattern(regexp = "[MFOU]", message = "Gender must be M, F, O, or U")
    private String holderGender;
    
    /**
     * Marital Status
     * COBOL: HOLDER-MARITAL-STATUS PIC X(01)
     * S=SINGLE, M=MARRIED, D=DIVORCED, W=WIDOWED
     */
    @Column(name = "holder_marital_status", length = 1)
    @Pattern(regexp = "[SMDW]", message = "Marital status must be S, M, D, or W")
    private String holderMaritalStatus;
    
    @Column(name = "holder_phone_primary", length = 15)
    @Pattern(regexp = "\\d{10,15}", message = "Phone must be 10-15 digits")
    private String holderPhonePrimary;
    
    @Column(name = "holder_phone_secondary", length = 15)
    @Pattern(regexp = "\\d{10,15}", message = "Phone must be 10-15 digits")
    private String holderPhoneSecondary;
    
    @Column(name = "holder_email", length = 60)
    @Email(message = "Invalid email format")
    @Size(max = 60, message = "Email cannot exceed 60 characters")
    private String holderEmail;
    
    // ========================================================================
    // MAILING ADDRESS (COBOL: MAILING-ADDRESS)
    // ========================================================================
    
    @Column(name = "mail_address_line1", length = 50)
    @Size(max = 50, message = "Address line 1 cannot exceed 50 characters")
    private String mailAddressLine1;
    
    @Column(name = "mail_address_line2", length = 50)
    @Size(max = 50, message = "Address line 2 cannot exceed 50 characters")
    private String mailAddressLine2;
    
    @Column(name = "mail_city", length = 30)
    @Size(max = 30, message = "City cannot exceed 30 characters")
    private String mailCity;
    
    @Column(name = "mail_state", length = 2)
    @Size(min = 2, max = 2, message = "State must be 2 characters")
    private String mailState;
    
    @Column(name = "mail_zip_code", length = 10)
    @Pattern(regexp = "\\d{5}(-\\d{4})?", message = "ZIP must be 5 or 9 digits")
    private String mailZipCode;
    
    @Column(name = "mail_country", length = 3)
    @Size(max = 3, message = "Country code must be 3 characters")
    @Builder.Default
    private String mailCountry = "USA";
    
    // ========================================================================
    // COVERAGE DETAILS (COBOL: COVERAGE-INFO)
    // ========================================================================
    
    /**
     * Coverage Level
     * COBOL: COVERAGE-LEVEL PIC X(10)
     * Values: BASIC, STANDARD, PREMIUM, PLATINUM
     */
    @Column(name = "coverage_level", length = 10)
    @Pattern(regexp = "BASIC|STANDARD|PREMIUM|PLATINUM", message = "Invalid coverage level")
    private String coverageLevel;
    
    @Column(name = "coverage_start_date")
    private LocalDate coverageStartDate;
    
    @Column(name = "coverage_end_date")
    private LocalDate coverageEndDate;
    
    /**
     * Annual Deductible
     * COBOL: ANNUAL-DEDUCTIBLE PIC 9(07)V99
     */
    @Column(name = "annual_deductible", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Deductible cannot be negative")
    @Builder.Default
    private BigDecimal annualDeductible = BigDecimal.ZERO;
    
    /**
     * Deductible Met Year-to-Date
     * COBOL: DEDUCTIBLE-MET-YTD PIC 9(07)V99
     */
    @Column(name = "deductible_met_ytd", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Deductible met cannot be negative")
    @Builder.Default
    private BigDecimal deductibleMetYtd = BigDecimal.ZERO;
    
    /**
     * Out of Pocket Maximum
     * COBOL: OUT-OF-POCKET-MAX PIC 9(07)V99
     */
    @Column(name = "out_of_pocket_max", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Out of pocket max cannot be negative")
    @Builder.Default
    private BigDecimal outOfPocketMax = BigDecimal.ZERO;
    
    /**
     * Out of Pocket Met Year-to-Date
     * COBOL: OUT-OF-POCKET-MET-YTD PIC 9(07)V99
     */
    @Column(name = "out_of_pocket_met_ytd", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Out of pocket met cannot be negative")
    @Builder.Default
    private BigDecimal outOfPocketMetYtd = BigDecimal.ZERO;
    
    /**
     * Coinsurance Percentage
     * COBOL: COINSURANCE-PERCENT PIC 9(03)V99
     * Like 80.00 for 80%
     */
    @Column(name = "coinsurance_percent", precision = 5, scale = 2)
    @DecimalMin(value = "0.00", message = "Coinsurance cannot be negative")
    @DecimalMax(value = "100.00", message = "Coinsurance cannot exceed 100%")
    @Builder.Default
    private BigDecimal coinsurancePercent = new BigDecimal("80.00");
    
    @Column(name = "copay_primary_care", precision = 7, scale = 2)
    @DecimalMin(value = "0.00", message = "Copay cannot be negative")
    @Builder.Default
    private BigDecimal copayPrimaryCare = BigDecimal.ZERO;
    
    @Column(name = "copay_specialist", precision = 7, scale = 2)
    @DecimalMin(value = "0.00", message = "Copay cannot be negative")
    @Builder.Default
    private BigDecimal copaySpecialist = BigDecimal.ZERO;
    
    @Column(name = "copay_emergency", precision = 7, scale = 2)
    @DecimalMin(value = "0.00", message = "Copay cannot be negative")
    @Builder.Default
    private BigDecimal copayEmergency = BigDecimal.ZERO;
    
    @Column(name = "copay_urgent_care", precision = 7, scale = 2)
    @DecimalMin(value = "0.00", message = "Copay cannot be negative")
    @Builder.Default
    private BigDecimal copayUrgentCare = BigDecimal.ZERO;
    
    // ========================================================================
    // PREMIUM INFORMATION (COBOL: PREMIUM-INFO)
    // ========================================================================
    
    /**
     * Premium Amount (Monthly)
     * COBOL: PREMIUM-AMOUNT PIC 9(07)V99
     */
    @Column(name = "premium_amount", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Premium cannot be negative")
    @Builder.Default
    private BigDecimal premiumAmount = BigDecimal.ZERO;
    
    /**
     * Premium Frequency
     * COBOL: PREMIUM-FREQUENCY PIC X(10)
     * Values: MONTHLY, QUARTERLY, SEMI-ANNUAL, ANNUAL
     */
    @Column(name = "premium_frequency", length = 15)
    @Pattern(regexp = "MONTHLY|QUARTERLY|SEMI-ANNUAL|ANNUAL", message = "Invalid premium frequency")
    @Builder.Default
    private String premiumFrequency = "MONTHLY";
    
    @Column(name = "premium_due_date")
    private LocalDate premiumDueDate;
    
    @Column(name = "premium_paid_date")
    private LocalDate premiumPaidDate;
    
    @Column(name = "premium_paid_amount", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Paid amount cannot be negative")
    @Builder.Default
    private BigDecimal premiumPaidAmount = BigDecimal.ZERO;
    
    /**
     * Premium Past Due Flag
     * COBOL: PREMIUM-PAST-DUE-FLAG PIC X(01)
     */
    @Column(name = "premium_past_due")
    @Builder.Default
    private Boolean premiumPastDue = false;
    
    /**
     * Grace Period in Days
     * COBOL: PREMIUM-GRACE-PERIOD PIC 9(03)
     */
    @Column(name = "premium_grace_period")
    @Min(value = 0, message = "Grace period cannot be negative")
    @Builder.Default
    private Integer premiumGracePeriod = 30;
    
    @Column(name = "last_payment_date")
    private LocalDate lastPaymentDate;
    
    @Column(name = "last_payment_amount", precision = 9, scale = 2)
    @DecimalMin(value = "0.00", message = "Payment amount cannot be negative")
    @Builder.Default
    private BigDecimal lastPaymentAmount = BigDecimal.ZERO;
    
    @Column(name = "last_payment_method", length = 10)
    private String lastPaymentMethod;
    
    // ========================================================================
    // CLAIMS SUMMARY (COBOL: CLAIMS-SUMMARY)
    // Denormalized for reporting performance
    // ========================================================================
    
    @Column(name = "total_claims_count")
    @Builder.Default
    private Integer totalClaimsCount = 0;
    
    @Column(name = "total_claims_amount", precision = 13, scale = 2)
    @Builder.Default
    private BigDecimal totalClaimsAmount = BigDecimal.ZERO;
    
    @Column(name = "total_paid_amount", precision = 13, scale = 2)
    @Builder.Default
    private BigDecimal totalPaidAmount = BigDecimal.ZERO;
    
    @Column(name = "last_claim_date")
    private LocalDate lastClaimDate;
    
    @Column(name = "last_claim_number", length = 12)
    private String lastClaimNumber;
    
    @Column(name = "open_claims_count")
    @Builder.Default
    private Integer openClaimsCount = 0;
    
    @Column(name = "denied_claims_count")
    @Builder.Default
    private Integer deniedClaimsCount = 0;
    
    // ========================================================================
    // SYSTEM FIELDS (COBOL: SYSTEM-FIELDS)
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
    
    @Version
    @Column(name = "version")
    private Integer version;
    
    @Column(name = "record_source", length = 10)
    @Builder.Default
    private String recordSource = "API";
    
    @Column(name = "deleted")
    @Builder.Default
    private Boolean deleted = false;
    
    // ========================================================================
    // RELATIONSHIPS
    // ========================================================================
    
    /**
     * Claims associated with this policy
     * One-to-many relationship
     */
    @OneToMany(mappedBy = "policy", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @Builder.Default
    private List<Claim> claims = new ArrayList<>();
    
    // ========================================================================
    // BUSINESS LOGIC METHODS
    // ========================================================================
    
    /**
     * Check if policy is currently active
     * 
     * @return true if policy is active and within effective dates
     */
    public boolean isActive() {
        if (!"ACTIVE".equals(policyStatus)) {
            return false;
        }
        
        LocalDate today = LocalDate.now();
        return !today.isBefore(policyEffectiveDate) && !today.isAfter(policyExpiryDate);
    }
    
    /**
     * Check if policy covers a specific date
     * 
     * @param date the date to check
     * @return true if date is within policy coverage period
     */
    public boolean coversDate(LocalDate date) {
        if (date == null) {
            return false;
        }
        return !date.isBefore(policyEffectiveDate) && !date.isAfter(policyExpiryDate);
    }
    
    /**
     * Get remaining deductible for current year
     * 
     * @return remaining deductible amount
     */
    public BigDecimal getRemainingDeductible() {
        BigDecimal remaining = annualDeductible.subtract(deductibleMetYtd);
        return remaining.max(BigDecimal.ZERO);
    }
    
    /**
     * Get remaining out-of-pocket for current year
     * 
     * @return remaining out-of-pocket amount
     */
    public BigDecimal getRemainingOutOfPocket() {
        BigDecimal remaining = outOfPocketMax.subtract(outOfPocketMetYtd);
        return remaining.max(BigDecimal.ZERO);
    }
    
    /**
     * Check if deductible is fully met
     * 
     * @return true if deductible is met
     */
    public boolean isDeductibleMet() {
        return deductibleMetYtd.compareTo(annualDeductible) >= 0;
    }
    
    /**
     * Check if out-of-pocket maximum is reached
     * 
     * @return true if OOP max is reached
     */
    public boolean isOutOfPocketMaxReached() {
        return outOfPocketMetYtd.compareTo(outOfPocketMax) >= 0;
    }
    
    /**
     * Get full policyholder name
     * 
     * @return formatted full name
     */
    public String getHolderFullName() {
        StringBuilder name = new StringBuilder(holderFirstName);
        if (holderMiddleInitial != null && !holderMiddleInitial.isEmpty()) {
            name.append(" ").append(holderMiddleInitial).append(".");
        }
        name.append(" ").append(holderLastName);
        return name.toString();
    }
    
    /**
     * Check if premium payment is overdue
     * 
     * @return true if payment is past due date plus grace period
     */
    public boolean isPremiumOverdue() {
        if (premiumDueDate == null || premiumPastDue) {
            return premiumPastDue;
        }
        
        LocalDate gracePeriodEnd = premiumDueDate.plusDays(premiumGracePeriod);
        return LocalDate.now().isAfter(gracePeriodEnd);
    }
}

// Made with Bob
