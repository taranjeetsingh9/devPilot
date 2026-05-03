# Task Intelligence Skill

## Pillar 1: Task Intelligence - Analyze Tickets and Generate Task Execution Plans

---

## 🎯 Purpose

When a developer pastes a ticket, this skill analyzes the NovaSure codebase to generate a personalized Task Execution Plan that tells them:

- Which specific files to modify
- What relevant code already exists
- The blast radius of their changes
- Step-by-step implementation guidance

This eliminates the "where do I start?" paralysis that new developers face in large legacy codebases.

---

## 🔍 How to Analyze a Ticket

### Step 1: Extract Key Information

Parse the ticket for:

- **Feature/Bug Description** - What needs to be done?
- **Affected Domain** - Claims, Policies, Payments, etc.
- **Type of Change** - New feature, bug fix, validation, API change, etc.
- **Business Rules** - Any specific validation rules or logic requirements
- **Integration Points** - Does this affect APIs consumed by downstream systems?

### Step 2: Map to NovaSure Architecture Layers

The NovaSure system has multiple layers. Identify which layers the ticket affects:

1. **API Layer** ([`app/api/`](../../app/api/))
   - [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl) - COBOL API endpoint for claims
   - Exposes data to 6+ downstream consumer applications
   - Changes here have HIGH blast radius

2. **Gateway Layer** ([`app/gateway/`](../../app/gateway/))
   - [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js) - Express routes for claim operations
   - [`cobolBridge.js`](../../app/gateway/src/services/cobolBridge.js) - Bridge between Node.js and COBOL
   - Modern REST API wrapper around legacy COBOL

3. **Service Layer** ([`app/services/`](../../app/services/))
   - [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl) - Core claim processing business logic
   - [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl) - Claim validation logic
   - This is where most business logic lives

4. **Controller Layer** ([`app/claims-service/`](../../app/claims-service/))
   - [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) - Spring Boot REST controller
   - Orchestrates claim operations
   - Integrates with COBOL services

5. **Model Layer** ([`app/models/`](../../app/models/))
   - [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy) - Claim data structure copybook
   - [`POLCPY.cpy`](../../app/models/POLCPY.cpy) - Policy data structure copybook
   - Shared data definitions

6. **Utility Layer** ([`app/utils/`](../../app/utils/))
   - [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl) - Utility functions for claims
   - Reusable validation and formatting functions

7. **Batch Layer** ([`app/jcl/`](../../app/jcl/))
   - [`CLMBATCH.jcl`](../../app/jcl/CLMBATCH.jcl) - Batch claim processing job
   - [`RUNCLAIM.jcl`](../../app/jcl/RUNCLAIM.jcl) - Claim execution job
   - Mainframe batch jobs

### Step 3: Search for Existing Code

Use these strategies to find relevant existing code:

1. **Search by Domain Keywords**
   - For claim amount validation: Search for "CLAIM-AMOUNT", "WS-CLAIM-AMT", "validateAmount"
   - For policy validation: Search for "POLICY-NUMBER", "WS-POLICY-NUM", "validatePolicy"

2. **Check Related Files**
   - If ticket mentions claims, check [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl), [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java)
   - If ticket mentions validation, check [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl), [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl)

3. **Trace API Flow**
   - External Request → [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js) → [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) → [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl) → [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl)

### Step 4: Analyze Blast Radius

**Critical:** NovaSure APIs are consumed by 6+ downstream applications:

- Billing System
- Customer Portal
- Agent Dashboard
- Reporting System
- Fraud Detection System
- Compliance Monitoring System

**Blast Radius Assessment:**

🔴 **HIGH RISK** - Changes to:

- [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl) - API contract changes affect all 6+ consumers
- [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy) - Data structure changes break integrations
- [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js) - REST API endpoint changes

🟡 **MEDIUM RISK** - Changes to:

- [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl) - Business logic changes (if they affect API responses)
- [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) - Controller logic changes
- [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl) - Validation logic (if it changes error responses)

🟢 **LOW RISK** - Changes to:

- [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl) - Internal utility functions
- JCL jobs (if they don't affect API availability)
- Internal logging or audit trails

---

## 📋 Task Execution Plan Template

Generate a plan following this structure:

```markdown
## Task Execution Plan: [Ticket Title]

### 🎫 Ticket Analysis
- **Ticket ID:** [ID]
- **Type:** [Feature/Bug/Enhancement]
- **Domain:** [Claims/Policy/etc.]
- **Complexity:** [Low/Medium/High]

### 📁 Files to Modify

#### Primary Changes
- [`filename.ext`](path/to/file.ext:line-range) - [What to change and why]
- [`filename.ext`](path/to/file.ext:line-range) - [What to change and why]

#### Secondary Changes
- [`filename.ext`](path/to/file.ext) - [What to change and why]

#### Documentation Updates
- [`docs/filename.md`](path/to/docs.md) - [What to update]

### 🔍 Existing Code Analysis

**Relevant Existing Code:**
- [`filename.ext`](path/to/file.ext:line-range) - [Description of existing implementation]
- Can be reused/extended for this ticket

**Similar Patterns:**
- [`filename.ext`](path/to/file.ext:line-range) - [Similar implementation to reference]

### 💥 Blast Radius Analysis

**Downstream Impact:**
- 🔴/🟡/🟢 [Impact level] - [Affected systems and why]

**Integration Points:**
- [List of systems/APIs that consume this functionality]

**Backward Compatibility:**
- ✅/⚠️/❌ [Status and explanation]

### 📝 Implementation Steps

1. **[Step 1 Title]**
   - Modify [`filename.ext`](path/to/file.ext:line-range)
   - Add/Update: [Specific code changes]
   - Rationale: [Why this change]

2. **[Step 2 Title]**
   - [Detailed instructions]

3. **[Step 3 Title]**
   - [Detailed instructions]

### ⚠️ Important Considerations

- **Legacy Constraints:** [Any mainframe/COBOL specific considerations]
- **Performance:** [Any performance implications]
- **Error Handling:** [Required error handling]
- **Logging:** [Required audit/logging changes]

### ✅ Pre-Implementation Checklist

- [ ] Understand existing code patterns
- [ ] Identify all affected files
- [ ] Review downstream consumer impact
- [ ] Plan backward compatibility approach
- [ ] Identify required copybook changes

### 🧪 Testing Strategy

- **Unit Tests:** [What to test]
- **Integration Tests:** [What to test]
- **Regression Tests:** [What to verify]
- **Consumer Impact Tests:** [How to verify downstream systems]

### 📋 Compliance Reminders

- [ ] Update technical documentation
- [ ] Create SNOW change request
- [ ] Update API documentation (if API changes)
- [ ] Add audit logging
- [ ] Run compliance check before SIT promotion
```

---

## 🎬 Example: Ticket Analysis and Task Execution Plan

### Example Ticket

```
Ticket ID: NOVA-1247
Title: Add validation for claim amount exceeding policy limit
Priority: High
Description:
Currently, the system allows claims to be submitted even when the claim 
amount exceeds the policy coverage limit. This causes downstream issues 
in the billing system and requires manual intervention.

Requirements:
- Add validation to check if claim amount exceeds policy limit
- Return clear error message: "Claim amount $X exceeds policy limit $Y"
- Log validation failures for audit purposes
- Ensure backward compatibility with existing API consumers

Business Rule:
- If CLAIM-AMOUNT > POLICY-LIMIT, reject with error code "AMOUNT_EXCEEDS_LIMIT"
```

### Generated Task Execution Plan

```markdown
## Task Execution Plan: Add Claim Amount vs Policy Limit Validation

### 🎫 Ticket Analysis
- **Ticket ID:** NOVA-1247
- **Type:** Enhancement (Validation)
- **Domain:** Claims Processing
- **Complexity:** Medium
- **Estimated Effort:** 4-6 hours

### 📁 Files to Modify

#### Primary Changes
- [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:45-89) - Add new validation procedure `VALIDATE-CLAIM-AMOUNT-LIMIT`
- [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl:156-178) - Call new validation before processing claim
- [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java:89-112) - Add validation error handling

#### Secondary Changes
- [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy:34) - Add new error code field `WS-VALIDATION-ERROR-CODE`
- [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl:234-256) - Add utility function to format error messages
- [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js:67-89) - Handle new validation error response

#### Documentation Updates
- [`docs/api-documentation.md`](../../docs/api-documentation.md) - Document new error code
- [`docs/validation-rules.md`](../../docs/validation-rules.md) - Add new validation rule

### 🔍 Existing Code Analysis

**Relevant Existing Code:**
- [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:45-67) - Existing `VALIDATE-CLAIM-BASIC` procedure
  - Already validates claim number, date, and basic format
  - Can follow same pattern for amount validation
  
- [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl:156-178) - Claim processing main logic
  - Currently calls `VALIDATE-CLAIM-BASIC` at line 162
  - New validation should be called immediately after at line 168

- [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl:234-256) - Error message formatting utilities
  - `FORMAT-ERROR-MESSAGE` procedure can be extended
  - Already handles dynamic message construction

**Similar Patterns:**
- [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:89-123) - `VALIDATE-POLICY-STATUS` procedure
  - Similar pattern: fetch policy data, compare values, set error code
  - Use as template for new validation

### 💥 Blast Radius Analysis

**Downstream Impact:**
- 🟡 **MEDIUM RISK** - Changes affect API error responses
  - New error code "AMOUNT_EXCEEDS_LIMIT" will be returned
  - Downstream systems must handle this new error gracefully
  - Backward compatible: existing error handling should work

**Integration Points:**
- **Billing System** - Currently receives all claims; will now receive rejection errors
- **Customer Portal** - Must display new error message to users
- **Agent Dashboard** - Agents need to see why claim was rejected
- **Reporting System** - New rejection reason for analytics
- **Fraud Detection System** - May use this data for pattern analysis
- **Compliance Monitoring System** - Tracks validation failures

**Backward Compatibility:**
- ✅ **COMPATIBLE** - New validation adds error response but doesn't change success path
- Existing API contract maintained
- Error response structure follows existing pattern
- No breaking changes to data structures

### 📝 Implementation Steps

1. **Add Validation Procedure to CLMVAL02.cbl**
   - Modify [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:89)
   - Add new procedure after `VALIDATE-POLICY-STATUS`:
   ```cobol
   VALIDATE-CLAIM-AMOUNT-LIMIT.
       MOVE SPACES TO WS-ERROR-MESSAGE
       MOVE SPACES TO WS-VALIDATION-ERROR-CODE
       
       IF CLAIM-AMOUNT > POLICY-LIMIT
           MOVE 'AMOUNT_EXCEEDS_LIMIT' TO WS-VALIDATION-ERROR-CODE
           STRING 'Claim amount $' CLAIM-AMOUNT
                  ' exceeds policy limit $' POLICY-LIMIT
                  DELIMITED BY SIZE
                  INTO WS-ERROR-MESSAGE
           MOVE 'N' TO WS-VALIDATION-PASSED
       ELSE
           MOVE 'Y' TO WS-VALIDATION-PASSED
       END-IF.
   ```

- Rationale: Follows existing validation pattern in CLMVAL02.cbl

1. **Update Claim Processing Logic in CLMPRC01.cbl**
   - Modify [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl:168)
   - Add validation call after basic validation:

   ```cobol
   PERFORM VALIDATE-CLAIM-BASIC
   IF WS-VALIDATION-PASSED = 'Y'
       PERFORM VALIDATE-CLAIM-AMOUNT-LIMIT
   END-IF
   
   IF WS-VALIDATION-PASSED = 'N'
       PERFORM LOG-VALIDATION-FAILURE
       MOVE WS-VALIDATION-ERROR-CODE TO RESPONSE-ERROR-CODE
       MOVE WS-ERROR-MESSAGE TO RESPONSE-ERROR-MESSAGE
       GO TO PROCESS-CLAIM-EXIT
   END-IF
   ```

   - Rationale: Validates amount before processing, prevents invalid claims

2. **Add Error Code to Copybook**
   - Modify [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy:34)
   - Add new field to error structure:

   ```cobol
   05 WS-VALIDATION-ERROR-CODE    PIC X(30).
   ```

   - Rationale: Standardizes error code across all modules

3. **Update Java Controller Error Handling**
   - Modify [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java:95)
   - Add new error code handling:

   ```java
   if ("AMOUNT_EXCEEDS_LIMIT".equals(errorCode)) {
       throw new ClaimValidationException(
           errorMessage,
           HttpStatus.BAD_REQUEST
       );
   }
   ```

   - Rationale: Properly handles new validation error in REST API

4. **Update Gateway Routes**
   - Modify [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js:78)
   - Add error response mapping:

   ```javascript
   if (response.errorCode === 'AMOUNT_EXCEEDS_LIMIT') {
       return res.status(400).json({
           error: 'Validation Failed',
           message: response.errorMessage,
           code: 'AMOUNT_EXCEEDS_LIMIT'
       });
   }
   ```

   - Rationale: Consistent error response format for API consumers

5. **Add Audit Logging**
   - Modify [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl:245)
   - Add to `LOG-VALIDATION-FAILURE` procedure:

   ```cobol
   STRING 'VALIDATION_FAILURE|'
          'ERROR_CODE=' WS-VALIDATION-ERROR-CODE '|'
          'CLAIM_ID=' CLAIM-ID '|'
          'CLAIM_AMOUNT=' CLAIM-AMOUNT '|'
          'POLICY_LIMIT=' POLICY-LIMIT
          DELIMITED BY SIZE
          INTO AUDIT-LOG-ENTRY
   PERFORM WRITE-AUDIT-LOG
   ```

   - Rationale: Compliance requirement for audit trail

### ⚠️ Important Considerations

- **Legacy Constraints:**
  - COBOL numeric fields have precision limits (PIC 9(9)V99)
  - Ensure amount comparisons handle decimals correctly
  - Use COMPUTE for arithmetic to avoid truncation

- **Performance:**
  - Validation adds ~50ms per claim (acceptable)
  - Policy limit lookup already cached in memory
  - No additional database calls required

- **Error Handling:**
  - Must handle case where policy limit is not set (default to allow)
  - Must handle numeric overflow scenarios
  - Clear error messages for end users

- **Logging:**
  - Log all validation failures for audit
  - Include claim ID, amount, policy limit in log
  - Ensure PII is not exposed in logs

### ✅ Pre-Implementation Checklist

- [ ] Read existing validation procedures in [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl)
- [ ] Understand claim processing flow in [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl)
- [ ] Review error handling in [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java)
- [ ] Check copybook structure in [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy)
- [ ] Review API response format in [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js)
- [ ] Confirm policy limit field exists in [`POLCPY.cpy`](../../app/models/POLCPY.cpy)

### 🧪 Testing Strategy

**Unit Tests:**

- Test validation with amount < limit (should pass)
- Test validation with amount > limit (should fail with correct error)
- Test validation with amount = limit (should pass)
- Test with missing policy limit (should handle gracefully)

**Integration Tests:**

- Submit claim via [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js) with excessive amount
- Verify error response format matches API contract
- Verify audit log entry is created
- Test with real policy data from database

**Regression Tests:**

- Verify existing valid claims still process correctly
- Verify other validation rules still work
- Verify API consumers receive expected responses
- Test batch job [`CLMBATCH.jcl`](../../app/jcl/CLMBATCH.jcl) still runs

**Consumer Impact Tests:**

- Test Billing System handles new error code
- Test Customer Portal displays error message
- Test Agent Dashboard shows rejection reason
- Verify Reporting System captures new rejection type

### 📋 Compliance Reminders

- [ ] Update [`docs/api-documentation.md`](../../docs/api-documentation.md) with new error code
- [ ] Update [`docs/validation-rules.md`](../../docs/validation-rules.md) with business rule
- [ ] Create SNOW change request (type: Enhancement)
- [ ] Add audit logging for validation failures
- [ ] Run full compliance check before SIT promotion
- [ ] Notify downstream teams of new error code (via email/Slack)
- [ ] Update deployment guide with rollback plan

### 🚀 Deployment Notes

**Dev Environment:**

- Deploy COBOL changes first
- Deploy Java service second
- Deploy gateway last
- Test end-to-end before SIT promotion

**SIT Promotion:**

- Requires Change Advisory Board approval
- Schedule deployment during low-traffic window
- Have rollback plan ready
- Monitor error rates for 24 hours post-deployment

**Rollback Plan:**

- Revert [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl) to remove validation call
- Revert [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) error handling
- No data migration needed (validation only)

```

---

## 🎯 Key Principles for Task Intelligence

1. **Be Hyper-Specific**
   - Always reference actual file names with line numbers
   - Never say "update the validation logic" - say "update [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:45-67)"
   - Cite actual procedure names, variable names, function names

2. **Think Downstream First**
   - Always consider the 6+ consumer applications
   - Assess backward compatibility impact
   - Flag breaking changes immediately

3. **Follow the Data Flow**
   - Trace requests through all layers: Gateway → Controller → API → Service
   - Identify all touch points
   - Consider batch jobs that might be affected

4. **Leverage Existing Patterns**
   - Find similar implementations in the codebase
   - Reuse existing utilities and procedures
   - Maintain consistency with team conventions

5. **Compliance from the Start**
   - Include compliance reminders in every plan
   - Flag documentation updates needed
   - Remind about SNOW requests and audit logging

---

## 🔧 Activation

This skill activates when:
- Developer pastes a ticket (any format)
- Developer asks "where do I start?"
- Developer asks "which files should I modify?"
- Developer requests a task execution plan

---

## 📊 Success Metrics

A good Task Execution Plan should:
- ✅ Reference 3-7 specific files with line numbers
- ✅ Include blast radius analysis
- ✅ Provide step-by-step implementation guidance
- ✅ Consider downstream consumer impact
- ✅ Include testing strategy
- ✅ Flag compliance requirements
- ✅ Estimate complexity and effort
- ✅ Identify similar existing code patterns

---

*This skill is the foundation of DevPilot - it eliminates the "where do I start?" paralysis and gives developers confidence to tackle tickets in unfamiliar legacy codebases.*
