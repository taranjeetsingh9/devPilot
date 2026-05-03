# NovaSure Insurance Claim Processing System

**Last Updated:** May 3, 2026  
**Version:** 3.2.1  
**Status:** ✅ CURRENT

---

## Overview

The NovaSure Claim Processing System handles insurance claims for medical, dental, vision, life, and AUTO insurance products. The system processes approximately 75,000+ claims per day with comprehensive validation and compliance features.

### Key Components

- **CLMPRC01** - Main claim processing program (COBOL)
- **CLMVAL02** - Claim validation program with policy limit checks ⭐ (COBOL)
- **CLMAPI** - API interface for downstream systems (COBOL)
- **CLMUTL** - Utility functions (COBOL)
- **Java Service Layer** - Modern REST API with Spring Boot
- **Node.js Gateway** - API gateway with rate limiting and transformation

### Multi-Layer Architecture

```
┌─────────────────────────────────────┐
│  Downstream Consumer Applications   │
│  (6+ systems: Billing, Portal, etc) │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│      Node.js API Gateway            │
│  - Rate limiting                    │
│  - Request transformation           │
│  - Pre-validation ⭐                │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│      Java Service Layer             │
│  - Business logic validation ⭐     │
│  - Event publishing                 │
│  - Audit logging                    │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│      COBOL Mainframe Layer          │
│  - Core processing (CLMPRC01)       │
│  - Validation (CLMVAL02) ⭐         │
│  - API interface (CLMAPI)           │
└─────────────────────────────────────┘
```

### Supported Claim Types

- **MED** - Medical
- **HOS** - Hospital
- **DEN** - Dental
- **VIS** - Vision
- **LIF** - Life
- **DIS** - Disability
- **AUTO** - Automobile ⭐ (Enhanced validation in NS-4521)

---

## Features

### Validation Features ⭐ NEW (NS-4521)

- ✅ **Policy limit validation** - Claims cannot exceed coverage limits
  - Implemented across COBOL, Java, and Node.js layers
  - Defense-in-depth validation strategy
  - Detailed error messages with claim and policy amounts

### Processing Features

- ✅ Auto-approval for claims ≤ $500 (NS-2891)
- ✅ Manual review for claims > $50,000 (NS-4521)
- ✅ Fraud detection for claims > $10,000 (NS-3456)
- ✅ Real-time event publishing to downstream systems
- ✅ Comprehensive audit logging for compliance

---

## Recent Updates

### Version 3.2.1 (2026-05-03) - NS-4521

✨ **Added AUTO claim validation against policy limits**
- Implemented across COBOL, Java, and Node.js layers
- New error code: `AMOUNT_EXCEEDS_LIMIT`
- Enhanced error messages include claim amount and policy limit
- Prevents claims from exceeding policy coverage

**Files Modified:**
- `CLMVAL02.cbl` - COBOL validation
- `ClaimOrchestrationService.java` - Java validation
- `claimTransformer.js` - Node.js validation

**Downstream Impact:**
- All 6+ consumer applications must handle new error code
- Backward compatible - only adds new error response

---

## Getting Started

### Prerequisites

- Mainframe access (request from IT)
- COBOL compiler version 6.1+
- JCL knowledge
- Java 17+ (for service layer)
- Node.js 18+ (for gateway)
- Git access
- VPN connection to corporate network

### Initial Setup

1. Request mainframe access from IT
2. Get added to CLAIMS-DEV security group
3. Clone repository: `git clone <repo-url>`
4. Contact Mike Johnson (mike.johnson@novasure.com) for onboarding
5. Review this documentation and codebase

---

## API Documentation

### Base URL

```
https://api.novasure.com/claims/v1
```

### Error Codes

| Code | HTTP Status | Description | When It Occurs |
|------|-------------|-------------|----------------|
| `POLICY_NOT_FOUND` | 404 | Policy not found | Policy doesn't exist |
| `INVALID_CLAIM_DATA` | 400 | Required fields missing | Invalid request payload |
| `AMOUNT_EXCEEDS_LIMIT` | 400 | Claim exceeds policy limit | Claim amount > policy coverage ⭐ NEW |

### AMOUNT_EXCEEDS_LIMIT Details ⭐ NEW (NS-4521)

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

**Resolution:**
1. Verify claim amount is correct
2. Check policy coverage limit
3. Contact customer to increase coverage if needed
4. Resubmit with correct amount

---

## Validation Rules

### 1. Policy Limit Validation ⭐ NEW (NS-4521)

**Rule:** Claim amount must not exceed policy coverage limit

**Implementation:**
- **COBOL:** `CLMVAL02.cbl` - Validates against POLICY_MASTER
- **Java:** `ClaimOrchestrationService.java` - Business rule validation
- **Node.js:** `claimTransformer.js` - Pre-validation

**Error Code:** `AMOUNT_EXCEEDS_LIMIT`

**Examples:**
- ✅ Valid: Claim $5,000 with Policy Limit $10,000
- ✅ Valid: Claim $10,000 with Policy Limit $10,000
- ❌ Invalid: Claim $15,000 with Policy Limit $10,000

### 2. Auto-Approval Rules (NS-2891)

**Rule:** Claims ≤ $500 automatically approved

**Conditions:**
- Claim amount ≤ $500.00
- Policy is active
- Not flagged for fraud
- Passes all validation rules

### 3. Manual Review Threshold (NS-4521)

**Rule:** Claims > $50,000 require senior adjuster approval

### 4. Fraud Check Threshold (NS-3456)

**Rule:** Claims > $10,000 sent to fraud detection

---

## Deployment Process

### Dev to SIT Promotion

1. Complete development and testing in DEV
2. Submit change request in ServiceNow
3. Get approval from Mike Johnson
4. Run deployment via CI/CD pipeline
5. Verify in SIT environment
6. Update documentation ✅

### SIT to Production Promotion

1. Complete SIT testing
2. Get sign-off from:
   - Mike Johnson (Senior Developer)
   - Sarah Chen (Developer)
   - Business stakeholders
3. Schedule deployment window (Tuesday 2 AM)
4. Execute production deployment
5. Monitor for 24 hours

---

## Contact Information

### Development Team

- **Mike Johnson** - Senior Developer - mike.johnson@novasure.com ✓
- **Sarah Chen** - Developer - sarah.chen@novasure.com ✓

### Operations Team

- **Operations Desk** - operations@novasure.com
- **After Hours Support** - 1-800-NOVASURE

---

## Additional Resources

- **Git Repository:** Internal Git server
- **SharePoint Site:** https://sharepoint.novasure.com/claims (requires VPN)
- **API Documentation:** See this document
- **Validation Rules:** See this document

---

**Document Status:** ✅ CURRENT  
**Reliability:** ⭐⭐⭐⭐⭐ (5/5 stars)  
**Last Verified:** May 3, 2026  
**Next Update:** As needed with code changes