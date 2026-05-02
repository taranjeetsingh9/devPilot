# NovaSure Insurance Claim Processing System

**Last Updated:** March 15, 2022  
**Author:** Dave Mitchell (dave.mitchell@novasure.com)  
**Status:** ⚠️ OUTDATED - DO NOT RELY ON THIS DOCUMENTATION

---

## ⚠️ WARNING

This documentation is severely out of date. Many sections reference systems, processes, and people that no longer exist. Use at your own risk.

If you're a new developer, good luck. Seriously.

---

## Table of Contents

1. [Overview](#overview)
2. [System Architecture](#system-architecture)
3. [Getting Started](#getting-started)
4. [Development Environment](#development-environment)
5. [Deployment Process](#deployment-process)
6. [API Documentation](#api-documentation)
7. [Database Schema](#database-schema)
8. [Troubleshooting](#troubleshooting)
9. [Contact Information](#contact-information)

---

## Overview

The NovaSure Claim Processing System handles insurance claims for medical, dental, vision, and life insurance products. The system processes approximately 50,000 claims per day (as of 2019 - probably more now).

### Key Components

- **CLMPRC01** - Main claim processing program
- **CLMVAL02** - Claim validation program  
- **CLMAPI** - API interface for downstream systems
- **CLMUTL** - Utility functions
- **LEGASYS Interface** - Legacy system integration (DECOMMISSIONED 2019 - ignore this)

### Supported Claim Types

- Medical (MED)
- Hospital (HOS)
- Dental (DEN)
- Vision (VIS)
- Life (LIF)
- Disability (DIS)
- Accident (ACC) - **DEPRECATED - No longer used**

---

## System Architecture

```
┌─────────────────┐
│  Web Portal     │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│   CLMAPI        │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│   CLMPRC01      │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│  LEGASYS        │  ← THIS NO LONGER EXISTS
└─────────────────┘
```

**Note:** This diagram is from 2018 and doesn't show the fraud detection system, compliance checker, or several other components that were added later.

---

## Getting Started

### Prerequisites

- Mainframe access (ask Dave for credentials) **← Dave left in 2023**
- COBOL compiler version 4.2 or higher **← We're on version 6.1 now**
- JCL knowledge
- Access to LEGASYS system **← DECOMMISSIONED**
- VPN connection to corporate network

### Initial Setup

1. Request mainframe access from IT
2. Get added to the CLAIMS-DEV security group
3. Ask Dave for the setup guide **← Dave is gone, nobody knows where the guide is**
4. Clone the repository from SVN **← We moved to Git in 2020**
5. Run the setup script: `./setup.sh` **← This script doesn't exist**

---

## Development Environment

### Required Tools

- **TSO/ISPF** - For mainframe development
- **File Manager** - For dataset management
- **SDSF** - For job monitoring
- **LEGASYS Client** - For testing legacy integration **← NO LONGER NEEDED**

### Dataset Naming Conventions

Development datasets follow this pattern:
```
NOVASURE.DEV.CLAIM.MASTER
NOVASURE.DEV.POLICY.MASTER
NOVASURE.DEV.LEGASYS.INTERFACE  ← IGNORE THIS
```

SIT datasets use different names but I don't remember what they are. Ask Dave. **← DAVE IS GONE**

### Compiling COBOL Programs

```jcl
//COMPILE  JOB ...
//STEP1    EXEC PGM=IGYCRCTL
// ... (rest of JCL here)
```

**TODO:** Add complete compile JCL example

---

## Deployment Process

### Dev to SIT Promotion

1. Complete development and testing in DEV
2. Submit change request in ServiceNow **← Ticket number format changed in 2023**
3. Get approval from Dave **← Dave left**
4. Run deployment script: `./deploy_to_sit.sh` **← Script location unknown**
5. Verify in SIT environment
6. Update documentation **← Nobody does this**

### SIT to Production Promotion

1. Complete SIT testing
2. Get sign-off from:
   - Dave Mitchell (Development Lead) **← Left 2023**
   - Mike Johnson (Operations) **← Still here!**
   - Sarah Chen (QA) **← Still here!**
   - Business stakeholders
3. Schedule deployment window (usually Tuesday 2 AM)
4. Run production deployment
5. Monitor for 24 hours

**IMPORTANT:** Production deployments require a rollback plan. See the deployment guide for details. **← What deployment guide? Where is it?**

---

## API Documentation

### Base URL

```
https://api.novasure.com/claims/v1
```

**Note:** This might be wrong. The API might be at `/v2` now. Check with Mike.

### Endpoints

#### Submit Claim

```
POST /submit_claim
```

**Request Body:**
```json
{
  "claim_id": "CLM-2022-00001",
  "policy_number": "POL-2020-12345678",
  "claim_amount": 1500.00,
  "claim_type": "MED"
}
```

**Response:**
```json
{
  "status": "success",
  "claim_id": "CLM-2022-00001",
  "message": "Claim submitted successfully"
}
```

**TODO:** Add complete API documentation with all endpoints

#### Get Claim Status

```
GET /get_claim_status?claim_id={claim_id}
```

**TODO:** Document this endpoint

#### Health Check

```
GET /health
```

Returns API health status.

**TODO:** What does the response look like?

---

## Database Schema

### Claim Master Table

**Table Name:** `CLAIM_MASTER`

| Column | Type | Description |
|--------|------|-------------|
| CLM_ID | CHAR(12) | Claim ID |
| CLM_NUM | NUMERIC(10) | Claim Number |
| CLM_STS | CHAR(2) | Status Code |
| CLM_AMT | DECIMAL(9,2) | Claim Amount |

**Note:** This table structure is from 2019. Several columns have been added since then but I don't know what they are.

### Policy Master Table

**Table Name:** `POLICY_MASTER`

**TODO:** Document policy table structure

---

## Troubleshooting

### Common Issues

#### Issue: Claim Processing Fails with S0C7

**Cause:** Bad data in numeric field

**Solution:** Check the input data for non-numeric characters

**See Also:** JIRA ticket NS-2891 **← JIRA ticket system changed in 2021**

#### Issue: LEGASYS Connection Timeout

**Cause:** LEGASYS system is slow or unavailable

**Solution:** Retry after 5 minutes or contact LEGASYS support

**UPDATE:** LEGASYS was decommissioned in 2019. If you're seeing this error, something is very wrong.

#### Issue: JCL Job Fails with S878

**Cause:** Out of disk space

**Solution:** Increase SPACE parameter in JCL or clean up old datasets

#### Issue: API Returns 500 Error

**Cause:** Unknown

**Solution:** Check the logs. If that doesn't help, ask Dave.

**UPDATE:** Dave left. Ask Mike or Sarah instead.

### Log Locations

- **Application Logs:** `/var/log/novasure/claims/` **← Is this right?**
- **API Logs:** `/var/log/api/` **← Not sure about this**
- **Batch Job Logs:** Check SDSF on mainframe

---

## Contact Information

### Development Team

- **Dave Mitchell** - Development Lead - dave.mitchell@novasure.com **← LEFT 2023**
- **Mike Johnson** - Senior Developer - mike.johnson@novasure.com ✓
- **Sarah Chen** - Developer - sarah.chen@novasure.com ✓

### Operations Team

- **Operations Desk** - operations@novasure.com
- **After Hours Support** - Call 1-800-NOVASURE **← Is this still the number?**

### Business Contacts

- **Product Owner** - TBD **← This has been TBD since 2021**
- **Business Analyst** - TBD

---

## Additional Resources

### Internal Documentation

- **Confluence Wiki:** https://wiki.novasure.com/claims **← Link broken**
- **SharePoint Site:** https://sharepoint.novasure.com/claims **← Requires VPN**
- **Setup Guide:** Ask Dave **← DAVE IS GONE**

### External Resources

- COBOL Programming Guide
- JCL Reference Manual
- LEGASYS API Documentation **← System decommissioned**

---

## Appendix A: Environment Details

### Development Environment

- **Hostname:** mainframe-dev.novasure.com
- **LPAR:** DEV1
- **Region:** 4M **← Probably too small now**

### SIT Environment

- **Hostname:** mainframe-sit.novasure.com
- **LPAR:** SIT1
- **Region:** 8M

**Note:** SIT environment details might be wrong. The SIT environment was rebuilt in 2020 and nobody updated this document.

### Production Environment

- **Hostname:** mainframe-prod.novasure.com
- **LPAR:** PROD1, PROD2 (load balanced)
- **Region:** 16M

**IMPORTANT:** Never test in production. Seriously. Don't do it.

---

## Appendix B: Acronyms

- **CLM** - Claim
- **POL** - Policy
- **SIT** - System Integration Testing
- **LPAR** - Logical Partition
- **JCL** - Job Control Language
- **LEGASYS** - Legacy System (decommissioned)
- **NPI** - National Provider Identifier
- **ICD** - International Classification of Diseases
- **CPT** - Current Procedural Terminology

---

## Appendix C: Change History

| Date | Author | Changes |
|------|--------|---------|
| 2018-06-15 | Dave | Initial version |
| 2019-03-20 | Dave | Added API documentation |
| 2020-08-10 | Mike | Updated deployment process |
| 2021-11-05 | Sarah | Added troubleshooting section |
| 2022-03-15 | Dave | Minor updates |

**Note:** This document hasn't been updated since March 2022. Many things have changed since then.

---

## Final Notes

If you're reading this as a new developer, I'm sorry. This documentation is terrible and out of date. Here's what you should actually do:

1. Find Mike or Sarah and ask them for help
2. Look at the actual code - it's more accurate than this doc
3. Check the Git commit history for recent changes
4. Don't trust anything that mentions LEGASYS
5. Good luck!

**- Dave (written in 2022, before I left)**

---

**Document Status:** 🔴 SEVERELY OUTDATED  
**Reliability:** ⭐☆☆☆☆ (1/5 stars)  
**Last Verified:** Never  
**Next Update:** TBD (probably never)