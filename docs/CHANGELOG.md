# Changelog

All notable changes to the NovaSure Claims Processing System.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

---

## [3.2.1] - 2026-05-03

### Added - NS-4521: AUTO Claim Policy Limit Validation

- **Claim amount validation against policy coverage limits**
  - Implemented across all three layers (COBOL, Java, Node.js)
  - New error code `AMOUNT_EXCEEDS_LIMIT` returned when claim exceeds policy limit
  - Enhanced error messages include both claim amount and policy limit
  - Defense-in-depth validation strategy at gateway, service, and mainframe layers

### Changed

- `CLMVAL02.cbl` - Added policy limit validation logic
- `ClaimOrchestrationService.java` - Added business rule validation
- `claimTransformer.js` - Added pre-validation logic

### Impact

- **Downstream Systems:** All 6+ consumer applications must handle new `AMOUNT_EXCEEDS_LIMIT` error code
- **Backward Compatible:** Yes - only adds new error response, doesn't change success path
- **Configuration:** No configuration changes required
- **Database:** No schema changes required

### Files Modified

- `app/services/CLMVAL02.cbl` - COBOL validation logic
- `app/services/CLMPRC01.cbl` - Calls new validation
- `app/claims-service/src/main/java/com/novasure/claims/service/ClaimOrchestrationService.java` - Java validation
- `app/gateway/src/services/claimTransformer.js` - Node.js validation

---

## [3.2.0] - 2023-06-20

### Added - NS-4521: Manual Review Threshold

- Claims > $50,000 require senior adjuster approval
- SLA tracking for standard (5 days) and urgent (24 hours) claims
- Auto-escalation for SLA breaches

---

## [3.1.0] - 2021-03-15

### Added - NS-2891: Auto-Approval

- Claims ≤ $500 automatically approved
- Reduces adjuster workload for simple claims

---

## [3.0.0] - 2020-08-10

### Changed

- Migrated from SVN to Git
- Decommissioned LEGASYS system integration

---

## [2.5.0] - 2018-04-12

### Added - NS-3456: Fraud Detection

- Claims > $10,000 sent to fraud detection system
- Real-time fraud scoring