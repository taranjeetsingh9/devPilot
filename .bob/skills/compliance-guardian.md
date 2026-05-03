# Compliance Guardian Skill

## Pillar 3: Compliance Guardian - Pre-SIT Promotion Compliance Verification

---

## 🎯 Purpose

When a developer signals completion ("compliance check"), this skill runs a comprehensive compliance scan to ensure all NovaSure requirements are met before SIT promotion. It provides:

- Green/Yellow/Red status for each compliance requirement
- Specific remediation guidance for failed checks
- Pre-SIT promotion checklist
- SNOW change request validation

This prevents SIT gate rejections and ensures enterprise compliance standards are met.

---

## 📋 NovaSure Compliance Checklist

### Category 1: Code Quality ✅

#### CQ-1: Code Follows NovaSure COBOL Standards

**Status:** 🟢 Green | 🟡 Yellow | 🔴 Red

**Check:** Scan for GO TO, ALTER, STOP RUN violations
**Files:** [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl), [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl)
**Criteria:**

- 🟢 No violations
- 🟡 1-3 minor violations
- 🔴 4+ violations or critical issues

#### CQ-2: No Hardcoded Values

**Check:** Search for hardcoded strings/numbers
**Files:** [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java), [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js)
**Criteria:**

- 🟢 All constants in copybooks/config
- 🟡 1-2 hardcoded values
- 🔴 3+ hardcoded values

#### CQ-3: Error Handling Implemented

**Check:** Count try-catch blocks and ON ERROR clauses
**Files:** [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java), [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js)
**Criteria:**

- 🟢 All critical operations protected
- 🟡 1-2 operations missing handlers
- 🔴 3+ operations unprotected

#### CQ-4: Logging Statements Added

**Check:** Count audit log calls
**Files:** [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java), [`AuditService.java`](../../app/claims-service/src/main/java/com/novasure/claims/audit/AuditService.java)
**Criteria:**

- 🟢 All critical operations logged
- 🟡 1-2 operations missing logs
- 🔴 3+ operations missing logs

---

### Category 2: Documentation 📝

#### DOC-1: Technical Documentation Updated

**Check:** Verify docs updated in last 7 days, no TODOs
**Files:** [`docs/README_OLD.md`](../../docs/README_OLD.md), `docs/architecture.md`, `docs/validation-rules.md`
**Criteria:**

- 🟢 All docs current, no TODOs
- 🟡 Docs updated but 1-2 TODOs
- 🔴 Docs outdated or many TODOs

#### DOC-2: API Documentation Current

**Check:** Verify all endpoints and error codes documented
**Files:** `docs/api-documentation.md`
**Criteria:**

- 🟢 All endpoints/errors documented
- 🟡 1-2 items missing
- 🔴 3+ items undocumented

#### DOC-3: Change Log Entry Created

**Check:** Verify CHANGELOG.md has entry with ticket ID
**Files:** `CHANGELOG.md`
**Criteria:**

- 🟢 Entry exists with all details
- 🟡 Entry exists but incomplete
- 🔴 No entry

#### DOC-4: Deployment Guide Updated

**Check:** Verify deployment guide references JCL jobs
**Files:** `docs/deployment-guide.md`
**Criteria:**

- 🟢 Complete guide with rollback
- 🟡 Guide exists but incomplete
- 🔴 No guide or missing critical steps

---

### Category 3: Testing 🧪

#### TEST-1: Unit Tests Written and Passing

**Check:** Run test suites, check coverage
**Files:** [`tests/`](../../tests/) directory
**Criteria:**

- 🟢 All passing, coverage ≥80%
- 🟡 All passing, coverage 60-79%
- 🔴 Tests failing or coverage <60%

#### TEST-2: Integration Tests Executed

**Check:** Run integration test suite
**Criteria:**

- 🟢 All passing, end-to-end tested
- 🟡 All passing but gaps
- 🔴 Tests failing

#### TEST-3: Regression Tests Passed

**Check:** Verify existing tests still pass
**Criteria:**

- 🟢 All existing tests passing
- 🟡 1-2 tests need updating
- 🔴 3+ tests failing

#### TEST-4: Test Evidence Documented

**Check:** Verify test results saved
**Files:** `test-results/` directory
**Criteria:**

- 🟢 All evidence saved and committed
- 🟡 Evidence saved but incomplete
- 🔴 No evidence

---

### Category 4: Change Management 📋

#### CM-1: SNOW Change Request Created

**Check:** Verify CR number in commits
**Criteria:**

- 🟢 CR created, approved, in commits
- 🟡 CR created but not approved
- 🔴 No CR created

**SNOW CR Required When:**

- ✅ API contract changes
- ✅ Database schema changes
- ✅ JCL job changes
- ✅ Configuration changes
- ✅ Security changes
- ❌ Documentation-only changes
- ❌ Test-only changes

#### CM-2: Change Advisory Board Approval

**Check:** Verify CAB approval status
**Criteria:**

- 🟢 CAB approved, window scheduled
- 🟡 CAB review scheduled
- 🔴 No CAB approval

#### CM-3: Rollback Plan Documented

**Check:** Verify rollback plan exists
**Files:** `docs/rollback-plan.md`
**Criteria:**

- 🟢 Detailed plan, tested
- 🟡 Plan exists but not tested
- 🔴 No plan

#### CM-4: Deployment Window Scheduled

**Check:** Verify deployment window in CR
**Criteria:**

- 🟢 Window scheduled, stakeholders notified
- 🟡 Window scheduled but business hours
- 🔴 No window scheduled

---

### Category 5: Security & Compliance 🔒

#### SEC-1: Security Scan Completed

**Check:** Run dependency scans
**Criteria:**

- 🟢 No critical/high vulnerabilities
- 🟡 1-2 medium with mitigation
- 🔴 Critical/high vulnerabilities

#### SEC-2: No Sensitive Data Exposed

**Check:** Search for passwords, SSN, credit cards
**Files:** [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java), [`AuditService.java`](../../app/claims-service/src/main/java/com/novasure/claims/audit/AuditService.java)
**Criteria:**

- 🟢 No sensitive data exposed
- 🟡 Sensitive data masked
- 🔴 Sensitive data in plain text

#### SEC-3: Audit Trail Implemented

**Check:** Verify audit logging
**Files:** [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`AuditService.java`](../../app/claims-service/src/main/java/com/novasure/claims/audit/AuditService.java)
**Criteria:**

- 🟢 All operations logged properly
- 🟡 Most operations logged
- 🔴 No audit logging

#### SEC-4: Compliance Review Passed

**Check:** Verify compliance team approval
**Criteria:**

- 🟢 Reviewed and approved
- 🟡 Review in progress
- 🔴 Not requested or failed

---

### Category 6: Deployment Artifacts 🚀

#### DEP-1: JCL Jobs Updated

**Check:** Verify JCL jobs reference correct libraries
**Files:** [`RUNCLAIM.jcl`](../../app/jcl/RUNCLAIM.jcl), [`CLMBATCH.jcl`](../../app/jcl/CLMBATCH.jcl)
**Criteria:**

- 🟢 Jobs updated and tested
- 🟡 Jobs updated but not tested
- 🔴 Jobs not updated

#### DEP-2: Deployment Scripts Ready

**Check:** Verify deployment scripts exist
**Files:** `scripts/deploy-sit.sh`
**Criteria:**

- 🟢 Scripts exist, tested, documented
- 🟡 Scripts exist but not tested
- 🔴 No scripts

#### DEP-3: Configuration Files Prepared

**Check:** Verify SIT config files
**Files:** [`application.yml`](../../app/claims-service/src/main/resources/application.yml), `application-sit.yml`
**Criteria:**

- 🟢 All configs prepared for SIT
- 🟡 Configs exist but need verification
- 🔴 Configs missing or have DEV values

#### DEP-4: Backup Plan Documented

**Check:** Verify backup plan exists
**Criteria:**

- 🟢 Plan documented and tested
- 🟡 Plan documented but not tested
- 🔴 No backup plan

---

## 📊 Example Compliance Report

```markdown
# Compliance Check Report
**Ticket:** NOVA-1247 - Add validation for claim amount exceeding policy limit
**Date:** 2026-05-03
**Developer:** John Doe
**Reviewer:** Bob (DevPilot)

---

## Overall Status: 🟡 YELLOW - 2 Items Need Attention

**Summary:**
- 🟢 Green: 18 items
- 🟡 Yellow: 2 items
- 🔴 Red: 0 items

**Recommendation:** Address Yellow items before SIT promotion

---

## Detailed Results

### Category 1: Code Quality ✅
- CQ-1: Code Standards: 🟢 **GREEN** - No violations found
- CQ-2: No Hardcoded Values: 🟢 **GREEN** - All constants in copybooks
- CQ-3: Error Handling: 🟢 **GREEN** - All operations protected
- CQ-4: Logging: 🟢 **GREEN** - 12 audit log calls in CLMPRC01.cbl

### Category 2: Documentation 📝
- DOC-1: Technical Docs: 🟡 **YELLOW** - README_OLD.md needs update
  - **Action:** Rename README_OLD.md and update content (30 min)
- DOC-2: API Docs: 🟢 **GREEN** - All endpoints documented
- DOC-3: Change Log: 🟢 **GREEN** - Entry exists with NOVA-1247
- DOC-4: Deployment Guide: 🟢 **GREEN** - Complete with rollback

### Category 3: Testing 🧪
- TEST-1: Unit Tests: 🟢 **GREEN** - 47/47 passing, 85% coverage
- TEST-2: Integration Tests: 🟢 **GREEN** - 15/15 passing
- TEST-3: Regression Tests: 🟢 **GREEN** - 142/142 passing
- TEST-4: Test Evidence: 🟢 **GREEN** - All evidence saved

### Category 4: Change Management 📋
- CM-1: SNOW CR: 🟡 **YELLOW** - CR-12345 created but not approved
  - **Action:** Attend CAB meeting Tuesday 2pm (1 day)
- CM-2: CAB Approval: 🟡 **YELLOW** - Review scheduled for Tuesday
- CM-3: Rollback Plan: 🟢 **GREEN** - Documented and tested
- CM-4: Deployment Window: 🟢 **GREEN** - Saturday 2am-6am scheduled

### Category 5: Security & Compliance 🔒
- SEC-1: Security Scan: 🟢 **GREEN** - No vulnerabilities
- SEC-2: No Sensitive Data: 🟢 **GREEN** - All PII masked
- SEC-3: Audit Trail: 🟢 **GREEN** - AuditService.java integrated
- SEC-4: Compliance Review: 🟢 **GREEN** - Approved by compliance team

### Category 6: Deployment Artifacts 🚀
- DEP-1: JCL Jobs: 🟢 **GREEN** - RUNCLAIM.jcl and CLMBATCH.jcl updated
- DEP-2: Deployment Scripts: 🟢 **GREEN** - deploy-sit.sh tested
- DEP-3: Config Files: 🟢 **GREEN** - application-sit.yml prepared
- DEP-4: Backup Plan: 🟢 **GREEN** - Endevor snapshot created

---

## Action Items

### 🟡 Yellow Items (Must Address)

1. **DOC-1: Update README_OLD.md**
   - File: [`docs/README_OLD.md`](../../docs/README_OLD.md)
   - Action: Rename to README.md and update with current info
   - Estimated Time: 30 minutes
   - Priority: Medium

2. **CM-1: Obtain CAB Approval**
   - CR Number: CR-12345
   - Action: Attend CAB meeting Tuesday 2pm EST
   - Present: Change impact, testing evidence, rollback plan
   - Estimated Time: 1 business day
   - Priority: High (blocks SIT promotion)

---

## Pre-SIT Promotion Checklist

- [x] All code quality checks passed
- [x] Error handling implemented
- [x] Logging statements added
- [ ] Technical documentation updated (README_OLD.md)
- [x] API documentation current
- [x] Change log entry created
- [x] Deployment guide updated
- [x] Unit tests passing (85% coverage)
- [x] Integration tests passing
- [x] Regression tests passing
- [x] Test evidence documented
- [x] SNOW change request created (CR-12345)
- [ ] CAB approval obtained (scheduled Tuesday)
- [x] Rollback plan documented
- [x] Deployment window scheduled (Saturday 2am)
- [x] Security scan completed
- [x] No sensitive data exposed
- [x] Audit trail implemented
- [x] Compliance review passed
- [x] JCL jobs updated
- [x] Deployment scripts ready
- [x] Configuration files prepared
- [x] Backup plan documented

**Status:** 22/24 items complete (92%)

---

## Recommendation

**Can promote to SIT after:** Tuesday CAB approval and README update

**Estimated Time to SIT-Ready:** 1-2 business days

**Risk Level:** 🟡 **LOW-MEDIUM**
- All technical requirements met
- Only administrative items pending
- No code changes required

---

## Files Modified

### COBOL Files
- [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl:156-178) - Added validation call
- [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:89-123) - New validation procedure
- [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl:89) - Error handling updated

### Java Files
- [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java:95) - New error handling
- [`AuditService.java`](../../app/claims-service/src/main/java/com/novasure/claims/audit/AuditService.java) - Audit logging integrated

### Node.js Files
- [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js:78) - Error response mapping

### JCL Files
- [`RUNCLAIM.jcl`](../../app/jcl/RUNCLAIM.jcl) - Dataset names updated for SIT
- [`CLMBATCH.jcl`](../../app/jcl/CLMBATCH.jcl) - Job class updated for SIT

### Documentation
- `CHANGELOG.md` - Entry added for NOVA-1247
- `docs/api-documentation.md` - New error code documented
- `docs/deployment-guide.md` - Deployment steps updated
- `docs/rollback-plan.md` - Rollback procedure documented

---

## Downstream Impact Analysis

**Affected Systems:** 6+ consumer applications
- Billing System - Must handle AMOUNT_EXCEEDS_LIMIT error
- Customer Portal - Must display error message
- Agent Dashboard - Must show rejection reason
- Reporting System - Must track new rejection type
- Fraud Detection System - May use for pattern analysis
- Compliance Monitoring - Must log validation failures

**Notification Status:** ✅ All teams notified via email 2026-05-01

**Backward Compatibility:** ✅ Maintained - New error code only, no breaking changes

---

## Next Steps

1. **Immediate (Today)**
   - Update [`README_OLD.md`](../../docs/README_OLD.md) (30 min)
   - Commit documentation changes

2. **Tuesday 2pm EST**
   - Attend CAB meeting
   - Present change request CR-12345
   - Obtain formal approval

3. **After CAB Approval**
   - Update SNOW CR with approval
   - Schedule final SIT promotion for Saturday 2am
   - Send deployment notification to all teams

4. **Saturday 2am-6am**
   - Execute SIT promotion
   - Run smoke tests
   - Monitor for 24 hours

---

*Compliance check completed by Bob (DevPilot) on 2026-05-03 at 04:00 EST*
```

---

## 🔧 Activation

This skill activates when:

- Developer types "compliance check"
- Developer asks "am I ready for SIT?"
- Developer requests pre-promotion verification
- Task is marked as complete

---

## 📊 Success Metrics

A good Compliance Report should:

- ✅ Check all 24 compliance items
- ✅ Provide clear Green/Yellow/Red status
- ✅ Include specific file references with line numbers
- ✅ Provide actionable remediation steps
- ✅ Estimate time to address issues
- ✅ Assess downstream impact
- ✅ Give clear go/no-go recommendation

---

*This skill prevents SIT gate rejections by catching compliance issues early, saving hours of rework and ensuring enterprise standards are met.*
