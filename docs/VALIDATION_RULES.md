# Claim Validation Rules

**Last Updated:** May 3, 2026  
**Version:** 3.2.1

---

## Overview

This document describes all validation rules applied to insurance claims in the NovaSure Claims Processing System. Validation occurs at multiple layers for defense-in-depth security and data integrity.

---

## Validation Layers

1. **Node.js Gateway Layer** - Pre-validation and request transformation
2. **Java Service Layer** - Business rule validation and orchestration
3. **COBOL Mainframe Layer** - Core validation against master data

---

## Validation Rules

### 1. Required Fields Validation

**Rule:** All mandatory fields must be present and non-null

**Error Code:** `INVALID_CLAIM_DATA`  
**HTTP Status:** 400 Bad Request  
**Implementation:** All layers

**Required Fields:**
- Claim ID
- Policy number
- Claim amount
- Claim date
- Claim type (MED, HOS, DEN, VIS, LIF, DIS, AUTO)
- Claimant information

**Example Error:**
```json
{
  "error": "Validation Failed",
  "message": "Required field 'policy_number' is missing",
  "code": "INVALID_CLAIM_DATA",
  "timestamp": "2026-05-03T04:30:00Z"
}
```

---

### 2. Policy Limit Validation ⭐ NEW (NS-4521)

**Rule:** Claim amount must not exceed policy coverage limit

**Error Code:** `AMOUNT_EXCEEDS_LIMIT`  
**HTTP Status:** 400 Bad Request  
**Ticket:** NS-4521  
**Date Added:** May 3, 2026

**Implementation:**
- **COBOL:** `CLMVAL02.cbl` - Validates against POLICY_MASTER table
- **Java:** `ClaimOrchestrationService.java` - Business rule validation
- **Node.js:** `claimTransformer.js` - Pre-validation before COBOL call

**Business Logic:**
```
IF CLAIM-AMOUNT > POLICY-LIMIT THEN
    REJECT with error "Claim amount $X exceeds policy limit $Y"
END-IF
```

**Examples:**
- ✅ **Valid:** Claim $5,000 with Policy Limit $10,000
- ✅ **Valid:** Claim $10,000 with Policy Limit $10,000 (equal is allowed)
- ❌ **Invalid:** Claim $15,000 with Policy Limit $10,000

**Error Response:**
```json
{
  "error": "Validation Failed",
  "message": "Claim amount $15,000.00 exceeds policy limit $10,000.00",
  "code": "AMOUNT_EXCEEDS_LIMIT",
  "timestamp": "2026-05-03T04:30:00Z",
  "details": {
    "claim_amount": 15000.00,
    "policy_limit": 10000.00,
    "policy_number": "POL-2026-12345678"
  }
}
```

**Resolution Steps:**
1. Verify the claim amount is correct
2. Check the policy coverage limit in the system
3. If claim is legitimate, contact customer to increase coverage
4. If claim amount is incorrect, resubmit with correct amount

**Downstream Impact:**
- All 6+ consumer applications must handle this error code
- BillingSystem, CustomerPortal, PolicyManagement, ClaimTracker, ReportingService, AuditSystem

---

### 3. Policy Existence Validation

**Rule:** Policy number must exist in POLICY_MASTER table

**Error Code:** `POLICY_NOT_FOUND`  
**HTTP Status:** 404 Not Found  
**Implementation:** COBOL and Java layers

**Example Error:**
```json
{
  "error": "Policy Not Found",
  "message": "Policy number POL-2026-99999999 does not exist",
  "code": "POLICY_NOT_FOUND",
  "timestamp": "2026-05-03T04:30:00Z"
}
```

---

### 4. Auto-Approval Rules (NS-2891)

**Rule:** Claims ≤ $500 are automatically approved without manual review

**Ticket:** NS-2891  
**Date Added:** March 15, 2021  
**Implementation:** Java layer only

**Conditions for Auto-Approval:**
- Claim amount ≤ $500.00
- Policy is active (not expired or cancelled)
- Not flagged for fraud
- Passes all validation rules (including policy limit check)
- Claim type is eligible for auto-approval

**Benefits:**
- Reduces adjuster workload
- Faster claim processing for simple claims
- Improved customer satisfaction

---

### 5. Manual Review Threshold (NS-4521)

**Rule:** Claims > $50,000 require senior adjuster approval

**Ticket:** NS-4521  
**Date Added:** June 20, 2023  
**Implementation:** Java layer

**Process:**
1. Claim is submitted
2. System detects amount > $50,000
3. Claim is routed to senior adjuster queue
4. SLA tracking begins (5 days standard, 24 hours urgent)
5. Auto-escalation if SLA is breached

**SLA Tracking:**
- **Standard Claims:** 5 business days
- **Urgent Claims:** 24 hours
- **Auto-Escalation:** If SLA breached, escalate to manager

---

### 6. Fraud Check Threshold (NS-3456)

**Rule:** Claims > $10,000 are sent to fraud detection system

**Ticket:** NS-3456  
**Date Added:** April 12, 2018  
**Implementation:** Java layer

**Process:**
1. Claim amount checked
2. If > $10,000, send to fraud detection API
3. Real-time fraud scoring (0-100)
4. If score > 70, flag for manual review
5. If score > 90, automatically reject

**Fraud Indicators:**
- Multiple claims in short time period
- Claim amount near policy limit
- Suspicious claimant patterns
- Historical fraud patterns

---

## Validation Flow

```
┌─────────────────────────────────────┐
│  1. Node.js Gateway                 │
│  - Required fields check            │
│  - Format validation                │
│  - Pre-validation (policy limit) ⭐ │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│  2. Java Service Layer              │
│  - Business rule validation ⭐      │
│  - Auto-approval check              │
│  - Manual review routing            │
│  - Fraud detection                  │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│  3. COBOL Mainframe Layer           │
│  - Policy existence check           │
│  - Policy limit validation ⭐       │
│  - Core business rules              │
└─────────────────────────────────────┘
```

---

## Testing Validation Rules

### Test Case 1: Policy Limit Validation ⭐

**Scenario:** Submit claim exceeding policy limit

**Test Data:**
- Policy Number: POL-2026-12345678
- Policy Limit: $10,000.00
- Claim Amount: $15,000.00

**Expected Result:**
- HTTP Status: 400
- Error Code: `AMOUNT_EXCEEDS_LIMIT`
- Error Message: "Claim amount $15,000.00 exceeds policy limit $10,000.00"

### Test Case 2: Auto-Approval

**Scenario:** Submit small claim for auto-approval

**Test Data:**
- Policy Number: POL-2026-12345678
- Policy Limit: $10,000.00
- Claim Amount: $450.00

**Expected Result:**
- HTTP Status: 201
- Claim Status: APPROVED
- Auto-approved: true

### Test Case 3: Manual Review

**Scenario:** Submit large claim requiring manual review

**Test Data:**
- Policy Number: POL-2026-12345678
- Policy Limit: $100,000.00
- Claim Amount: $75,000.00

**Expected Result:**
- HTTP Status: 201
- Claim Status: PENDING_REVIEW
- Assigned to: Senior Adjuster Queue

---

## Compliance and Audit

All validation failures are logged for compliance and audit purposes:

- **Audit Log Location:** `app/logs/api_health_log.json`
- **Retention Period:** 7 years
- **Audit Fields:**
  - Timestamp
  - User ID
  - Claim ID
  - Validation rule failed
  - Error code
  - Request payload (sanitized)

---

## Contact

For questions about validation rules:
- **Mike Johnson** - mike.johnson@novasure.com
- **Sarah Chen** - sarah.chen@novasure.com

---

**Document Status:** ✅ CURRENT  
**Last Verified:** May 3, 2026  
**Next Review:** As needed with code changes