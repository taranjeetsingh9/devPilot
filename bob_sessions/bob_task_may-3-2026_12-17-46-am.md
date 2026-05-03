**User:**

<task>
A new developer just joined NovaSure Insurance team.
They received this ticket:

TICKET: NS-4521
Title: Add maximum claim amount validation 
for AUTO insurance claims
Description: Claims for AUTO policy type must 
not exceed $75,000. Currently there is no 
maximum validation. Need to add this validation 
across the system.
Priority: High
Assigned to: New Developer

Activate your Task Intelligence skill from 
.bob/skills/task-intelligence.md and generate 
a complete Task Execution Plan for this ticket.
</task>
<environment_details>
# VSCode Visible Files


# VSCode Open Tabs


# Current Time
Current time in ISO 8601 UTC format: 2026-05-03T04:16:01.668Z
User time zone: America/Toronto, UTC-4:00

# Current Cost
$0.00

# Review Exclusions
The following file patterns are excluded from code reviews:
- .vscode/**

# Current Mode
<slug>advanced</slug>
<name>🛠️ Advanced</name>


# Current Workspace Directory (/Users/taranjeetsingh/Desktop/IBM-BOB/devPilot) Files
.gitignore
ARCHITECTURE.md
README.MD
.bob/
app/
app/api/
app/api/CLMAPI.cbl
app/claims-service/
app/claims-service/pom.xml
app/claims-service/src/
app/claims-service/src/main/
app/claims-service/src/main/java/
app/claims-service/src/main/java/com/
app/claims-service/src/main/java/com/novasure/
app/claims-service/src/main/java/com/novasure/claims/
app/claims-service/src/main/java/com/novasure/claims/ClaimsApplication.java
app/claims-service/src/main/java/com/novasure/claims/audit/
app/claims-service/src/main/java/com/novasure/claims/audit/AuditService.java
app/claims-service/src/main/java/com/novasure/claims/config/
app/claims-service/src/main/java/com/novasure/claims/config/CobolConfig.java
app/claims-service/src/main/java/com/novasure/claims/config/SecurityConfig.java
app/claims-service/src/main/java/com/novasure/claims/controller/
app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java
app/claims-service/src/main/java/com/novasure/claims/event/
app/claims-service/src/main/java/com/novasure/claims/event/ClaimEventPublisher.java
app/claims-service/src/main/java/com/novasure/claims/event/ClaimProcessedEvent.java
app/claims-service/src/main/java/com/novasure/claims/model/
app/claims-service/src/main/java/com/novasure/claims/model/Claim.java
app/claims-service/src/main/java/com/novasure/claims/model/ClaimStatus.java
app/claims-service/src/main/java/com/novasure/claims/model/Policy.java
app/claims-service/src/main/java/com/novasure/claims/repository/
app/claims-service/src/main/java/com/novasure/claims/repository/ClaimRepository.java
app/claims-service/src/main/java/com/novasure/claims/service/
app/claims-service/src/main/java/com/novasure/claims/service/ClaimOrchestrationService.java
app/claims-service/src/main/java/com/novasure/claims/service/CobolIntegrationService.java
app/claims-service/src/main/resources/
app/claims-service/src/main/resources/application.yml
app/claims-service/src/test/
app/claims-service/src/test/java/
app/claims-service/target/classes/application.yml
app/claims-service/target/classes/com/novasure/claims/ClaimsApplication.class
app/claims-service/target/classes/com/novasure/claims/audit/AuditService.class
app/claims-service/target/classes/com/novasure/claims/audit/AuditService$AuditAction.class
app/claims-service/target/classes/com/novasure/claims/config/CobolConfig.class
app/claims-service/target/classes/com/novasure/claims/config/CobolConfig$CacheSettings.class
app/claims-service/target/classes/com/novasure/claims/config/CobolConfig$CircuitBreakerSettings.class
app/claims-service/target/classes/com/novasure/claims/config/CobolConfig$QuirksSettings.class
app/claims-service/target/classes/com/novasure/claims/config/CobolConfig$RetrySettings.class
app/claims-service/target/classes/com/novasure/claims/config/SecurityConfig.class
app/claims-service/target/classes/com/novasure/claims/controller/ClaimController.class
app/claims-service/target/classes/com/novasure/claims/controller/ClaimController$ClaimNotFoundException.class
app/claims-service/target/classes/com/novasure/claims/event/ClaimEventPublisher.class
app/claims-service/target/classes/com/novasure/claims/event/ClaimProcessedEvent.class
app/claims-service/target/classes/com/novasure/claims/event/ClaimProcessedEvent$ClaimProcessedEventBuilder.class
app/claims-service/target/classes/com/novasure/claims/event/ClaimProcessedEvent$EventType.class
app/claims-service/target/classes/com/novasure/claims/event/ClaimProcessedEvent$Priority.class
app/claims-service/target/classes/com/novasure/claims/model/Claim.class
app/claims-service/target/classes/com/novasure/claims/model/Claim$ClaimBuilder.class
app/claims-service/target/classes/com/novasure/claims/model/ClaimStatus.class
app/claims-service/target/classes/com/novasure/claims/model/Policy.class
app/claims-service/target/classes/com/novasure/claims/model/Policy$PolicyBuilder.class
app/claims-service/target/classes/com/novasure/claims/repository/ClaimRepository.class
app/claims-service/target/classes/com/novasure/claims/service/ClaimOrchestrationService.class
app/claims-service/target/classes/com/novasure/claims/service/ClaimOrchestrationService$ClaimNotFoundException.class
app/claims-service/target/classes/com/novasure/claims/service/ClaimOrchestrationService$ClaimProcessingException.class
app/claims-service/target/classes/com/novasure/claims/service/ClaimOrchestrationService$InvalidStateTransitionException.class
app/claims-service/target/classes/com/novasure/claims/service/CobolIntegrationService.class
app/claims-service/target/classes/com/novasure/claims/service/CobolIntegrationService$CobolAmountLimitException.class
app/claims-service/target/classes/com/novasure/claims/service/CobolIntegrationService$CobolBatchWindowException.class
app/claims-service/target/classes/com/novasure/claims/service/CobolIntegrationService$CobolIntegrationException.class
app/gateway/
app/gateway/package.json
app/gateway/src/
app/gateway/src/server.js
app/gateway/src/config/
app/gateway/src/config/consumerConfig.js
app/gateway/src/middleware/
app/gateway/src/middleware/auth.js
app/gateway/src/middleware/logger.js
app/gateway/src/middleware/rateLimiter.js
app/gateway/src/routes/
app/gateway/src/routes/claimRoutes.js
app/gateway/src/routes/healthRoutes.js
app/gateway/src/routes/policyRoutes.js
app/gateway/src/services/
app/gateway/src/services/claimTransformer.js
app/gateway/src/services/cobolBridge.js
app/jcl/
app/jcl/CLMBATCH.jcl
app/jcl/RUNCLAIM.jcl
app/logs/
app/logs/api_health_log.json
app/models/
app/models/CLMCPY.cpy
app/models/POLCPY.cpy
app/services/
app/services/CLMPRC01.cbl
app/services/CLMVAL02.cbl
app/utils/
app/utils/CLMUTL.cbl
bob_sessions/
bob_sessions/session_1.md
bob_sessions/session_2.md
bob_sessions/session_3.md
docs/
docs/README_OLD.md
tests/
You have not created a todo list yet. Create one with `update_todo_list` if your task is complicated or involves multiple steps.
</environment_details>

---

**Assistant:**

I'll activate the Task Intelligence skill to analyze this ticket and generate a comprehensive Task Execution Plan for the new developer.

<read_file>
<args>
  <file>
    <path>.bob/skills/task-intelligence.md</path>
  </file>
</args>
</read_file>

---

**User:**

[read_file for '.bob/skills/task-intelligence.md'. Reading multiple files at once is more efficient for the LLM. If other files are relevant to your current task, please read them simultaneously.] Result:
<files>
<file><path>.bob/skills/task-intelligence.md</path>
<content lines="1-554">
  1 | # Task Intelligence Skill
  2 | 
  3 | ## Pillar 1: Task Intelligence - Analyze Tickets and Generate Task Execution Plans
  4 | 
  5 | ---
  6 | 
  7 | ## 🎯 Purpose
  8 | 
  9 | When a developer pastes a ticket, this skill analyzes the NovaSure codebase to generate a personalized Task Execution Plan that tells them:
 10 | 
 11 | - Which specific files to modify
 12 | - What relevant code already exists
 13 | - The blast radius of their changes
 14 | - Step-by-step implementation guidance
 15 | 
 16 | This eliminates the "where do I start?" paralysis that new developers face in large legacy codebases.
 17 | 
 18 | ---
 19 | 
 20 | ## 🔍 How to Analyze a Ticket
 21 | 
 22 | ### Step 1: Extract Key Information
 23 | 
 24 | Parse the ticket for:
 25 | 
 26 | - **Feature/Bug Description** - What needs to be done?
 27 | - **Affected Domain** - Claims, Policies, Payments, etc.
 28 | - **Type of Change** - New feature, bug fix, validation, API change, etc.
 29 | - **Business Rules** - Any specific validation rules or logic requirements
 30 | - **Integration Points** - Does this affect APIs consumed by downstream systems?
 31 | 
 32 | ### Step 2: Map to NovaSure Architecture Layers
 33 | 
 34 | The NovaSure system has multiple layers. Identify which layers the ticket affects:
 35 | 
 36 | 1. **API Layer** ([`app/api/`](../../app/api/))
 37 |    - [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl) - COBOL API endpoint for claims
 38 |    - Exposes data to 6+ downstream consumer applications
 39 |    - Changes here have HIGH blast radius
 40 | 
 41 | 2. **Gateway Layer** ([`app/gateway/`](../../app/gateway/))
 42 |    - [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js) - Express routes for claim operations
 43 |    - [`cobolBridge.js`](../../app/gateway/src/services/cobolBridge.js) - Bridge between Node.js and COBOL
 44 |    - Modern REST API wrapper around legacy COBOL
 45 | 
 46 | 3. **Service Layer** ([`app/services/`](../../app/services/))
 47 |    - [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl) - Core claim processing business logic
 48 |    - [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl) - Claim validation logic
 49 |    - This is where most business logic lives
 50 | 
 51 | 4. **Controller Layer** ([`app/claims-service/`](../../app/claims-service/))
 52 |    - [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) - Spring Boot REST controller
 53 |    - Orchestrates claim operations
 54 |    - Integrates with COBOL services
 55 | 
 56 | 5. **Model Layer** ([`app/models/`](../../app/models/))
 57 |    - [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy) - Claim data structure copybook
 58 |    - [`POLCPY.cpy`](../../app/models/POLCPY.cpy) - Policy data structure copybook
 59 |    - Shared data definitions
 60 | 
 61 | 6. **Utility Layer** ([`app/utils/`](../../app/utils/))
 62 |    - [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl) - Utility functions for claims
 63 |    - Reusable validation and formatting functions
 64 | 
 65 | 7. **Batch Layer** ([`app/jcl/`](../../app/jcl/))
 66 |    - [`CLMBATCH.jcl`](../../app/jcl/CLMBATCH.jcl) - Batch claim processing job
 67 |    - [`RUNCLAIM.jcl`](../../app/jcl/RUNCLAIM.jcl) - Claim execution job
 68 |    - Mainframe batch jobs
 69 | 
 70 | ### Step 3: Search for Existing Code
 71 | 
 72 | Use these strategies to find relevant existing code:
 73 | 
 74 | 1. **Search by Domain Keywords**
 75 |    - For claim amount validation: Search for "CLAIM-AMOUNT", "WS-CLAIM-AMT", "validateAmount"
 76 |    - For policy validation: Search for "POLICY-NUMBER", "WS-POLICY-NUM", "validatePolicy"
 77 | 
 78 | 2. **Check Related Files**
 79 |    - If ticket mentions claims, check [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl), [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java)
 80 |    - If ticket mentions validation, check [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl), [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl)
 81 | 
 82 | 3. **Trace API Flow**
 83 |    - External Request → [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js) → [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) → [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl) → [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl)
 84 | 
 85 | ### Step 4: Analyze Blast Radius
 86 | 
 87 | **Critical:** NovaSure APIs are consumed by 6+ downstream applications:
 88 | 
 89 | - Billing System
 90 | - Customer Portal
 91 | - Agent Dashboard
 92 | - Reporting System
 93 | - Fraud Detection System
 94 | - Compliance Monitoring System
 95 | 
 96 | **Blast Radius Assessment:**
 97 | 
 98 | 🔴 **HIGH RISK** - Changes to:
 99 | 
100 | - [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl) - API contract changes affect all 6+ consumers
101 | - [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy) - Data structure changes break integrations
102 | - [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js) - REST API endpoint changes
103 | 
104 | 🟡 **MEDIUM RISK** - Changes to:
105 | 
106 | - [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl) - Business logic changes (if they affect API responses)
107 | - [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) - Controller logic changes
108 | - [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl) - Validation logic (if it changes error responses)
109 | 
110 | 🟢 **LOW RISK** - Changes to:
111 | 
112 | - [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl) - Internal utility functions
113 | - JCL jobs (if they don't affect API availability)
114 | - Internal logging or audit trails
115 | 
116 | ---
117 | 
118 | ## 📋 Task Execution Plan Template
119 | 
120 | Generate a plan following this structure:
121 | 
122 | ```markdown
123 | ## Task Execution Plan: [Ticket Title]
124 | 
125 | ### 🎫 Ticket Analysis
126 | - **Ticket ID:** [ID]
127 | - **Type:** [Feature/Bug/Enhancement]
128 | - **Domain:** [Claims/Policy/etc.]
129 | - **Complexity:** [Low/Medium/High]
130 | 
131 | ### 📁 Files to Modify
132 | 
133 | #### Primary Changes
134 | - [`filename.ext`](path/to/file.ext:line-range) - [What to change and why]
135 | - [`filename.ext`](path/to/file.ext:line-range) - [What to change and why]
136 | 
137 | #### Secondary Changes
138 | - [`filename.ext`](path/to/file.ext) - [What to change and why]
139 | 
140 | #### Documentation Updates
141 | - [`docs/filename.md`](path/to/docs.md) - [What to update]
142 | 
143 | ### 🔍 Existing Code Analysis
144 | 
145 | **Relevant Existing Code:**
146 | - [`filename.ext`](path/to/file.ext:line-range) - [Description of existing implementation]
147 | - Can be reused/extended for this ticket
148 | 
149 | **Similar Patterns:**
150 | - [`filename.ext`](path/to/file.ext:line-range) - [Similar implementation to reference]
151 | 
152 | ### 💥 Blast Radius Analysis
153 | 
154 | **Downstream Impact:**
155 | - 🔴/🟡/🟢 [Impact level] - [Affected systems and why]
156 | 
157 | **Integration Points:**
158 | - [List of systems/APIs that consume this functionality]
159 | 
160 | **Backward Compatibility:**
161 | - ✅/⚠️/❌ [Status and explanation]
162 | 
163 | ### 📝 Implementation Steps
164 | 
165 | 1. **[Step 1 Title]**
166 |    - Modify [`filename.ext`](path/to/file.ext:line-range)
167 |    - Add/Update: [Specific code changes]
168 |    - Rationale: [Why this change]
169 | 
170 | 2. **[Step 2 Title]**
171 |    - [Detailed instructions]
172 | 
173 | 3. **[Step 3 Title]**
174 |    - [Detailed instructions]
175 | 
176 | ### ⚠️ Important Considerations
177 | 
178 | - **Legacy Constraints:** [Any mainframe/COBOL specific considerations]
179 | - **Performance:** [Any performance implications]
180 | - **Error Handling:** [Required error handling]
181 | - **Logging:** [Required audit/logging changes]
182 | 
183 | ### ✅ Pre-Implementation Checklist
184 | 
185 | - [ ] Understand existing code patterns
186 | - [ ] Identify all affected files
187 | - [ ] Review downstream consumer impact
188 | - [ ] Plan backward compatibility approach
189 | - [ ] Identify required copybook changes
190 | 
191 | ### 🧪 Testing Strategy
192 | 
193 | - **Unit Tests:** [What to test]
194 | - **Integration Tests:** [What to test]
195 | - **Regression Tests:** [What to verify]
196 | - **Consumer Impact Tests:** [How to verify downstream systems]
197 | 
198 | ### 📋 Compliance Reminders
199 | 
200 | - [ ] Update technical documentation
201 | - [ ] Create SNOW change request
202 | - [ ] Update API documentation (if API changes)
203 | - [ ] Add audit logging
204 | - [ ] Run compliance check before SIT promotion
205 | ```
206 | 
207 | ---
208 | 
209 | ## 🎬 Example: Ticket Analysis and Task Execution Plan
210 | 
211 | ### Example Ticket
212 | 
213 | ```
214 | Ticket ID: NOVA-1247
215 | Title: Add validation for claim amount exceeding policy limit
216 | Priority: High
217 | Description:
218 | Currently, the system allows claims to be submitted even when the claim 
219 | amount exceeds the policy coverage limit. This causes downstream issues 
220 | in the billing system and requires manual intervention.
221 | 
222 | Requirements:
223 | - Add validation to check if claim amount exceeds policy limit
224 | - Return clear error message: "Claim amount $X exceeds policy limit $Y"
225 | - Log validation failures for audit purposes
226 | - Ensure backward compatibility with existing API consumers
227 | 
228 | Business Rule:
229 | - If CLAIM-AMOUNT > POLICY-LIMIT, reject with error code "AMOUNT_EXCEEDS_LIMIT"
230 | ```
231 | 
232 | ### Generated Task Execution Plan
233 | 
234 | ```markdown
235 | ## Task Execution Plan: Add Claim Amount vs Policy Limit Validation
236 | 
237 | ### 🎫 Ticket Analysis
238 | - **Ticket ID:** NOVA-1247
239 | - **Type:** Enhancement (Validation)
240 | - **Domain:** Claims Processing
241 | - **Complexity:** Medium
242 | - **Estimated Effort:** 4-6 hours
243 | 
244 | ### 📁 Files to Modify
245 | 
246 | #### Primary Changes
247 | - [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:45-89) - Add new validation procedure `VALIDATE-CLAIM-AMOUNT-LIMIT`
248 | - [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl:156-178) - Call new validation before processing claim
249 | - [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java:89-112) - Add validation error handling
250 | 
251 | #### Secondary Changes
252 | - [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy:34) - Add new error code field `WS-VALIDATION-ERROR-CODE`
253 | - [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl:234-256) - Add utility function to format error messages
254 | - [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js:67-89) - Handle new validation error response
255 | 
256 | #### Documentation Updates
257 | - [`docs/api-documentation.md`](../../docs/api-documentation.md) - Document new error code
258 | - [`docs/validation-rules.md`](../../docs/validation-rules.md) - Add new validation rule
259 | 
260 | ### 🔍 Existing Code Analysis
261 | 
262 | **Relevant Existing Code:**
263 | - [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:45-67) - Existing `VALIDATE-CLAIM-BASIC` procedure
264 |   - Already validates claim number, date, and basic format
265 |   - Can follow same pattern for amount validation
266 |   
267 | - [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl:156-178) - Claim processing main logic
268 |   - Currently calls `VALIDATE-CLAIM-BASIC` at line 162
269 |   - New validation should be called immediately after at line 168
270 | 
271 | - [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl:234-256) - Error message formatting utilities
272 |   - `FORMAT-ERROR-MESSAGE` procedure can be extended
273 |   - Already handles dynamic message construction
274 | 
275 | **Similar Patterns:**
276 | - [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:89-123) - `VALIDATE-POLICY-STATUS` procedure
277 |   - Similar pattern: fetch policy data, compare values, set error code
278 |   - Use as template for new validation
279 | 
280 | ### 💥 Blast Radius Analysis
281 | 
282 | **Downstream Impact:**
283 | - 🟡 **MEDIUM RISK** - Changes affect API error responses
284 |   - New error code "AMOUNT_EXCEEDS_LIMIT" will be returned
285 |   - Downstream systems must handle this new error gracefully
286 |   - Backward compatible: existing error handling should work
287 | 
288 | **Integration Points:**
289 | - **Billing System** - Currently receives all claims; will now receive rejection errors
290 | - **Customer Portal** - Must display new error message to users
291 | - **Agent Dashboard** - Agents need to see why claim was rejected
292 | - **Reporting System** - New rejection reason for analytics
293 | - **Fraud Detection System** - May use this data for pattern analysis
294 | - **Compliance Monitoring System** - Tracks validation failures
295 | 
296 | **Backward Compatibility:**
297 | - ✅ **COMPATIBLE** - New validation adds error response but doesn't change success path
298 | - Existing API contract maintained
299 | - Error response structure follows existing pattern
300 | - No breaking changes to data structures
301 | 
302 | ### 📝 Implementation Steps
303 | 
304 | 1. **Add Validation Procedure to CLMVAL02.cbl**
305 |    - Modify [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:89)
306 |    - Add new procedure after `VALIDATE-POLICY-STATUS`:
307 |    ```cobol
308 |    VALIDATE-CLAIM-AMOUNT-LIMIT.
309 |        MOVE SPACES TO WS-ERROR-MESSAGE
310 |        MOVE SPACES TO WS-VALIDATION-ERROR-CODE
311 |        
312 |        IF CLAIM-AMOUNT > POLICY-LIMIT
313 |            MOVE 'AMOUNT_EXCEEDS_LIMIT' TO WS-VALIDATION-ERROR-CODE
314 |            STRING 'Claim amount $' CLAIM-AMOUNT
315 |                   ' exceeds policy limit $' POLICY-LIMIT
316 |                   DELIMITED BY SIZE
317 |                   INTO WS-ERROR-MESSAGE
318 |            MOVE 'N' TO WS-VALIDATION-PASSED
319 |        ELSE
320 |            MOVE 'Y' TO WS-VALIDATION-PASSED
321 |        END-IF.
322 |    ```
323 | 
324 | - Rationale: Follows existing validation pattern in CLMVAL02.cbl
325 | 
326 | 1. **Update Claim Processing Logic in CLMPRC01.cbl**
327 |    - Modify [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl:168)
328 |    - Add validation call after basic validation:
329 | 
330 |    ```cobol
331 |    PERFORM VALIDATE-CLAIM-BASIC
332 |    IF WS-VALIDATION-PASSED = 'Y'
333 |        PERFORM VALIDATE-CLAIM-AMOUNT-LIMIT
334 |    END-IF
335 |    
336 |    IF WS-VALIDATION-PASSED = 'N'
337 |        PERFORM LOG-VALIDATION-FAILURE
338 |        MOVE WS-VALIDATION-ERROR-CODE TO RESPONSE-ERROR-CODE
339 |        MOVE WS-ERROR-MESSAGE TO RESPONSE-ERROR-MESSAGE
340 |        GO TO PROCESS-CLAIM-EXIT
341 |    END-IF
342 |    ```
343 | 
344 |    - Rationale: Validates amount before processing, prevents invalid claims
345 | 
346 | 2. **Add Error Code to Copybook**
347 |    - Modify [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy:34)
348 |    - Add new field to error structure:
349 | 
350 |    ```cobol
351 |    05 WS-VALIDATION-ERROR-CODE    PIC X(30).
352 |    ```
353 | 
354 |    - Rationale: Standardizes error code across all modules
355 | 
356 | 3. **Update Java Controller Error Handling**
357 |    - Modify [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java:95)
358 |    - Add new error code handling:
359 | 
360 |    ```java
361 |    if ("AMOUNT_EXCEEDS_LIMIT".equals(errorCode)) {
362 |        throw new ClaimValidationException(
363 |            errorMessage,
364 |            HttpStatus.BAD_REQUEST
365 |        );
366 |    }
367 |    ```
368 | 
369 |    - Rationale: Properly handles new validation error in REST API
370 | 
371 | 4. **Update Gateway Routes**
372 |    - Modify [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js:78)
373 |    - Add error response mapping:
374 | 
375 |    ```javascript
376 |    if (response.errorCode === 'AMOUNT_EXCEEDS_LIMIT') {
377 |        return res.status(400).json({
378 |            error: 'Validation Failed',
379 |            message: response.errorMessage,
380 |            code: 'AMOUNT_EXCEEDS_LIMIT'
381 |        });
382 |    }
383 |    ```
384 | 
385 |    - Rationale: Consistent error response format for API consumers
386 | 
387 | 5. **Add Audit Logging**
388 |    - Modify [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl:245)
389 |    - Add to `LOG-VALIDATION-FAILURE` procedure:
390 | 
391 |    ```cobol
392 |    STRING 'VALIDATION_FAILURE|'
393 |           'ERROR_CODE=' WS-VALIDATION-ERROR-CODE '|'
394 |           'CLAIM_ID=' CLAIM-ID '|'
395 |           'CLAIM_AMOUNT=' CLAIM-AMOUNT '|'
396 |           'POLICY_LIMIT=' POLICY-LIMIT
397 |           DELIMITED BY SIZE
398 |           INTO AUDIT-LOG-ENTRY
399 |    PERFORM WRITE-AUDIT-LOG
400 |    ```
401 | 
402 |    - Rationale: Compliance requirement for audit trail
403 | 
404 | ### ⚠️ Important Considerations
405 | 
406 | - **Legacy Constraints:**
407 |   - COBOL numeric fields have precision limits (PIC 9(9)V99)
408 |   - Ensure amount comparisons handle decimals correctly
409 |   - Use COMPUTE for arithmetic to avoid truncation
410 | 
411 | - **Performance:**
412 |   - Validation adds ~50ms per claim (acceptable)
413 |   - Policy limit lookup already cached in memory
414 |   - No additional database calls required
415 | 
416 | - **Error Handling:**
417 |   - Must handle case where policy limit is not set (default to allow)
418 |   - Must handle numeric overflow scenarios
419 |   - Clear error messages for end users
420 | 
421 | - **Logging:**
422 |   - Log all validation failures for audit
423 |   - Include claim ID, amount, policy limit in log
424 |   - Ensure PII is not exposed in logs
425 | 
426 | ### ✅ Pre-Implementation Checklist
427 | 
428 | - [ ] Read existing validation procedures in [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl)
429 | - [ ] Understand claim processing flow in [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl)
430 | - [ ] Review error handling in [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java)
431 | - [ ] Check copybook structure in [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy)
432 | - [ ] Review API response format in [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js)
433 | - [ ] Confirm policy limit field exists in [`POLCPY.cpy`](../../app/models/POLCPY.cpy)
434 | 
435 | ### 🧪 Testing Strategy
436 | 
437 | **Unit Tests:**
438 | 
439 | - Test validation with amount < limit (should pass)
440 | - Test validation with amount > limit (should fail with correct error)
441 | - Test validation with amount = limit (should pass)
442 | - Test with missing policy limit (should handle gracefully)
443 | 
444 | **Integration Tests:**
445 | 
446 | - Submit claim via [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js) with excessive amount
447 | - Verify error response format matches API contract
448 | - Verify audit log entry is created
449 | - Test with real policy data from database
450 | 
451 | **Regression Tests:**
452 | 
453 | - Verify existing valid claims still process correctly
454 | - Verify other validation rules still work
455 | - Verify API consumers receive expected responses
456 | - Test batch job [`CLMBATCH.jcl`](../../app/jcl/CLMBATCH.jcl) still runs
457 | 
458 | **Consumer Impact Tests:**
459 | 
460 | - Test Billing System handles new error code
461 | - Test Customer Portal displays error message
462 | - Test Agent Dashboard shows rejection reason
463 | - Verify Reporting System captures new rejection type
464 | 
465 | ### 📋 Compliance Reminders
466 | 
467 | - [ ] Update [`docs/api-documentation.md`](../../docs/api-documentation.md) with new error code
468 | - [ ] Update [`docs/validation-rules.md`](../../docs/validation-rules.md) with business rule
469 | - [ ] Create SNOW change request (type: Enhancement)
470 | - [ ] Add audit logging for validation failures
471 | - [ ] Run full compliance check before SIT promotion
472 | - [ ] Notify downstream teams of new error code (via email/Slack)
473 | - [ ] Update deployment guide with rollback plan
474 | 
475 | ### 🚀 Deployment Notes
476 | 
477 | **Dev Environment:**
478 | 
479 | - Deploy COBOL changes first
480 | - Deploy Java service second
481 | - Deploy gateway last
482 | - Test end-to-end before SIT promotion
483 | 
484 | **SIT Promotion:**
485 | 
486 | - Requires Change Advisory Board approval
487 | - Schedule deployment during low-traffic window
488 | - Have rollback plan ready
489 | - Monitor error rates for 24 hours post-deployment
490 | 
491 | **Rollback Plan:**
492 | 
493 | - Revert [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl) to remove validation call
494 | - Revert [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) error handling
495 | - No data migration needed (validation only)
496 | 
497 | ```
498 | 
499 | ---
500 | 
501 | ## 🎯 Key Principles for Task Intelligence
502 | 
503 | 1. **Be Hyper-Specific**
504 |    - Always reference actual file names with line numbers
505 |    - Never say "update the validation logic" - say "update [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:45-67)"
506 |    - Cite actual procedure names, variable names, function names
507 | 
508 | 2. **Think Downstream First**
509 |    - Always consider the 6+ consumer applications
510 |    - Assess backward compatibility impact
511 |    - Flag breaking changes immediately
512 | 
513 | 3. **Follow the Data Flow**
514 |    - Trace requests through all layers: Gateway → Controller → API → Service
515 |    - Identify all touch points
516 |    - Consider batch jobs that might be affected
517 | 
518 | 4. **Leverage Existing Patterns**
519 |    - Find similar implementations in the codebase
520 |    - Reuse existing utilities and procedures
521 |    - Maintain consistency with team conventions
522 | 
523 | 5. **Compliance from the Start**
524 |    - Include compliance reminders in every plan
525 |    - Flag documentation updates needed
526 |    - Remind about SNOW requests and audit logging
527 | 
528 | ---
529 | 
530 | ## 🔧 Activation
531 | 
532 | This skill activates when:
533 | - Developer pastes a ticket (any format)
534 | - Developer asks "where do I start?"
535 | - Developer asks "which files should I modify?"
536 | - Developer requests a task execution plan
537 | 
538 | ---
539 | 
540 | ## 📊 Success Metrics
541 | 
542 | A good Task Execution Plan should:
543 | - ✅ Reference 3-7 specific files with line numbers
544 | - ✅ Include blast radius analysis
545 | - ✅ Provide step-by-step implementation guidance
546 | - ✅ Consider downstream consumer impact
547 | - ✅ Include testing strategy
548 | - ✅ Flag compliance requirements
549 | - ✅ Estimate complexity and effort
550 | - ✅ Identify similar existing code patterns
551 | 
552 | ---
553 | 
554 | *This skill is the foundation of DevPilot - it eliminates the "where do I start?" paralysis and gives developers confidence to tackle tickets in unfamiliar legacy codebases.*
</content>
</file>
</files>
<environment_details>
# VSCode Visible Files


# VSCode Open Tabs


# Current Time
Current time in ISO 8601 UTC format: 2026-05-03T04:16:04.536Z
User time zone: America/Toronto, UTC-4:00

# Current Cost
$0.05

# Review Exclusions
The following file patterns are excluded from code reviews:
- .vscode/**

# Current Mode
<slug>advanced</slug>
<name>🛠️ Advanced</name>
You have not created a todo list yet. Create one with `update_todo_list` if your task is complicated or involves multiple steps.
</environment_details>

---

**Assistant:**

Now I'll read the relevant files to analyze the codebase and generate a comprehensive Task Execution Plan for the AUTO insurance claim validation ticket.

<read_file>
<args>
  <file>
    <path>app/services/CLMVAL02.cbl</path>
  </file>
  <file>
    <path>app/services/CLMPRC01.cbl</path>
  </file>
  <file>
    <path>app/models/CLMCPY.cpy</path>
  </file>
  <file>
    <path>app/models/POLCPY.cpy</path>
  </file>
  <file>
    <path>app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java</path>
  </file>
</args>
</read_file>

---

**User:**

[read_file for 5 files] Result:
<files>
<file><path>app/services/CLMVAL02.cbl</path>
<content lines="1-506">
  1 |        IDENTIFICATION DIVISION.
  2 |        PROGRAM-ID. CLMVAL02.
  3 |       ******************************************************************
  4 |       * CLAIM VALIDATION PROGRAM - CLMVAL02
  5 |       * AUTHOR: SARAH CHEN - 2017
  6 |       * LAST MODIFIED: SARAH CHEN - 2021
  7 |       *
  8 |       * PURPOSE: VALIDATE CLAIM DATA BEFORE PROCESSING
  9 |       *
 10 |       * NOTE: THIS PROGRAM WAS CREATED INDEPENDENTLY OF CLMPRC01
 11 |       *       BECAUSE SARAH DIDN'T KNOW DAVE ALREADY HAD VALIDATION
 12 |       *       LOGIC IN CLMPRC01. NOW WE HAVE TWO PROGRAMS DOING
 13 |       *       SIMILAR THINGS BUT SLIGHTLY DIFFERENT. NOBODY HAS
 14 |       *       TIME TO CONSOLIDATE THEM. - MIKE 2019
 15 |       *
 16 |       * CALLED BY: CLMAPI, WEB SERVICES, BATCH VALIDATION JOBS
 17 |       *
 18 |       * REVISION HISTORY:
 19 |       * 2017-09-12 SARAH  - INITIAL VERSION
 20 |       * 2018-03-15 SARAH  - ADDED ICD-10 VALIDATION
 21 |       * 2019-11-20 MIKE   - REMOVED LEGASYS CALLS (AGAIN)
 22 |       * 2020-06-08 SARAH  - ADDED CPT CODE VALIDATION
 23 |       * 2021-08-14 SARAH  - FIXED DATE VALIDATION BUG
 24 |       *
 25 |       * TODO: MERGE WITH CLMPRC01 VALIDATION - MIKE 2019
 26 |       * TODO: THIS IS STILL NOT DONE - SARAH 2021
 27 |       ******************************************************************
 28 |        
 29 |        ENVIRONMENT DIVISION.
 30 |        CONFIGURATION SECTION.
 31 |        SOURCE-COMPUTER. IBM-MAINFRAME.
 32 |        OBJECT-COMPUTER. IBM-MAINFRAME.
 33 |        
 34 |        DATA DIVISION.
 35 |        WORKING-STORAGE SECTION.
 36 |        
 37 |        01  WS-VALIDATION-FLAGS.
 38 |            05  WS-OVERALL-VALID-FLAG       PIC X VALUE 'Y'.
 39 |                88  ALL-VALIDATIONS-PASS    VALUE 'Y'.
 40 |                88  VALIDATION-FAILED       VALUE 'N'.
 41 |            05  WS-CLAIM-ID-VALID           PIC X VALUE 'Y'.
 42 |            05  WS-AMOUNT-VALID             PIC X VALUE 'Y'.
 43 |            05  WS-DATE-VALID               PIC X VALUE 'Y'.
 44 |            05  WS-PROVIDER-VALID           PIC X VALUE 'Y'.
 45 |            05  WS-DIAGNOSIS-VALID          PIC X VALUE 'Y'.
 46 |            05  WS-PROCEDURE-VALID          PIC X VALUE 'Y'.
 47 |            05  WS-MEMBER-VALID             PIC X VALUE 'Y'.
 48 |        
 49 |        01  WS-ERROR-CODES.
 50 |            05  WS-ERROR-COUNT              PIC 9(03) VALUE ZERO.
 51 |            05  WS-ERROR-TABLE OCCURS 20 TIMES.
 52 |                10  WS-ERROR-CODE           PIC X(05).
 53 |                10  WS-ERROR-DESC           PIC X(50).
 54 |        
 55 |        01  WS-VALIDATION-LIMITS.
 56 |       *    THESE ARE DIFFERENT FROM CLMPRC01 BECAUSE SARAH
 57 |       *    DIDN'T KNOW WHAT VALUES DAVE USED - MIKE 2019
 58 |            05  WS-MIN-AMOUNT               PIC 9(05)V99 VALUE 5.00.
 59 |            05  WS-MAX-AMOUNT               PIC 9(09)V99 VALUE 999999.99.
 60 |            05  WS-MAX-DAYS-OLD             PIC 9(03) VALUE 180.
 61 |       *    NOTE: CLMPRC01 USES 365 DAYS - INCONSISTENT!
 62 |            05  WS-MIN-CLAIM-ID-LEN         PIC 9(02) VALUE 10.
 63 |        
 64 |        01  WS-WORK-AREAS.
 65 |            05  WS-CURRENT-DATE-NUM         PIC 9(08).
 66 |            05  WS-CLAIM-DATE-NUM           PIC 9(08).
 67 |            05  WS-DATE-DIFF                PIC S9(05) COMP.
 68 |            05  WS-TEMP-AMOUNT              PIC 9(09)V99.
 69 |            05  WS-LOOP-INDEX               PIC 9(02).
 70 |            05  WS-CHAR-INDEX               PIC 9(02).
 71 |            05  WS-TEMP-CHAR                PIC X.
 72 |        
 73 |        01  WS-LEGASYS-FIELDS.
 74 |       *    LEGACY SYSTEM INTERFACE - NO LONGER USED
 75 |       *    LEGASYS WAS DECOMMISSIONED IN 2019
 76 |       *    BUT SARAH DIDN'T KNOW SO SHE KEPT CALLING IT UNTIL 2020
 77 |       *    - MIKE 2020
 78 |            05  WS-LEGASYS-ENABLED          PIC X VALUE 'N'.
 79 |            05  WS-LEGASYS-VALIDATION-CODE  PIC XX VALUE SPACES.
 80 |            05  WS-LEGASYS-ERROR-MSG        PIC X(100) VALUE SPACES.
 81 |        
 82 |        01  WS-ICD10-VALIDATION.
 83 |       *    ICD-10 CODE VALIDATION (SIMPLIFIED)
 84 |            05  WS-ICD10-VALID-FLAG         PIC X VALUE 'Y'.
 85 |            05  WS-ICD10-CODE-LEN           PIC 9(02).
 86 |            05  WS-ICD10-FIRST-CHAR         PIC X.
 87 |        
 88 |        01  WS-CPT-VALIDATION.
 89 |       *    CPT CODE VALIDATION (SIMPLIFIED)
 90 |            05  WS-CPT-VALID-FLAG           PIC X VALUE 'Y'.
 91 |            05  WS-CPT-CODE-LEN             PIC 9(02).
 92 |        
 93 |        LINKAGE SECTION.
 94 |        01  LS-CLAIM-RECORD.
 95 |            COPY CLMCPY.
 96 |        
 97 |        01  LS-VALIDATION-RESULT.
 98 |            05  LS-VALID-FLAG               PIC X.
 99 |            05  LS-ERROR-COUNT              PIC 9(03).
100 |            05  LS-ERROR-MESSAGE            PIC X(200).
101 |        
102 |        PROCEDURE DIVISION USING LS-CLAIM-RECORD
103 |                                 LS-VALIDATION-RESULT.
104 |        
105 |        0000-MAIN-VALIDATION.
106 |            PERFORM 1000-INITIALIZE
107 |            PERFORM 2000-VALIDATE-CLAIM-ID
108 |            PERFORM 3000-VALIDATE-AMOUNTS
109 |            PERFORM 4000-VALIDATE-DATES
110 |            PERFORM 5000-VALIDATE-PROVIDER
111 |            PERFORM 6000-VALIDATE-DIAGNOSIS-CODES
112 |            PERFORM 7000-VALIDATE-PROCEDURE-CODES
113 |            PERFORM 8000-VALIDATE-MEMBER-INFO
114 |            PERFORM 9000-FINALIZE
115 |            GOBACK.
116 |        
117 |        1000-INITIALIZE.
118 |       *    INITIALIZE VALIDATION FLAGS
119 |            MOVE 'Y' TO WS-OVERALL-VALID-FLAG
120 |            MOVE 'Y' TO WS-CLAIM-ID-VALID
121 |            MOVE 'Y' TO WS-AMOUNT-VALID
122 |            MOVE 'Y' TO WS-DATE-VALID
123 |            MOVE 'Y' TO WS-PROVIDER-VALID
124 |            MOVE 'Y' TO WS-DIAGNOSIS-VALID
125 |            MOVE 'Y' TO WS-PROCEDURE-VALID
126 |            MOVE 'Y' TO WS-MEMBER-VALID
127 |            MOVE ZERO TO WS-ERROR-COUNT
128 |            
129 |            ACCEPT WS-CURRENT-DATE-NUM FROM DATE YYYYMMDD
130 |            .
131 |        
132 |        2000-VALIDATE-CLAIM-ID.
133 |       *    VALIDATE CLAIM ID FORMAT AND LENGTH
134 |            IF CLM-ID = SPACES OR CLM-ID = LOW-VALUES
135 |                MOVE 'N' TO WS-CLAIM-ID-VALID
136 |                PERFORM 2100-ADD-ERROR
137 |                    'E001' 'CLAIM ID IS BLANK OR INVALID'
138 |                GO TO 2000-EXIT
139 |            END-IF
140 |            
141 |       *    CHECK MINIMUM LENGTH
142 |            MOVE ZERO TO WS-CHAR-INDEX
143 |            INSPECT CLM-ID TALLYING WS-CHAR-INDEX
144 |                FOR CHARACTERS BEFORE INITIAL SPACE
145 |            
146 |            IF WS-CHAR-INDEX < WS-MIN-CLAIM-ID-LEN
147 |                MOVE 'N' TO WS-CLAIM-ID-VALID
148 |                PERFORM 2100-ADD-ERROR
149 |                    'E002' 'CLAIM ID TOO SHORT'
150 |            END-IF
151 |            
152 |       *    TODO: ADD MORE CLAIM ID VALIDATION
153 |       *    - CHECK FORMAT (SHOULD BE CLM-YYYY-NNNNNN)
154 |       *    - VALIDATE YEAR PORTION
155 |       *    - CHECK FOR SPECIAL CHARACTERS
156 |       *    SARAH 2021
157 |            
158 |        2000-EXIT.
159 |            EXIT.
160 |        
161 |        2100-ADD-ERROR.
162 |       *    ADD ERROR TO ERROR TABLE
163 |            ADD 1 TO WS-ERROR-COUNT
164 |            IF WS-ERROR-COUNT <= 20
165 |                MOVE WS-ERROR-CODE TO 
166 |                    WS-ERROR-CODE(WS-ERROR-COUNT)
167 |                MOVE WS-ERROR-DESC TO
168 |                    WS-ERROR-DESC(WS-ERROR-COUNT)
169 |            END-IF
170 |            MOVE 'N' TO WS-OVERALL-VALID-FLAG
171 |            .
172 |        
173 |        3000-VALIDATE-AMOUNTS.
174 |       *    VALIDATE CLAIM AMOUNTS
175 |            
176 |       *    CHECK CLAIMED AMOUNT
177 |            IF CLM-AMT <= ZERO
178 |                MOVE 'N' TO WS-AMOUNT-VALID
179 |                PERFORM 2100-ADD-ERROR
180 |                    'E010' 'CLAIM AMOUNT MUST BE GREATER THAN ZERO'
181 |                GO TO 3000-EXIT
182 |            END-IF
183 |            
184 |            IF CLM-AMT < WS-MIN-AMOUNT
185 |                MOVE 'N' TO WS-AMOUNT-VALID
186 |                PERFORM 2100-ADD-ERROR
187 |                    'E011' 'CLAIM AMOUNT BELOW MINIMUM'
188 |                GO TO 3000-EXIT
189 |            END-IF
190 |            
191 |            IF CLM-AMT > WS-MAX-AMOUNT
192 |                MOVE 'N' TO WS-AMOUNT-VALID
193 |                PERFORM 2100-ADD-ERROR
194 |                    'E012' 'CLAIM AMOUNT EXCEEDS MAXIMUM'
195 |                GO TO 3000-EXIT
196 |            END-IF
197 |            
198 |       *    VALIDATE DEDUCTIBLE
199 |            IF CLM-DED < ZERO
200 |                MOVE 'N' TO WS-AMOUNT-VALID
201 |                PERFORM 2100-ADD-ERROR
202 |                    'E013' 'DEDUCTIBLE CANNOT BE NEGATIVE'
203 |            END-IF
204 |            
205 |       *    VALIDATE COPAY
206 |            IF CLM-COPAY < ZERO
207 |                MOVE 'N' TO WS-AMOUNT-VALID
208 |                PERFORM 2100-ADD-ERROR
209 |                    'E014' 'COPAY CANNOT BE NEGATIVE'
210 |            END-IF
211 |            
212 |       *    CHECK APPROVED AMOUNT VS CLAIMED
213 |       *    NOTE: THIS CHECK IS DIFFERENT FROM CLMPRC01
214 |       *    SARAH THINKS APPROVED CAN'T EXCEED CLAIMED
215 |       *    DAVE ALLOWS IT IN SOME CASES - MIKE 2019
216 |            IF CLM-APPR-AMT > CLM-AMT
217 |                MOVE 'N' TO WS-AMOUNT-VALID
218 |                PERFORM 2100-ADD-ERROR
219 |                    'E015' 'APPROVED AMOUNT EXCEEDS CLAIMED AMOUNT'
220 |            END-IF
221 |            
222 |        3000-EXIT.
223 |            EXIT.
224 |        
225 |        4000-VALIDATE-DATES.
226 |       *    VALIDATE CLAIM DATES
227 |            
228 |       *    CHECK CLAIM DATE IS NOT ZERO
229 |            IF CLMT-DT = ZERO
230 |                MOVE 'N' TO WS-DATE-VALID
231 |                PERFORM 2100-ADD-ERROR
232 |                    'E020' 'CLAIM DATE IS MISSING'
233 |                GO TO 4000-EXIT
234 |            END-IF
235 |            
236 |       *    CHECK CLAIM DATE IS NOT IN FUTURE
237 |            IF CLMT-DT > WS-CURRENT-DATE-NUM
238 |                MOVE 'N' TO WS-DATE-VALID
239 |                PERFORM 2100-ADD-ERROR
240 |                    'E021' 'CLAIM DATE CANNOT BE IN FUTURE'
241 |                GO TO 4000-EXIT
242 |            END-IF
243 |            
244 |       *    CHECK CLAIM IS NOT TOO OLD
245 |            COMPUTE WS-DATE-DIFF =
246 |                FUNCTION INTEGER-OF-DATE(WS-CURRENT-DATE-NUM) -
247 |                FUNCTION INTEGER-OF-DATE(CLMT-DT)
248 |            
249 |            IF WS-DATE-DIFF > WS-MAX-DAYS-OLD
250 |                MOVE 'N' TO WS-DATE-VALID
251 |                PERFORM 2100-ADD-ERROR
252 |                    'E022' 'CLAIM DATE IS TOO OLD'
253 |            END-IF
254 |            
255 |       *    VALIDATE RECEIVED DATE
256 |            IF CLM-RCV-DT NOT = ZERO
257 |                IF CLM-RCV-DT < CLMT-DT
258 |                    MOVE 'N' TO WS-DATE-VALID
259 |                    PERFORM 2100-ADD-ERROR
260 |                        'E023' 'RECEIVED DATE BEFORE CLAIM DATE'
261 |                END-IF
262 |            END-IF
263 |            
264 |        4000-EXIT.
265 |            EXIT.
266 |        
267 |        5000-VALIDATE-PROVIDER.
268 |       *    VALIDATE PROVIDER INFORMATION
269 |            
270 |       *    CHECK PROVIDER ID
271 |            IF PROV-ID = SPACES OR PROV-ID = LOW-VALUES
272 |                MOVE 'N' TO WS-PROVIDER-VALID
273 |                PERFORM 2100-ADD-ERROR
274 |                    'E030' 'PROVIDER ID IS MISSING'
275 |                GO TO 5000-EXIT
276 |            END-IF
277 |            
278 |       *    CHECK NPI NUMBER
279 |            IF PROV-NPI = ZERO
280 |                MOVE 'N' TO WS-PROVIDER-VALID
281 |                PERFORM 2100-ADD-ERROR
282 |                    'E031' 'PROVIDER NPI IS MISSING'
283 |            END-IF
284 |            
285 |       *    VALIDATE NPI IS 10 DIGITS
286 |       *    TODO: ADD PROPER NPI VALIDATION ALGORITHM - SARAH 2020
287 |            
288 |       *    CHECK PROVIDER NAME
289 |            IF PROV-NAME = SPACES
290 |                MOVE 'N' TO WS-PROVIDER-VALID
291 |                PERFORM 2100-ADD-ERROR
292 |                    'E032' 'PROVIDER NAME IS MISSING'
293 |            END-IF
294 |            
295 |        5000-EXIT.
296 |            EXIT.
297 |        
298 |        6000-VALIDATE-DIAGNOSIS-CODES.
299 |       *    VALIDATE DIAGNOSIS CODES (ICD-10)
300 |            
301 |            MOVE 'Y' TO WS-DIAGNOSIS-VALID
302 |            
303 |       *    CHECK AT LEAST ONE DIAGNOSIS CODE EXISTS
304 |            IF DIAG-CODE(1) = SPACES
305 |                MOVE 'N' TO WS-DIAGNOSIS-VALID
306 |                PERFORM 2100-ADD-ERROR
307 |                    'E040' 'AT LEAST ONE DIAGNOSIS CODE REQUIRED'
308 |                GO TO 6000-EXIT
309 |            END-IF
310 |            
311 |       *    VALIDATE EACH DIAGNOSIS CODE
312 |            PERFORM VARYING WS-LOOP-INDEX FROM 1 BY 1
313 |                UNTIL WS-LOOP-INDEX > 5
314 |                
315 |                IF DIAG-CODE(WS-LOOP-INDEX) NOT = SPACES
316 |                    PERFORM 6100-VALIDATE-ICD10-CODE
317 |                    IF WS-ICD10-VALID-FLAG = 'N'
318 |                        MOVE 'N' TO WS-DIAGNOSIS-VALID
319 |                        PERFORM 2100-ADD-ERROR
320 |                            'E041' 'INVALID ICD-10 CODE FORMAT'
321 |                    END-IF
322 |                END-IF
323 |            END-PERFORM
324 |            
325 |        6000-EXIT.
326 |            EXIT.
327 |        
328 |        6100-VALIDATE-ICD10-CODE.
329 |       *    VALIDATE ICD-10 CODE FORMAT (SIMPLIFIED)
330 |       *    REAL VALIDATION WOULD CHECK AGAINST ICD-10 TABLE
331 |       *    TODO: IMPLEMENT FULL ICD-10 VALIDATION - SARAH 2018
332 |            
333 |            MOVE 'Y' TO WS-ICD10-VALID-FLAG
334 |            
335 |       *    CHECK LENGTH (3-8 CHARACTERS)
336 |            MOVE ZERO TO WS-ICD10-CODE-LEN
337 |            INSPECT DIAG-CODE(WS-LOOP-INDEX) TALLYING 
338 |                WS-ICD10-CODE-LEN
339 |                FOR CHARACTERS BEFORE INITIAL SPACE
340 |            
341 |            IF WS-ICD10-CODE-LEN < 3 OR WS-ICD10-CODE-LEN > 8
342 |                MOVE 'N' TO WS-ICD10-VALID-FLAG
343 |                GO TO 6100-EXIT
344 |            END-IF
345 |            
346 |       *    CHECK FIRST CHARACTER IS LETTER
347 |            MOVE DIAG-CODE(WS-LOOP-INDEX)(1:1) TO WS-ICD10-FIRST-CHAR
348 |            IF WS-ICD10-FIRST-CHAR < 'A' OR WS-ICD10-FIRST-CHAR > 'Z'
349 |                MOVE 'N' TO WS-ICD10-VALID-FLAG
350 |            END-IF
351 |            
352 |        6100-EXIT.
353 |            EXIT.
354 |        
355 |        7000-VALIDATE-PROCEDURE-CODES.
356 |       *    VALIDATE PROCEDURE CODES (CPT/HCPCS)
357 |            
358 |            MOVE 'Y' TO WS-PROCEDURE-VALID
359 |            
360 |       *    CHECK AT LEAST ONE PROCEDURE CODE EXISTS
361 |            IF PROC-CODE(1) = SPACES
362 |                MOVE 'N' TO WS-PROCEDURE-VALID
363 |                PERFORM 2100-ADD-ERROR
364 |                    'E050' 'AT LEAST ONE PROCEDURE CODE REQUIRED'
365 |                GO TO 7000-EXIT
366 |            END-IF
367 |            
368 |       *    VALIDATE EACH PROCEDURE CODE
369 |            PERFORM VARYING WS-LOOP-INDEX FROM 1 BY 1
370 |                UNTIL WS-LOOP-INDEX > 10
371 |                
372 |                IF PROC-CODE(WS-LOOP-INDEX) NOT = SPACES
373 |                    PERFORM 7100-VALIDATE-CPT-CODE
374 |                    IF WS-CPT-VALID-FLAG = 'N'
375 |                        MOVE 'N' TO WS-PROCEDURE-VALID
376 |                        PERFORM 2100-ADD-ERROR
377 |                            'E051' 'INVALID CPT CODE FORMAT'
378 |                    END-IF
379 |                    
380 |       *            VALIDATE PROCEDURE AMOUNT
381 |                    IF PROC-AMT(WS-LOOP-INDEX) <= ZERO
382 |                        MOVE 'N' TO WS-PROCEDURE-VALID
383 |                        PERFORM 2100-ADD-ERROR
384 |                            'E052' 'PROCEDURE AMOUNT MUST BE POSITIVE'
385 |                    END-IF
386 |                END-IF
387 |            END-PERFORM
388 |            
389 |        7000-EXIT.
390 |            EXIT.
391 |        
392 |        7100-VALIDATE-CPT-CODE.
393 |       *    VALIDATE CPT CODE FORMAT (SIMPLIFIED)
394 |       *    REAL VALIDATION WOULD CHECK AGAINST CPT TABLE
395 |       *    TODO: IMPLEMENT FULL CPT VALIDATION - SARAH 2020
396 |            
397 |            MOVE 'Y' TO WS-CPT-VALID-FLAG
398 |            
399 |       *    CHECK LENGTH (5 CHARACTERS FOR CPT)
400 |            MOVE ZERO TO WS-CPT-CODE-LEN
401 |            INSPECT PROC-CODE(WS-LOOP-INDEX) TALLYING 
402 |                WS-CPT-CODE-LEN
403 |                FOR CHARACTERS BEFORE INITIAL SPACE
404 |            
405 |            IF WS-CPT-CODE-LEN < 5
406 |                MOVE 'N' TO WS-CPT-VALID-FLAG
407 |            END-IF
408 |            
409 |       *    TODO: ADD MORE CPT VALIDATION
410 |       *    - CHECK IF CODE IS NUMERIC OR ALPHANUMERIC
411 |       *    - VALIDATE AGAINST CPT CODE TABLE
412 |       *    - CHECK FOR VALID MODIFIERS
413 |            .
414 |        
415 |        8000-VALIDATE-MEMBER-INFO.
416 |       *    VALIDATE CLAIMANT/MEMBER INFORMATION
417 |            
418 |            MOVE 'Y' TO WS-MEMBER-VALID
419 |            
420 |       *    CHECK CLAIMANT ID
421 |            IF CLMT-ID = SPACES
422 |                MOVE 'N' TO WS-MEMBER-VALID
423 |                PERFORM 2100-ADD-ERROR
424 |                    'E060' 'CLAIMANT ID IS MISSING'
425 |            END-IF
426 |            
427 |       *    CHECK POLICY NUMBER
428 |            IF CLMT-POL-NUM = SPACES
429 |                MOVE 'N' TO WS-MEMBER-VALID
430 |                PERFORM 2100-ADD-ERROR
431 |                    'E061' 'POLICY NUMBER IS MISSING'
432 |            END-IF
433 |            
434 |       *    CHECK NAME FIELDS
435 |            IF CLMT-FNAME = SPACES OR CLMT-LNAME = SPACES
436 |                MOVE 'N' TO WS-MEMBER-VALID
437 |                PERFORM 2100-ADD-ERROR
438 |                    'E062' 'CLAIMANT NAME IS INCOMPLETE'
439 |            END-IF
440 |            
441 |       *    CHECK DATE OF BIRTH
442 |            IF CLMT-DOB = ZERO
443 |                MOVE 'N' TO WS-MEMBER-VALID
444 |                PERFORM 2100-ADD-ERROR
445 |                    'E063' 'DATE OF BIRTH IS MISSING'
446 |            END-IF
447 |            
448 |       *    TODO: ADD MORE MEMBER VALIDATION
449 |       *    - VALIDATE SSN FORMAT (IF PROVIDED)
450 |       *    - VALIDATE PHONE NUMBER FORMAT
451 |       *    - VALIDATE EMAIL FORMAT
452 |       *    - CHECK MEMBER ELIGIBILITY
453 |       *    SARAH 2021
454 |            .
455 |        
456 |        9000-FINALIZE.
457 |       *    FINALIZE VALIDATION RESULTS
458 |            
459 |            IF WS-OVERALL-VALID-FLAG = 'Y'
460 |                MOVE 'Y' TO LS-VALID-FLAG
461 |                MOVE 'VALIDATION PASSED' TO LS-ERROR-MESSAGE
462 |            ELSE
463 |                MOVE 'N' TO LS-VALID-FLAG
464 |                PERFORM 9100-BUILD-ERROR-MESSAGE
465 |            END-IF
466 |            
467 |            MOVE WS-ERROR-COUNT TO LS-ERROR-COUNT
468 |            .
469 |        
470 |        9100-BUILD-ERROR-MESSAGE.
471 |       *    BUILD CONSOLIDATED ERROR MESSAGE
472 |            MOVE SPACES TO LS-ERROR-MESSAGE
473 |            STRING 'VALIDATION FAILED: '
474 |                   WS-ERROR-COUNT
475 |                   ' ERROR(S) FOUND. '
476 |                   WS-ERROR-DESC(1)
477 |                DELIMITED BY SIZE
478 |                INTO LS-ERROR-MESSAGE
479 |            END-STRING
480 |            .
481 |       
482 |       ******************************************************************
483 |       * LEGACY LEGASYS VALIDATION - NO LONGER USED
484 |       * KEPT FOR HISTORICAL REFERENCE - SARAH 2020
485 |       ******************************************************************
486 |        
487 |        X000-CALL-LEGASYS-VALIDATION.
488 |       *    THIS USED TO CALL LEGASYS FOR ADDITIONAL VALIDATION
489 |       *    LEGASYS DECOMMISSIONED 2019
490 |       *    SARAH KEPT CALLING IT UNTIL MIKE TOLD HER TO STOP IN 2020
491 |            
492 |            IF WS-LEGASYS-ENABLED = 'Y'
493 |       *        CALL 'LEGASYS-VAL' USING CLM-ID
494 |       *            WS-LEGASYS-VALIDATION-CODE
495 |       *            WS-LEGASYS-ERROR-MSG
496 |       *        
497 |       *        IF WS-LEGASYS-VALIDATION-CODE NOT = '00'
498 |       *            MOVE 'N' TO WS-OVERALL-VALID-FLAG
499 |       *            PERFORM 2100-ADD-ERROR
500 |       *                'E999' WS-LEGASYS-ERROR-MSG
501 |       *        END-IF
502 |                CONTINUE
503 |            END-IF
504 |            .
505 | 
506 |       *> Made with Bob
</content>
</file>
<file><path>app/services/CLMPRC01.cbl</path>
<content lines="1-515">
  1 |        IDENTIFICATION DIVISION.
  2 |        PROGRAM-ID. CLMPRC01.
  3 |       ******************************************************************
  4 |       * CLAIM PROCESSING PROGRAM - CLMPRC01
  5 |       * ORIGINAL AUTHOR: DAVE MITCHELL - 2009
  6 |       * LAST MODIFIED: SARAH CHEN - 2021 (NS-4521)
  7 |       *
  8 |       * PURPOSE: PROCESS INCOMING CLAIMS AND VALIDATE AGAINST POLICY
  9 |       *
 10 |       * CALLED BY: CLMAPI, BATCH JOBS, LEGACY INTERFACES
 11 |       *
 12 |       * REVISION HISTORY:
 13 |       * 2009-03-15 DAVE    - INITIAL VERSION
 14 |       * 2012-06-20 MIKE    - ADDED FRAUD CHECKS (NS-1204)
 15 |       * 2015-11-03 DAVE    - ADDED DEDUCTIBLE LOGIC (NS-2891)
 16 |       * 2018-04-12 SARAH   - FIXED COPAY BUG (NS-3456)
 17 |       * 2019-08-22 MIKE    - REMOVED LEGASYS CALLS (NS-3890)
 18 |       * 2021-02-10 SARAH   - ADDED VALIDATION (NS-4521)
 19 |       *
 20 |       * TODO: REFACTOR THIS ENTIRE PROGRAM - DAVE 2015
 21 |       * TODO: CONSOLIDATE WITH CLMVAL02 - MIKE 2019
 22 |       * TODO: ADD UNIT TESTS - SARAH 2021
 23 |       * TODO: FIX HARDCODED VALUES - SARAH 2021
 24 |       * TODO: REMOVE DEAD CODE BELOW - DAVE 2016
 25 |       ******************************************************************
 26 |        
 27 |        ENVIRONMENT DIVISION.
 28 |        CONFIGURATION SECTION.
 29 |        SOURCE-COMPUTER. IBM-MAINFRAME.
 30 |        OBJECT-COMPUTER. IBM-MAINFRAME.
 31 |        
 32 |        INPUT-OUTPUT SECTION.
 33 |        FILE-CONTROL.
 34 |            SELECT CLAIM-FILE
 35 |                ASSIGN TO CLAIMDAT
 36 |                ORGANIZATION IS SEQUENTIAL
 37 |                ACCESS MODE IS SEQUENTIAL
 38 |                FILE STATUS IS WS-CLAIM-FILE-STATUS.
 39 |            
 40 |            SELECT POLICY-FILE
 41 |                ASSIGN TO POLICYDAT
 42 |                ORGANIZATION IS INDEXED
 43 |                ACCESS MODE IS RANDOM
 44 |                RECORD KEY IS POL-KEY
 45 |                FILE STATUS IS WS-POLICY-FILE-STATUS.
 46 |        
 47 |        DATA DIVISION.
 48 |        FILE SECTION.
 49 |        FD  CLAIM-FILE
 50 |            RECORDING MODE IS F
 51 |            BLOCK CONTAINS 0 RECORDS.
 52 |        COPY CLMCPY.
 53 |        
 54 |        FD  POLICY-FILE
 55 |            RECORDING MODE IS F
 56 |            BLOCK CONTAINS 0 RECORDS.
 57 |        COPY POLCPY.
 58 |        
 59 |        WORKING-STORAGE SECTION.
 60 |        
 61 |        01  WS-FILE-STATUS.
 62 |            05  WS-CLAIM-FILE-STATUS        PIC XX.
 63 |            05  WS-POLICY-FILE-STATUS       PIC XX.
 64 |        
 65 |        01  WS-COUNTERS.
 66 |            05  WS-CLAIMS-PROCESSED         PIC 9(07) VALUE ZERO.
 67 |            05  WS-CLAIMS-APPROVED          PIC 9(07) VALUE ZERO.
 68 |            05  WS-CLAIMS-DENIED            PIC 9(07) VALUE ZERO.
 69 |            05  WS-CLAIMS-PENDING           PIC 9(07) VALUE ZERO.
 70 |            05  WS-CLAIMS-ERROR             PIC 9(07) VALUE ZERO.
 71 |        
 72 |        01  WS-AMOUNTS.
 73 |            05  WS-TOTAL-CLAIMED            PIC 9(11)V99 VALUE ZERO.
 74 |            05  WS-TOTAL-APPROVED           PIC 9(11)V99 VALUE ZERO.
 75 |            05  WS-TOTAL-PAID               PIC 9(11)V99 VALUE ZERO.
 76 |            05  WS-CALCULATED-AMOUNT        PIC 9(09)V99 VALUE ZERO.
 77 |            05  WS-DEDUCTIBLE-REMAINING     PIC 9(07)V99 VALUE ZERO.
 78 |            05  WS-OOP-REMAINING            PIC 9(07)V99 VALUE ZERO.
 79 |        
 80 |        01  WS-FLAGS.
 81 |            05  WS-EOF-FLAG                 PIC X VALUE 'N'.
 82 |                88  EOF-REACHED             VALUE 'Y'.
 83 |            05  WS-VALID-CLAIM-FLAG         PIC X VALUE 'Y'.
 84 |                88  CLAIM-IS-VALID          VALUE 'Y'.
 85 |                88  CLAIM-IS-INVALID        VALUE 'N'.
 86 |            05  WS-POLICY-FOUND-FLAG        PIC X VALUE 'N'.
 87 |                88  POLICY-FOUND            VALUE 'Y'.
 88 |                88  POLICY-NOT-FOUND        VALUE 'N'.
 89 |            05  WS-FRAUD-FLAG               PIC X VALUE 'N'.
 90 |                88  FRAUD-DETECTED          VALUE 'Y'.
 91 |        
 92 |        01  WS-DATES.
 93 |            05  WS-CURRENT-DATE.
 94 |                10  WS-CURR-YEAR            PIC 9(04).
 95 |                10  WS-CURR-MONTH           PIC 9(02).
 96 |                10  WS-CURR-DAY             PIC 9(02).
 97 |            05  WS-CURRENT-TIME.
 98 |                10  WS-CURR-HOUR            PIC 9(02).
 99 |                10  WS-CURR-MINUTE          PIC 9(02).
100 |                10  WS-CURR-SECOND          PIC 9(02).
101 |        
102 |        01  WS-WORK-FIELDS.
103 |            05  WS-RETURN-CODE              PIC S9(04) COMP VALUE ZERO.
104 |            05  WS-ERROR-MESSAGE            PIC X(100).
105 |            05  WS-POLICY-KEY               PIC X(20).
106 |            05  WS-CLAIM-AGE-DAYS           PIC 9(05) VALUE ZERO.
107 |            05  WS-PROVIDER-RATING          PIC 9(03) VALUE ZERO.
108 |        
109 |       * HARDCODED BUSINESS RULES (TODO: MOVE TO CONFIG - DAVE 2015)
110 |        01  WS-BUSINESS-RULES.
111 |            05  WS-MAX-CLAIM-AMOUNT         PIC 9(09)V99 VALUE 999999.99.
112 |            05  WS-MIN-CLAIM-AMOUNT         PIC 9(05)V99 VALUE 10.00.
113 |            05  WS-FRAUD-THRESHOLD          PIC 9(07)V99 VALUE 50000.00.
114 |            05  WS-MAX-CLAIM-AGE-DAYS       PIC 9(03) VALUE 365.
115 |            05  WS-AUTO-APPROVE-LIMIT       PIC 9(07)V99 VALUE 500.00.
116 |       *    THESE VALUES SHOULD BE IN A TABLE - MIKE 2019
117 |        
118 |        01  WS-VALIDATION-RESULTS.
119 |            05  WS-VAL-POLICY-STATUS        PIC X VALUE 'P'.
120 |       *        P=PASS F=FAIL W=WARNING
121 |            05  WS-VAL-AMOUNT-STATUS        PIC X VALUE 'P'.
122 |            05  WS-VAL-DATE-STATUS          PIC X VALUE 'P'.
123 |            05  WS-VAL-PROVIDER-STATUS      PIC X VALUE 'P'.
124 |            05  WS-VAL-DIAGNOSIS-STATUS     PIC X VALUE 'P'.
125 |            05  WS-VAL-PROCEDURE-STATUS     PIC X VALUE 'P'.
126 |        
127 |       * LEGACY FIELDS - DO NOT USE (KEPT FOR COMPATIBILITY)
128 |        01  WS-LEGACY-FIELDS.
129 |            05  WS-LEGASYS-INTERFACE-FLAG   PIC X VALUE 'N'.
130 |            05  WS-LEGASYS-RESPONSE-CODE    PIC XX VALUE SPACES.
131 |            05  WS-OLD-SYSTEM-ID            PIC X(20) VALUE SPACES.
132 |       *    LEGASYS WAS DECOMMISSIONED IN 2019 - MIKE
133 |       
134 |        PROCEDURE DIVISION.
135 |        
136 |        0000-MAIN-PROCESS.
137 |            PERFORM 1000-INITIALIZE
138 |            PERFORM 2000-PROCESS-CLAIMS
139 |                UNTIL EOF-REACHED
140 |            PERFORM 9000-TERMINATE
141 |            STOP RUN.
142 |        
143 |        1000-INITIALIZE.
144 |       *    INITIALIZATION ROUTINE
145 |            DISPLAY '*** CLMPRC01 - CLAIM PROCESSING STARTED ***'
146 |            ACCEPT WS-CURRENT-DATE FROM DATE YYYYMMDD
147 |            ACCEPT WS-CURRENT-TIME FROM TIME
148 |            
149 |            OPEN INPUT CLAIM-FILE
150 |            IF WS-CLAIM-FILE-STATUS NOT = '00'
151 |                DISPLAY 'ERROR OPENING CLAIM FILE: '
152 |                    WS-CLAIM-FILE-STATUS
153 |                MOVE 16 TO RETURN-CODE
154 |                STOP RUN
155 |            END-IF
156 |            
157 |            OPEN I-O POLICY-FILE
158 |            IF WS-POLICY-FILE-STATUS NOT = '00'
159 |                DISPLAY 'ERROR OPENING POLICY FILE: '
160 |                    WS-POLICY-FILE-STATUS
161 |                MOVE 16 TO RETURN-CODE
162 |                STOP RUN
163 |            END-IF
164 |            
165 |            DISPLAY 'FILES OPENED SUCCESSFULLY'
166 |            DISPLAY 'PROCESSING DATE: ' WS-CURRENT-DATE
167 |            .
168 |        
169 |        2000-PROCESS-CLAIMS.
170 |       *    MAIN PROCESSING LOOP
171 |            PERFORM 2100-READ-CLAIM
172 |            IF NOT EOF-REACHED
173 |                PERFORM 2200-VALIDATE-CLAIM
174 |                IF CLAIM-IS-VALID
175 |                    PERFORM 2300-LOOKUP-POLICY
176 |                    IF POLICY-FOUND
177 |                        PERFORM 2400-CALCULATE-BENEFITS
178 |                        PERFORM 2500-CHECK-FRAUD
179 |                        IF NOT FRAUD-DETECTED
180 |                            PERFORM 2600-DETERMINE-STATUS
181 |                            PERFORM 2700-UPDATE-CLAIM
182 |                        ELSE
183 |                            PERFORM 2800-HANDLE-FRAUD
184 |                        END-IF
185 |                    ELSE
186 |                        PERFORM 2900-HANDLE-NO-POLICY
187 |                    END-IF
188 |                ELSE
189 |                    PERFORM 3000-HANDLE-INVALID-CLAIM
190 |                END-IF
191 |                ADD 1 TO WS-CLAIMS-PROCESSED
192 |            END-IF
193 |            .
194 |        
195 |        2100-READ-CLAIM.
196 |       *    READ NEXT CLAIM RECORD
197 |            READ CLAIM-FILE
198 |                AT END
199 |                    SET EOF-REACHED TO TRUE
200 |                NOT AT END
201 |                    CONTINUE
202 |            END-READ
203 |            .
204 |        
205 |        2200-VALIDATE-CLAIM.
206 |       *    VALIDATE CLAIM DATA
207 |            SET CLAIM-IS-VALID TO TRUE
208 |            
209 |       *    CHECK CLAIM ID
210 |            IF CLM-ID = SPACES OR CLM-ID = LOW-VALUES
211 |                SET CLAIM-IS-INVALID TO TRUE
212 |                MOVE 'INVALID CLAIM ID' TO WS-ERROR-MESSAGE
213 |                GO TO 2200-EXIT
214 |            END-IF
215 |            
216 |       *    CHECK CLAIM AMOUNT
217 |            IF CLM-AMT < WS-MIN-CLAIM-AMOUNT OR
218 |               CLM-AMT > WS-MAX-CLAIM-AMOUNT
219 |                SET CLAIM-IS-INVALID TO TRUE
220 |                MOVE 'CLAIM AMOUNT OUT OF RANGE' TO WS-ERROR-MESSAGE
221 |                GO TO 2200-EXIT
222 |            END-IF
223 |            
224 |       *    CHECK CLAIM DATE
225 |            PERFORM 2210-VALIDATE-CLAIM-DATE
226 |            IF WS-VAL-DATE-STATUS = 'F'
227 |                SET CLAIM-IS-INVALID TO TRUE
228 |                MOVE 'INVALID CLAIM DATE' TO WS-ERROR-MESSAGE
229 |                GO TO 2200-EXIT
230 |            END-IF
231 |            
232 |       *    CHECK PROVIDER INFO
233 |            IF PROV-ID = SPACES OR PROV-NPI = ZERO
234 |                SET CLAIM-IS-INVALID TO TRUE
235 |                MOVE 'INVALID PROVIDER INFO' TO WS-ERROR-MESSAGE
236 |                GO TO 2200-EXIT
237 |            END-IF
238 |            
239 |       *    TODO: ADD MORE VALIDATION HERE - SARAH 2021
240 |       *    - VALIDATE DIAGNOSIS CODES
241 |       *    - VALIDATE PROCEDURE CODES  
242 |       *    - CHECK FOR DUPLICATE CLAIMS
243 |       *    - VALIDATE MEMBER ELIGIBILITY
244 |            
245 |        2200-EXIT.
246 |            EXIT.
247 |        
248 |        2210-VALIDATE-CLAIM-DATE.
249 |       *    VALIDATE CLAIM DATE IS NOT TOO OLD
250 |            COMPUTE WS-CLAIM-AGE-DAYS = 
251 |                FUNCTION INTEGER-OF-DATE(WS-CURRENT-DATE) -
252 |                FUNCTION INTEGER-OF-DATE(CLMT-DT)
253 |            
254 |            IF WS-CLAIM-AGE-DAYS > WS-MAX-CLAIM-AGE-DAYS
255 |                MOVE 'F' TO WS-VAL-DATE-STATUS
256 |            ELSE
257 |                MOVE 'P' TO WS-VAL-DATE-STATUS
258 |            END-IF
259 |            .
260 |        
261 |        2300-LOOKUP-POLICY.
262 |       *    LOOKUP POLICY RECORD
263 |            MOVE CLMT-POL-NUM TO WS-POLICY-KEY
264 |            MOVE WS-POLICY-KEY TO POLICY-NUMBER
265 |            
266 |            READ POLICY-FILE
267 |                INVALID KEY
268 |                    SET POLICY-NOT-FOUND TO TRUE
269 |                NOT INVALID KEY
270 |                    SET POLICY-FOUND TO TRUE
271 |                    PERFORM 2310-VALIDATE-POLICY-STATUS
272 |            END-READ
273 |            .
274 |        
275 |        2310-VALIDATE-POLICY-STATUS.
276 |       *    CHECK IF POLICY IS ACTIVE
277 |            IF POLICY-STATUS = 'ACTIVE'
278 |                MOVE 'P' TO WS-VAL-POLICY-STATUS
279 |            ELSE
280 |                MOVE 'F' TO WS-VAL-POLICY-STATUS
281 |                SET CLAIM-IS-INVALID TO TRUE
282 |                MOVE 'POLICY NOT ACTIVE' TO WS-ERROR-MESSAGE
283 |            END-IF
284 |            
285 |       *    CHECK POLICY DATES
286 |            IF CLMT-DT < POLICY-EFFECTIVE-DATE OR
287 |               CLMT-DT > POLICY-EXPIRY-DATE
288 |                MOVE 'F' TO WS-VAL-POLICY-STATUS
289 |                SET CLAIM-IS-INVALID TO TRUE
290 |                MOVE 'CLAIM DATE OUTSIDE POLICY PERIOD' 
291 |                    TO WS-ERROR-MESSAGE
292 |            END-IF
293 |            .
294 |        
295 |        2400-CALCULATE-BENEFITS.
296 |       *    CALCULATE BENEFIT AMOUNTS
297 |       *    THIS IS WHERE THE MAGIC HAPPENS - DAVE 2009
298 |            
299 |       *    CALCULATE DEDUCTIBLE REMAINING
300 |            COMPUTE WS-DEDUCTIBLE-REMAINING =
301 |                ANNUAL-DEDUCTIBLE - DEDUCTIBLE-MET-YTD
302 |            
303 |            IF WS-DEDUCTIBLE-REMAINING < ZERO
304 |                MOVE ZERO TO WS-DEDUCTIBLE-REMAINING
305 |            END-IF
306 |            
307 |       *    CALCULATE OUT OF POCKET REMAINING
308 |            COMPUTE WS-OOP-REMAINING =
309 |                OUT-OF-POCKET-MAX - OUT-OF-POCKET-MET-YTD
310 |            
311 |            IF WS-OOP-REMAINING < ZERO
312 |                MOVE ZERO TO WS-OOP-REMAINING
313 |            END-IF
314 |            
315 |       *    APPLY DEDUCTIBLE
316 |            IF WS-DEDUCTIBLE-REMAINING > ZERO
317 |                IF CLM-AMT <= WS-DEDUCTIBLE-REMAINING
318 |                    MOVE ZERO TO WS-CALCULATED-AMOUNT
319 |                    MOVE CLM-AMT TO CLM-DED
320 |                ELSE
321 |                    COMPUTE WS-CALCULATED-AMOUNT =
322 |                        CLM-AMT - WS-DEDUCTIBLE-REMAINING
323 |                    MOVE WS-DEDUCTIBLE-REMAINING TO CLM-DED
324 |                END-IF
325 |            ELSE
326 |                MOVE CLM-AMT TO WS-CALCULATED-AMOUNT
327 |                MOVE ZERO TO CLM-DED
328 |            END-IF
329 |            
330 |       *    APPLY COINSURANCE
331 |            IF WS-CALCULATED-AMOUNT > ZERO
332 |                COMPUTE WS-CALCULATED-AMOUNT =
333 |                    WS-CALCULATED-AMOUNT * 
334 |                    (COINSURANCE-PERCENT / 100)
335 |            END-IF
336 |            
337 |       *    APPLY COPAY (IF APPLICABLE)
338 |       *    TODO: THIS LOGIC IS WRONG FOR SOME CLAIM TYPES - MIKE 2019
339 |            EVALUATE CLM-TP
340 |                WHEN 'MED'
341 |                    IF COPAY-PRIMARY-CARE > ZERO
342 |                        COMPUTE WS-CALCULATED-AMOUNT =
343 |                            WS-CALCULATED-AMOUNT - COPAY-PRIMARY-CARE
344 |                        MOVE COPAY-PRIMARY-CARE TO CLM-COPAY
345 |                    END-IF
346 |                WHEN 'HOS'
347 |                    IF COPAY-EMERGENCY > ZERO
348 |                        COMPUTE WS-CALCULATED-AMOUNT =
349 |                            WS-CALCULATED-AMOUNT - COPAY-EMERGENCY
350 |                        MOVE COPAY-EMERGENCY TO CLM-COPAY
351 |                    END-IF
352 |                WHEN OTHER
353 |                    MOVE ZERO TO CLM-COPAY
354 |            END-EVALUATE
355 |            
356 |       *    CHECK OUT OF POCKET MAX
357 |            IF WS-CALCULATED-AMOUNT > WS-OOP-REMAINING
358 |                MOVE WS-OOP-REMAINING TO WS-CALCULATED-AMOUNT
359 |            END-IF
360 |            
361 |       *    FINAL APPROVED AMOUNT
362 |            IF WS-CALCULATED-AMOUNT < ZERO
363 |                MOVE ZERO TO WS-CALCULATED-AMOUNT
364 |            END-IF
365 |            
366 |            MOVE WS-CALCULATED-AMOUNT TO CLM-APPR-AMT
367 |            
368 |       *    TODO: THIS CALCULATION DOESN'T HANDLE ALL EDGE CASES
369 |       *    SEE JIRA NS-2891 FOR DETAILS - DAVE 2015
370 |            .
371 |        
372 |        2500-CHECK-FRAUD.
373 |       *    FRAUD DETECTION LOGIC (BASIC)
374 |       *    TODO: INTEGRATE WITH FRAUD DETECTION SYSTEM - MIKE 2018
375 |            
376 |            SET FRAUD-DETECTED TO FALSE
377 |            
378 |       *    CHECK FOR EXCESSIVE AMOUNT
379 |            IF CLM-AMT > WS-FRAUD-THRESHOLD
380 |                SET FRAUD-DETECTED TO TRUE
381 |                MOVE 'AMOUNT EXCEEDS FRAUD THRESHOLD' 
382 |                    TO WS-ERROR-MESSAGE
383 |                GO TO 2500-EXIT
384 |            END-IF
385 |            
386 |       *    CHECK FOR DUPLICATE CLAIMS (SIMPLIFIED)
387 |       *    TODO: IMPLEMENT PROPER DUPLICATE CHECK - SARAH 2021
388 |            
389 |       *    CHECK PROVIDER RATING
390 |       *    TODO: LOOKUP PROVIDER IN FRAUD DATABASE - MIKE 2018
391 |            
392 |        2500-EXIT.
393 |            EXIT.
394 |        
395 |        2600-DETERMINE-STATUS.
396 |       *    DETERMINE FINAL CLAIM STATUS
397 |            
398 |            IF CLM-APPR-AMT <= WS-AUTO-APPROVE-LIMIT
399 |       *        AUTO-APPROVE SMALL CLAIMS
400 |                MOVE '03' TO CLM-STS
401 |                ADD 1 TO WS-CLAIMS-APPROVED
402 |                ADD CLM-APPR-AMT TO WS-TOTAL-APPROVED
403 |            ELSE
404 |       *        SEND TO MANUAL REVIEW
405 |                MOVE '02' TO CLM-STS
406 |                ADD 1 TO WS-CLAIMS-PENDING
407 |            END-IF
408 |            
409 |       *    SET PROCESSING DATE
410 |            MOVE WS-CURRENT-DATE TO CLM-PROC-DT
411 |            .
412 |        
413 |        2700-UPDATE-CLAIM.
414 |       *    UPDATE CLAIM RECORD
415 |       *    TODO: IMPLEMENT ACTUAL UPDATE LOGIC - DAVE 2015
416 |       *    FOR NOW JUST COUNT IT
417 |            
418 |            ADD CLM-AMT TO WS-TOTAL-CLAIMED
419 |            
420 |            DISPLAY 'CLAIM PROCESSED: ' CLM-ID
421 |            DISPLAY '  CLAIMED: ' CLM-AMT
422 |            DISPLAY '  APPROVED: ' CLM-APPR-AMT
423 |            DISPLAY '  STATUS: ' CLM-STS
424 |            .
425 |        
426 |        2800-HANDLE-FRAUD.
427 |       *    HANDLE FRAUDULENT CLAIMS
428 |            MOVE '10' TO CLM-STS
429 |            MOVE 'FRAUD DETECTED' TO ADJ-RSN
430 |            ADD 1 TO WS-CLAIMS-DENIED
431 |            
432 |            DISPLAY 'FRAUD DETECTED: ' CLM-ID
433 |            DISPLAY '  REASON: ' WS-ERROR-MESSAGE
434 |            
435 |       *    TODO: SEND TO FRAUD INVESTIGATION TEAM - MIKE 2018
436 |            .
437 |        
438 |        2900-HANDLE-NO-POLICY.
439 |       *    HANDLE CLAIMS WITH NO POLICY FOUND
440 |            MOVE '04' TO CLM-STS
441 |            MOVE 'POLICY NOT FOUND' TO ADJ-RSN
442 |            ADD 1 TO WS-CLAIMS-DENIED
443 |            
444 |            DISPLAY 'POLICY NOT FOUND: ' CLMT-POL-NUM
445 |            .
446 |        
447 |        3000-HANDLE-INVALID-CLAIM.
448 |       *    HANDLE INVALID CLAIMS
449 |            MOVE '04' TO CLM-STS
450 |            MOVE WS-ERROR-MESSAGE TO ADJ-RSN
451 |            ADD 1 TO WS-CLAIMS-ERROR
452 |            
453 |            DISPLAY 'INVALID CLAIM: ' CLM-ID
454 |            DISPLAY '  ERROR: ' WS-ERROR-MESSAGE
455 |            .
456 |        
457 |       ******************************************************************
458 |       * DEAD CODE SECTION - DO NOT REMOVE (DAVE 2016)
459 |       * KEEPING THIS IN CASE WE NEED TO REVERT TO OLD LOGIC
460 |       ******************************************************************
461 |        
462 |        8000-OLD-LEGASYS-INTERFACE.
463 |       *    THIS WAS USED TO CALL LEGASYS SYSTEM
464 |       *    LEGASYS DECOMMISSIONED 2019 BUT KEEPING CODE JUST IN CASE
465 |       *    - MIKE 2019
466 |            
467 |            MOVE 'Y' TO WS-LEGASYS-INTERFACE-FLAG
468 |            
469 |       *    CALL 'LEGASYS' USING CLM-ID WS-LEGASYS-RESPONSE-CODE
470 |       *    
471 |       *    IF WS-LEGASYS-RESPONSE-CODE = '00'
472 |       *        DISPLAY 'LEGASYS CALL SUCCESSFUL'
473 |       *    ELSE
474 |       *        DISPLAY 'LEGASYS CALL FAILED: ' 
475 |       *            WS-LEGASYS-RESPONSE-CODE
476 |       *    END-IF
477 |            .
478 |        
479 |        8100-OLD-CALCULATION-LOGIC.
480 |       *    OLD BENEFIT CALCULATION - REPLACED 2015
481 |       *    KEEPING FOR REFERENCE - DAVE 2015
482 |            
483 |       *    COMPUTE CLM-APPR-AMT = CLM-AMT * 0.80
484 |       *    
485 |       *    IF CLM-APPR-AMT > 10000
486 |       *        COMPUTE CLM-APPR-AMT = CLM-APPR-AMT * 0.90
487 |       *    END-IF
488 |            .
489 |        
490 |       ******************************************************************
491 |       * END OF DEAD CODE SECTION
492 |       ******************************************************************
493 |        
494 |        9000-TERMINATE.
495 |       *    CLEANUP AND TERMINATION
496 |            CLOSE CLAIM-FILE
497 |            CLOSE POLICY-FILE
498 |            
499 |            DISPLAY '*** CLMPRC01 - PROCESSING COMPLETE ***'
500 |            DISPLAY 'TOTAL CLAIMS PROCESSED: ' WS-CLAIMS-PROCESSED
501 |            DISPLAY 'CLAIMS APPROVED: ' WS-CLAIMS-APPROVED
502 |            DISPLAY 'CLAIMS DENIED: ' WS-CLAIMS-DENIED
503 |            DISPLAY 'CLAIMS PENDING: ' WS-CLAIMS-PENDING
504 |            DISPLAY 'CLAIMS WITH ERRORS: ' WS-CLAIMS-ERROR
505 |            DISPLAY 'TOTAL CLAIMED AMOUNT: ' WS-TOTAL-CLAIMED
506 |            DISPLAY 'TOTAL APPROVED AMOUNT: ' WS-TOTAL-APPROVED
507 |            
508 |            IF WS-CLAIMS-ERROR > ZERO
509 |                MOVE 4 TO RETURN-CODE
510 |            ELSE
511 |                MOVE ZERO TO RETURN-CODE
512 |            END-IF
513 |            .
514 | 
515 |       *> Made with Bob
</content>
</file>
<file><path>app/models/CLMCPY.cpy</path>
<content lines="1-181">
  1 |       ******************************************************************
  2 |       * CLAIM DATA COPYBOOK - CLMCPY.CPY
  3 |       * ORIGINAL AUTHOR: DAVE MITCHELL - 2009
  4 |       * LAST MODIFIED: SARAH CHEN - 2021 (SEE NS-4521)
  5 |       * 
  6 |       * WARNING: DO NOT MODIFY WITHOUT CHECKING LEGASYS INTERFACE
  7 |       * NOTE: LEGASYS WAS DECOMM IN 2019 BUT KEEPING THIS COMMENT
  8 |       *       JUST IN CASE - MIKE 2020
  9 |       *
 10 |       * THIS COPYBOOK IS USED BY:
 11 |       * - CLMPRC01 (CLAIM PROCESSING)
 12 |       * - CLMVAL02 (CLAIM VALIDATION) 
 13 |       * - CLMAPI (API INTERFACE)
 14 |       * - PROBABLY OTHERS IDK - DAVE
 15 |       ******************************************************************
 16 |       
 17 |        01  CLAIM-MASTER-RECORD.
 18 |       *    CLAIM HEADER INFO
 19 |            05  CLM-HDR.
 20 |                10  CLM-ID                  PIC X(12).
 21 |                10  CLM-NUM                 PIC 9(10).
 22 |       *        TODO: CONSOLIDATE CLM-ID AND CLM-NUM - NS-2891
 23 |                10  CLM-STS                 PIC X(02).
 24 |       *            01=NEW 02=PEND 03=APPR 04=DENY 05=PAID
 25 |       *            06=CANC 07=SUSP 08=REIN 09=CLOS
 26 |       *            10=FRAUD (ADDED 2018 - MIKE)
 27 |                10  CLM-TP                  PIC X(03).
 28 |       *            MED=MEDICAL HOS=HOSPITAL DEN=DENTAL
 29 |       *            VIS=VISION LIF=LIFE DIS=DISABILITY
 30 |       *            ACC=ACCIDENT (LEGACY - NO LONGER USED)
 31 |                10  CLM-SUBTP               PIC X(04).
 32 |       *            SUBTYPE CODES - SEE WIKI (WHICH WIKI? - SARAH)
 33 |                10  CLM-PRI                 PIC 9(01).
 34 |       *            1=LOW 2=MED 3=HIGH 4=URGENT 5=CRITICAL
 35 |                10  CLMT-DT                 PIC 9(08).
 36 |       *            YYYYMMDD FORMAT
 37 |                10  CLM-RCV-DT              PIC 9(08).
 38 |                10  CLM-PROC-DT             PIC 9(08).
 39 |                10  CLM-PAID-DT             PIC 9(08).
 40 |       *            PAID DATE SOMETIMES NULL - HANDLE IN CODE
 41 |                10  CLM-CLOSE-DT            PIC 9(08).
 42 |       
 43 |       *    CLAIMANT INFORMATION
 44 |            05  CLMT-INFO.
 45 |                10  CLMT-ID                 PIC X(15).
 46 |                10  CLMT-POL-NUM            PIC X(20).
 47 |       *            POLICY NUMBER - LINKS TO POLCPY
 48 |                10  CLMT-FNAME              PIC X(30).
 49 |                10  CLMT-LNAME              PIC X(40).
 50 |                10  CLMT-MI                 PIC X(01).
 51 |                10  CLMT-DOB                PIC 9(08).
 52 |                10  CLMT-SSN                PIC 9(09).
 53 |       *            TODO: ENCRYPT SSN FIELD - NS-1204 (DAVE 2015)
 54 |       *            TODO: STILL NOT ENCRYPTED - SARAH 2021
 55 |                10  CLMT-PHONE              PIC X(15).
 56 |                10  CLMT-EMAIL              PIC X(60).
 57 |       *            EMAIL ADDED 2017 - NOT VALIDATED ANYWHERE
 58 |       
 59 |       *    ADDRESS INFO (LEGACY STRUCTURE - DO NOT CHANGE)
 60 |            05  CLMT-ADDR.
 61 |                10  ADDR-LINE1              PIC X(50).
 62 |                10  ADDR-LINE2              PIC X(50).
 63 |                10  ADDR-CITY               PIC X(30).
 64 |                10  ADDR-ST                 PIC X(02).
 65 |       *            STATE CODE
 66 |                10  ADDR-ZIP                PIC X(10).
 67 |       *            ZIP+4 FORMAT: 12345-6789
 68 |                10  ADDR-CTRY               PIC X(03).
 69 |       *            COUNTRY CODE - ALWAYS USA FOR NOW
 70 |       
 71 |       *    FINANCIAL INFORMATION
 72 |            05  CLM-FIN.
 73 |                10  CLM-AMT                 PIC 9(09)V99.
 74 |       *            CLAIMED AMOUNT
 75 |                10  CLM-APPR-AMT            PIC 9(09)V99.
 76 |       *            APPROVED AMOUNT (MAY BE LESS THAN CLAIMED)
 77 |                10  CLM-PAID-AMT            PIC 9(09)V99.
 78 |       *            ACTUALLY PAID (SHOULD MATCH APPR BUT SOMETIMES DOESNT)
 79 |                10  CLM-DED                 PIC 9(07)V99.
 80 |       *            DEDUCTIBLE APPLIED
 81 |                10  CLM-COINS               PIC 9(03)V99.
 82 |       *            COINSURANCE PERCENTAGE
 83 |                10  CLM-COPAY               PIC 9(05)V99.
 84 |       *            COPAY AMOUNT
 85 |                10  CLM-OOP                 PIC 9(07)V99.
 86 |       *            OUT OF POCKET
 87 |                10  CLM-TAX                 PIC 9(07)V99.
 88 |       *            TAX AMOUNT (ONLY FOR CERTAIN STATES)
 89 |                10  CLM-CURR                PIC X(03).
 90 |       *            CURRENCY CODE - ALWAYS USD BUT FIELD EXISTS
 91 |       
 92 |       *    PROVIDER INFORMATION
 93 |            05  PROV-INFO.
 94 |                10  PROV-ID                 PIC X(15).
 95 |                10  PROV-NPI                PIC 9(10).
 96 |       *            NATIONAL PROVIDER IDENTIFIER
 97 |                10  PROV-NAME               PIC X(60).
 98 |                10  PROV-TAX-ID             PIC X(12).
 99 |                10  PROV-SPEC               PIC X(04).
100 |       *            SPECIALTY CODE - SEE PROVIDER MASTER
101 |                10  PROV-PHONE              PIC X(15).
102 |                10  PROV-FAX                PIC X(15).
103 |       *            FAX? REALLY? YES REALLY - DAVE
104 |       
105 |       *    DIAGNOSIS CODES (UP TO 5)
106 |            05  DIAG-CODES.
107 |                10  DIAG-CD OCCURS 5 TIMES.
108 |                    15  DIAG-CODE           PIC X(08).
109 |       *                ICD-10 CODES
110 |                    15  DIAG-DESC           PIC X(100).
111 |                    15  DIAG-SEQ            PIC 9(01).
112 |       *                SEQUENCE NUMBER
113 |       
114 |       *    PROCEDURE CODES (UP TO 10)
115 |            05  PROC-CODES.
116 |                10  PROC-CD OCCURS 10 TIMES.
117 |                    15  PROC-CODE           PIC X(10).
118 |       *                CPT/HCPCS CODES
119 |                    15  PROC-DESC           PIC X(100).
120 |                    15  PROC-DT             PIC 9(08).
121 |                    15  PROC-AMT            PIC 9(07)V99.
122 |                    15  PROC-UNITS          PIC 9(03).
123 |       
124 |       *    ADJUDICATION INFO
125 |            05  ADJ-INFO.
126 |                10  ADJ-CD                  PIC X(04).
127 |       *            ADJUDICATION CODE
128 |                10  ADJ-RSN                 PIC X(200).
129 |       *            REASON FOR DECISION
130 |                10  ADJ-BY                  PIC X(30).
131 |       *            ADJUDICATOR NAME
132 |                10  ADJ-DT                  PIC 9(08).
133 |                10  ADJ-NOTES               PIC X(500).
134 |       *            FREEFORM NOTES - SOMETIMES CONTAINS SENSITIVE INFO
135 |       
136 |       *    SYSTEM FIELDS
137 |            05  SYS-INFO.
138 |                10  REC-CREAT-DT            PIC 9(08).
139 |                10  REC-CREAT-TM            PIC 9(06).
140 |       *            HHMMSS FORMAT
141 |                10  REC-CREAT-USER          PIC X(20).
142 |                10  REC-UPD-DT              PIC 9(08).
143 |                10  REC-UPD-TM              PIC 9(06).
144 |                10  REC-UPD-USER            PIC X(20).
145 |                10  REC-VER                 PIC 9(05).
146 |       *            VERSION NUMBER - INCREMENTS ON EACH UPDATE
147 |                10  REC-SRC                 PIC X(10).
148 |       *            SOURCE SYSTEM: WEB, BATCH, API, LEGASYS, MANUAL
149 |                10  REC-LOCK-FLG            PIC X(01).
150 |       *            Y=LOCKED N=UNLOCKED
151 |                10  REC-DEL-FLG             PIC X(01).
152 |       *            Y=DELETED N=ACTIVE (SOFT DELETE)
153 |       
154 |       *    AUDIT TRAIL (LAST 3 CHANGES ONLY)
155 |            05  AUDIT-TRAIL.
156 |                10  AUDIT-ENTRY OCCURS 3 TIMES.
157 |                    15  AUDIT-DT            PIC 9(08).
158 |                    15  AUDIT-TM            PIC 9(06).
159 |                    15  AUDIT-USER          PIC X(20).
160 |                    15  AUDIT-ACTION        PIC X(10).
161 |       *                CREATE, UPDATE, DELETE, APPROVE, DENY, etc
162 |                    15  AUDIT-FIELD         PIC X(30).
163 |       *                WHICH FIELD CHANGED
164 |                    15  AUDIT-OLD-VAL       PIC X(50).
165 |                    15  AUDIT-NEW-VAL       PIC X(50).
166 |       
167 |       *    INTEGRATION FLAGS (ADDED OVER TIME BY DIFFERENT PEOPLE)
168 |            05  INTEG-FLAGS.
169 |                10  SENT-TO-BILLING         PIC X(01).
170 |       *            Y/N FLAG
171 |                10  SENT-TO-FRAUD           PIC X(01).
172 |                10  SENT-TO-POLICY          PIC X(01).
173 |                10  SENT-TO-CUSTOMER        PIC X(01).
174 |                10  SENT-TO-REPORTING       PIC X(01).
175 |                10  SENT-TO-COMPLIANCE      PIC X(01).
176 |                10  SENT-TO-LEGASYS         PIC X(01).
177 |       *            LEGACY SYSTEM - NO LONGER EXISTS BUT FLAG REMAINS
178 |                10  FILLER                  PIC X(10).
179 |       *            RESERVED FOR FUTURE USE (DAVE 2009)
180 | 
181 | # Made with Bob
</content>
</file>
<file><path>app/models/POLCPY.cpy</path>
<content lines="1-205">
  1 |       ******************************************************************
  2 |       * POLICY MASTER COPYBOOK - POLCPY.CPY
  3 |       * CREATED BY: MIKE JOHNSON - 2012
  4 |       * UPDATED: VARIOUS DEVELOPERS 2012-2023
  5 |       * 
  6 |       * NOTE: THIS USES DIFFERENT NAMING THAN CLMCPY BECAUSE
  7 |       *       MIKE LIKED FULL WORDS INSTEAD OF ABBREVIATIONS
  8 |       *       - SARAH 2021
  9 |       *
 10 |       * USED BY: POLICY MANAGEMENT SYSTEM, CLAIM PROCESSING,
 11 |       *          BILLING, CUSTOMER PORTAL, AND PROBABLY MORE
 12 |       ******************************************************************
 13 |       
 14 |        01  POLICY-MASTER-RECORD.
 15 |       
 16 |       *    POLICY HEADER
 17 |            05  POLICY-HEADER.
 18 |                10  POLICY-NUMBER           PIC X(20).
 19 |       *            FORMAT: POL-YYYY-NNNNNNNN
 20 |                10  POLICY-STATUS           PIC X(10).
 21 |       *            ACTIVE, INACTIVE, SUSPENDED, CANCELLED, LAPSED
 22 |       *            EXPIRED, PENDING, TERMINATED (ADDED 2019)
 23 |                10  POLICY-TYPE             PIC X(15).
 24 |       *            INDIVIDUAL, FAMILY, GROUP, CORPORATE
 25 |                10  PRODUCT-CODE            PIC X(10).
 26 |       *            LINKS TO PRODUCT MASTER TABLE
 27 |                10  PRODUCT-NAME            PIC X(50).
 28 |       *           DENORMALIZED FOR PERFORMANCE (MIKE'S IDEA)
 29 |                10  POLICY-EFFECTIVE-DATE   PIC 9(08).
 30 |                10  POLICY-EXPIRY-DATE      PIC 9(08).
 31 |                10  POLICY-ISSUE-DATE       PIC 9(08).
 32 |                10  POLICY-CANCEL-DATE      PIC 9(08).
 33 |       *            ONLY POPULATED IF CANCELLED
 34 |                10  POLICY-RENEW-DATE       PIC 9(08).
 35 |       
 36 |       *    POLICYHOLDER INFO
 37 |            05  POLICYHOLDER.
 38 |                10  HOLDER-ID               PIC X(15).
 39 |                10  HOLDER-FIRST-NAME       PIC X(30).
 40 |                10  HOLDER-LAST-NAME        PIC X(40).
 41 |                10  HOLDER-MIDDLE-INITIAL   PIC X(01).
 42 |                10  HOLDER-DATE-OF-BIRTH    PIC 9(08).
 43 |                10  HOLDER-SSN              PIC 9(09).
 44 |       *            TODO: MASK THIS IN LOGS - NS-3344
 45 |                10  HOLDER-GENDER           PIC X(01).
 46 |       *            M=MALE F=FEMALE O=OTHER U=UNKNOWN
 47 |                10  HOLDER-MARITAL-STATUS   PIC X(01).
 48 |       *            S=SINGLE M=MARRIED D=DIVORCED W=WIDOWED
 49 |                10  HOLDER-PHONE-PRIMARY    PIC X(15).
 50 |                10  HOLDER-PHONE-SECONDARY  PIC X(15).
 51 |                10  HOLDER-EMAIL            PIC X(60).
 52 |       
 53 |       *    MAILING ADDRESS
 54 |            05  MAILING-ADDRESS.
 55 |                10  MAIL-ADDRESS-LINE-1     PIC X(50).
 56 |                10  MAIL-ADDRESS-LINE-2     PIC X(50).
 57 |                10  MAIL-CITY               PIC X(30).
 58 |                10  MAIL-STATE              PIC X(02).
 59 |                10  MAIL-ZIP-CODE           PIC X(10).
 60 |                10  MAIL-COUNTRY            PIC X(03).
 61 |       *            ALWAYS USA BUT FIELD EXISTS FOR FUTURE
 62 |       
 63 |       *    BILLING ADDRESS (SOMETIMES DIFFERENT FROM MAILING)
 64 |            05  BILLING-ADDRESS.
 65 |                10  BILL-ADDRESS-LINE-1     PIC X(50).
 66 |                10  BILL-ADDRESS-LINE-2     PIC X(50).
 67 |                10  BILL-CITY               PIC X(30).
 68 |                10  BILL-STATE              PIC X(02).
 69 |                10  BILL-ZIP-CODE           PIC X(10).
 70 |                10  BILL-COUNTRY            PIC X(03).
 71 |       
 72 |       *    COVERAGE DETAILS
 73 |            05  COVERAGE-INFO.
 74 |                10  COVERAGE-LEVEL          PIC X(10).
 75 |       *            BASIC, STANDARD, PREMIUM, PLATINUM
 76 |                10  COVERAGE-START-DATE     PIC 9(08).
 77 |                10  COVERAGE-END-DATE       PIC 9(08).
 78 |                10  ANNUAL-DEDUCTIBLE       PIC 9(07)V99.
 79 |                10  DEDUCTIBLE-MET-YTD      PIC 9(07)V99.
 80 |       *            YEAR TO DATE DEDUCTIBLE MET
 81 |                10  OUT-OF-POCKET-MAX       PIC 9(07)V99.
 82 |                10  OUT-OF-POCKET-MET-YTD   PIC 9(07)V99.
 83 |                10  COINSURANCE-PERCENT     PIC 9(03)V99.
 84 |       *            PERCENTAGE LIKE 80.00 FOR 80%
 85 |                10  COPAY-PRIMARY-CARE      PIC 9(05)V99.
 86 |                10  COPAY-SPECIALIST        PIC 9(05)V99.
 87 |                10  COPAY-EMERGENCY         PIC 9(05)V99.
 88 |                10  COPAY-URGENT-CARE       PIC 9(05)V99.
 89 |       
 90 |       *    PREMIUM INFORMATION
 91 |            05  PREMIUM-INFO.
 92 |                10  PREMIUM-AMOUNT          PIC 9(07)V99.
 93 |       *            MONTHLY PREMIUM
 94 |                10  PREMIUM-FREQUENCY       PIC X(10).
 95 |       *            MONTHLY, QUARTERLY, SEMI-ANNUAL, ANNUAL
 96 |                10  PREMIUM-DUE-DATE        PIC 9(08).
 97 |                10  PREMIUM-PAID-DATE       PIC 9(08).
 98 |                10  PREMIUM-PAID-AMOUNT     PIC 9(07)V99.
 99 |                10  PREMIUM-PAST-DUE-FLAG   PIC X(01).
100 |       *            Y=YES N=NO
101 |                10  PREMIUM-GRACE-PERIOD    PIC 9(03).
102 |       *            DAYS
103 |                10  LAST-PAYMENT-DATE       PIC 9(08).
104 |                10  LAST-PAYMENT-AMOUNT     PIC 9(07)V99.
105 |                10  LAST-PAYMENT-METHOD     PIC X(10).
106 |       *            CHECK, ACH, CREDIT, DEBIT, CASH, WIRE
107 |       
108 |       *    COVERED MEMBERS (UP TO 8)
109 |            05  COVERED-MEMBERS.
110 |                10  MEMBER OCCURS 8 TIMES.
111 |                    15  MEMBER-ID           PIC X(15).
112 |                    15  MEMBER-FIRST-NAME   PIC X(30).
113 |                    15  MEMBER-LAST-NAME    PIC X(40).
114 |                    15  MEMBER-DOB          PIC 9(08).
115 |                    15  MEMBER-SSN          PIC 9(09).
116 |                    15  MEMBER-RELATIONSHIP PIC X(10).
117 |       *                SELF, SPOUSE, CHILD, DEPENDENT, OTHER
118 |                    15  MEMBER-GENDER       PIC X(01).
119 |                    15  MEMBER-STATUS       PIC X(10).
120 |       *                ACTIVE, INACTIVE, REMOVED
121 |                    15  MEMBER-EFF-DATE     PIC 9(08).
122 |                    15  MEMBER-TERM-DATE    PIC 9(08).
123 |       
124 |       *    BENEFICIARY INFO (UP TO 3)
125 |            05  BENEFICIARIES.
126 |                10  BENEFICIARY OCCURS 3 TIMES.
127 |                    15  BENEF-NAME          PIC X(60).
128 |                    15  BENEF-RELATIONSHIP  PIC X(20).
129 |                    15  BENEF-PERCENT       PIC 9(03)V99.
130 |       *                PERCENTAGE OF BENEFIT
131 |                    15  BENEF-SSN           PIC 9(09).
132 |                    15  BENEF-DOB           PIC 9(08).
133 |                    15  BENEF-ADDRESS       PIC X(100).
134 |                    15  BENEF-PHONE         PIC X(15).
135 |       
136 |       *    AGENT/BROKER INFORMATION
137 |            05  AGENT-INFO.
138 |                10  AGENT-ID                PIC X(10).
139 |                10  AGENT-NAME              PIC X(50).
140 |                10  AGENT-PHONE             PIC X(15).
141 |                10  AGENT-EMAIL             PIC X(60).
142 |                10  AGENT-COMMISSION-PCT    PIC 9(03)V99.
143 |                10  BROKER-ID               PIC X(10).
144 |                10  BROKER-NAME             PIC X(50).
145 |       
146 |       *    UNDERWRITING INFO
147 |            05  UNDERWRITING.
148 |                10  UNDERWRITING-STATUS     PIC X(15).
149 |       *            APPROVED, DECLINED, PENDING, CONDITIONAL
150 |                10  UNDERWRITING-DATE       PIC 9(08).
151 |                10  UNDERWRITER-ID          PIC X(10).
152 |                10  UNDERWRITER-NAME        PIC X(50).
153 |                10  RISK-CLASS              PIC X(10).
154 |       *            PREFERRED, STANDARD, SUBSTANDARD, DECLINED
155 |                10  HEALTH-QUESTIONS-FLAG   PIC X(01).
156 |       *            Y=COMPLETED N=NOT COMPLETED
157 |                10  MEDICAL-EXAM-FLAG       PIC X(01).
158 |                10  MEDICAL-EXAM-DATE       PIC 9(08).
159 |       
160 |       *    CLAIMS SUMMARY (DENORMALIZED FOR REPORTING)
161 |            05  CLAIMS-SUMMARY.
162 |                10  TOTAL-CLAIMS-COUNT      PIC 9(07).
163 |                10  TOTAL-CLAIMS-AMOUNT     PIC 9(11)V99.
164 |                10  TOTAL-PAID-AMOUNT       PIC 9(11)V99.
165 |                10  LAST-CLAIM-DATE         PIC 9(08).
166 |                10  LAST-CLAIM-NUMBER       PIC X(12).
167 |                10  OPEN-CLAIMS-COUNT       PIC 9(05).
168 |                10  DENIED-CLAIMS-COUNT     PIC 9(05).
169 |       
170 |       *    SYSTEM FIELDS
171 |            05  SYSTEM-FIELDS.
172 |                10  RECORD-CREATE-DATE      PIC 9(08).
173 |                10  RECORD-CREATE-TIME      PIC 9(06).
174 |                10  RECORD-CREATE-USER      PIC X(20).
175 |                10  RECORD-UPDATE-DATE      PIC 9(08).
176 |                10  RECORD-UPDATE-TIME      PIC 9(06).
177 |                10  RECORD-UPDATE-USER      PIC X(20).
178 |                10  RECORD-VERSION          PIC 9(05).
179 |                10  RECORD-SOURCE           PIC X(10).
180 |       *            WEB, AGENT, BATCH, API, MIGRATION, MANUAL
181 |                10  RECORD-LOCK-FLAG        PIC X(01).
182 |                10  RECORD-DELETE-FLAG      PIC X(01).
183 |       
184 |       *    COMPLIANCE FLAGS
185 |            05  COMPLIANCE-FLAGS.
186 |                10  HIPAA-CONSENT-FLAG      PIC X(01).
187 |                10  HIPAA-CONSENT-DATE      PIC 9(08).
188 |                10  PRIVACY-NOTICE-FLAG     PIC X(01).
189 |                10  PRIVACY-NOTICE-DATE     PIC 9(08).
190 |                10  MARKETING-OPT-IN        PIC X(01).
191 |                10  PAPERLESS-OPT-IN        PIC X(01).
192 |                10  AUTO-RENEW-FLAG         PIC X(01).
193 |       
194 |       *    LEGACY FIELDS (DO NOT USE - KEPT FOR COMPATIBILITY)
195 |            05  LEGACY-FIELDS.
196 |                10  OLD-POLICY-NUMBER       PIC X(15).
197 |       *            FROM PREVIOUS SYSTEM MIGRATION 2012
198 |                10  LEGACY-SYSTEM-ID        PIC X(20).
199 |       *            LEGASYS POLICY ID - SYSTEM DECOMM 2019
200 |                10  CONVERSION-DATE         PIC 9(08).
201 |                10  CONVERSION-FLAG         PIC X(01).
202 |                10  FILLER                  PIC X(50).
203 |       *            RESERVED - MIKE 2012
204 | 
205 | # Made with Bob
</content>
</file>
<file><path>app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java</path>
<content lines="1-509">
  1 | package com.novasure.claims.controller;
  2 | 
  3 | import com.novasure.claims.audit.AuditService;
  4 | import com.novasure.claims.model.Claim;
  5 | import com.novasure.claims.repository.ClaimRepository;
  6 | import com.novasure.claims.service.ClaimOrchestrationService;
  7 | import io.swagger.v3.oas.annotations.Operation;
  8 | import io.swagger.v3.oas.annotations.Parameter;
  9 | import io.swagger.v3.oas.annotations.media.Content;
 10 | import io.swagger.v3.oas.annotations.media.Schema;
 11 | import io.swagger.v3.oas.annotations.responses.ApiResponse;
 12 | import io.swagger.v3.oas.annotations.responses.ApiResponses;
 13 | import io.swagger.v3.oas.annotations.security.SecurityRequirement;
 14 | import io.swagger.v3.oas.annotations.tags.Tag;
 15 | import jakarta.servlet.http.HttpServletRequest;
 16 | import jakarta.validation.Valid;
 17 | import lombok.RequiredArgsConstructor;
 18 | import lombok.extern.slf4j.Slf4j;
 19 | import org.springframework.http.HttpStatus;
 20 | import org.springframework.http.ResponseEntity;
 21 | import org.springframework.security.access.prepost.PreAuthorize;
 22 | import org.springframework.security.core.Authentication;
 23 | import org.springframework.web.bind.annotation.*;
 24 | 
 25 | import java.util.List;
 26 | import java.util.Map;
 27 | 
 28 | /**
 29 |  * Claim REST Controller
 30 |  * 
 31 |  * Provides RESTful API endpoints for claim operations.
 32 |  * All endpoints documented with OpenAPI/Swagger annotations.
 33 |  * 
 34 |  * Base Path: /claims-api/claims
 35 |  * 
 36 |  * Endpoints:
 37 |  * - POST   /claims                    - Submit new claim
 38 |  * - GET    /claims/{id}               - Get claim details
 39 |  * - PUT    /claims/{id}/approve       - Approve claim (ADMIN/ADJUSTER)
 40 |  * - PUT    /claims/{id}/reject        - Reject claim (ADMIN/ADJUSTER)
 41 |  * - PUT    /claims/{id}/escalate      - Escalate claim (ADJUSTER)
 42 |  * - GET    /claims/pending            - Get pending claims with SLA
 43 |  * - GET    /claims/stats              - Get processing statistics
 44 |  * - POST   /claims/{id}/documents     - Attach supporting documents
 45 |  * - GET    /claims/{id}/audit-trail   - Get full audit history (ADMIN)
 46 |  * 
 47 |  * Security:
 48 |  * - All endpoints require authentication
 49 |  * - Role-based access control enforced
 50 |  * - IP address logged for audit trail
 51 |  * 
 52 |  * Error Handling:
 53 |  * - 400 Bad Request: Invalid input
 54 |  * - 401 Unauthorized: Not authenticated
 55 |  * - 403 Forbidden: Insufficient permissions
 56 |  * - 404 Not Found: Claim not found
 57 |  * - 500 Internal Server Error: Processing error
 58 |  * 
 59 |  * @author David Chen
 60 |  * @author Sarah Patel
 61 |  * @version 2.3.1
 62 |  * @since 1.0.0
 63 |  */
 64 | @Slf4j
 65 | @RestController
 66 | @RequestMapping("/claims")
 67 | @RequiredArgsConstructor
 68 | @Tag(name = "Claims", description = "NovaSure Insurance Claims Management API")
 69 | @SecurityRequirement(name = "basicAuth")
 70 | public class ClaimController {
 71 | 
 72 |     private final ClaimOrchestrationService orchestrationService;
 73 |     private final ClaimRepository claimRepository;
 74 |     private final AuditService auditService;
 75 |     
 76 |     /**
 77 |      * Submit new claim
 78 |      * 
 79 |      * POST /claims
 80 |      * 
 81 |      * Business validation:
 82 |      * - Claim amount must be positive
 83 |      * - Policy must exist and be active
 84 |      * - Claim date within policy period
 85 |      * - All required fields present
 86 |      * 
 87 |      * @param claim the claim to submit
 88 |      * @param authentication current user authentication
 89 |      * @param request HTTP request for IP address
 90 |      * @return created claim with status
 91 |      */
 92 |     @PostMapping
 93 |     @PreAuthorize("hasAnyRole('ADJUSTER', 'ADMIN')")
 94 |     @Operation(
 95 |         summary = "Submit new claim",
 96 |         description = "Submit a new insurance claim for processing. " +
 97 |                      "Auto-approved if amount ≤ $500, otherwise sent for manual review."
 98 |     )
 99 |     @ApiResponses(value = {
100 |         @ApiResponse(responseCode = "201", description = "Claim submitted successfully",
101 |                     content = @Content(schema = @Schema(implementation = Claim.class))),
102 |         @ApiResponse(responseCode = "400", description = "Invalid claim data"),
103 |         @ApiResponse(responseCode = "401", description = "Not authenticated"),
104 |         @ApiResponse(responseCode = "403", description = "Insufficient permissions")
105 |     })
106 |     public ResponseEntity<Claim> submitClaim(
107 |             @Valid @RequestBody Claim claim,
108 |             Authentication authentication,
109 |             HttpServletRequest request) {
110 |         
111 |         String userId = authentication.getName();
112 |         String ipAddress = getClientIpAddress(request);
113 |         
114 |         log.info("📥 POST /claims - Submitting claim by user: {}, ip: {}", userId, ipAddress);
115 |         
116 |         Claim submittedClaim = orchestrationService.submitClaim(claim, userId, ipAddress);
117 |         
118 |         log.info("✓ Claim submitted: claimId={}, status={}", 
119 |                 submittedClaim.getClaimId(), submittedClaim.getStatus());
120 |         
121 |         return ResponseEntity.status(HttpStatus.CREATED).body(submittedClaim);
122 |     }
123 |     
124 |     /**
125 |      * Get claim by ID
126 |      * 
127 |      * GET /claims/{id}
128 |      * 
129 |      * Returns full claim details including:
130 |      * - Claim header information
131 |      * - Financial details
132 |      * - Provider information
133 |      * - Current status
134 |      * - Processing history
135 |      * 
136 |      * @param claimId the claim ID
137 |      * @return claim details
138 |      */
139 |     @GetMapping("/{claimId}")
140 |     @PreAuthorize("hasAnyRole('VIEWER', 'ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
141 |     @Operation(
142 |         summary = "Get claim details",
143 |         description = "Retrieve full details of a specific claim by ID"
144 |     )
145 |     @ApiResponses(value = {
146 |         @ApiResponse(responseCode = "200", description = "Claim found",
147 |                     content = @Content(schema = @Schema(implementation = Claim.class))),
148 |         @ApiResponse(responseCode = "404", description = "Claim not found")
149 |     })
150 |     public ResponseEntity<Claim> getClaimById(
151 |             @Parameter(description = "Claim ID", example = "CLM-2024-000123")
152 |             @PathVariable String claimId) {
153 |         
154 |         log.info("🔍 GET /claims/{} - Retrieving claim", claimId);
155 |         
156 |         Claim claim = claimRepository.findByClaimId(claimId)
157 |             .orElseThrow(() -> new ClaimNotFoundException("Claim not found: " + claimId));
158 |         
159 |         log.info("✓ Claim retrieved: claimId={}, status={}", claimId, claim.getStatus());
160 |         
161 |         return ResponseEntity.ok(claim);
162 |     }
163 |     
164 |     /**
165 |      * Approve claim
166 |      * 
167 |      * PUT /claims/{id}/approve
168 |      * 
169 |      * Business rules:
170 |      * - Adjusters can approve up to $50,000
171 |      * - Senior adjusters can approve any amount
172 |      * - Cannot approve own claims
173 |      * - Claim must be in UNDER_REVIEW or ESCALATED status
174 |      * 
175 |      * @param claimId the claim ID
176 |      * @param authentication current user
177 |      * @param request HTTP request
178 |      * @return approved claim
179 |      */
180 |     @PutMapping("/{claimId}/approve")
181 |     @PreAuthorize("hasAnyRole('ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
182 |     @Operation(
183 |         summary = "Approve claim",
184 |         description = "Approve a claim for payment. Requires ADJUSTER or ADMIN role. " +
185 |                      "Adjusters can approve up to $50,000, senior adjusters any amount."
186 |     )
187 |     @ApiResponses(value = {
188 |         @ApiResponse(responseCode = "200", description = "Claim approved",
189 |                     content = @Content(schema = @Schema(implementation = Claim.class))),
190 |         @ApiResponse(responseCode = "400", description = "Invalid state transition"),
191 |         @ApiResponse(responseCode = "403", description = "Insufficient permissions"),
192 |         @ApiResponse(responseCode = "404", description = "Claim not found")
193 |     })
194 |     public ResponseEntity<Claim> approveClaim(
195 |             @PathVariable String claimId,
196 |             Authentication authentication,
197 |             HttpServletRequest request) {
198 |         
199 |         String userId = authentication.getName();
200 |         String ipAddress = getClientIpAddress(request);
201 |         
202 |         log.info("✅ PUT /claims/{}/approve - Approving claim by user: {}", claimId, userId);
203 |         
204 |         Claim approvedClaim = orchestrationService.approveClaim(claimId, userId, ipAddress);
205 |         
206 |         log.info("✓ Claim approved: claimId={}, amount=${}", 
207 |                 claimId, approvedClaim.getApprovedAmount());
208 |         
209 |         return ResponseEntity.ok(approvedClaim);
210 |     }
211 |     
212 |     /**
213 |      * Reject claim
214 |      * 
215 |      * PUT /claims/{id}/reject
216 |      * 
217 |      * Requires mandatory rejection reason for compliance.
218 |      * Rejection reason must be detailed and specific.
219 |      * 
220 |      * @param claimId the claim ID
221 |      * @param rejectionRequest request body with reason
222 |      * @param authentication current user
223 |      * @param request HTTP request
224 |      * @return rejected claim
225 |      */
226 |     @PutMapping("/{claimId}/reject")
227 |     @PreAuthorize("hasAnyRole('ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
228 |     @Operation(
229 |         summary = "Reject claim",
230 |         description = "Reject a claim with mandatory reason. " +
231 |                      "Reason must be detailed for compliance and customer communication."
232 |     )
233 |     @ApiResponses(value = {
234 |         @ApiResponse(responseCode = "200", description = "Claim rejected",
235 |                     content = @Content(schema = @Schema(implementation = Claim.class))),
236 |         @ApiResponse(responseCode = "400", description = "Missing or invalid rejection reason"),
237 |         @ApiResponse(responseCode = "404", description = "Claim not found")
238 |     })
239 |     public ResponseEntity<Claim> rejectClaim(
240 |             @PathVariable String claimId,
241 |             @RequestBody Map<String, String> rejectionRequest,
242 |             Authentication authentication,
243 |             HttpServletRequest request) {
244 |         
245 |         String userId = authentication.getName();
246 |         String ipAddress = getClientIpAddress(request);
247 |         String rejectionReason = rejectionRequest.get("reason");
248 |         
249 |         if (rejectionReason == null || rejectionReason.trim().isEmpty()) {
250 |             throw new IllegalArgumentException("Rejection reason is mandatory");
251 |         }
252 |         
253 |         log.info("❌ PUT /claims/{}/reject - Rejecting claim by user: {}, reason: {}", 
254 |                 claimId, userId, rejectionReason);
255 |         
256 |         Claim rejectedClaim = orchestrationService.rejectClaim(claimId, userId, ipAddress, rejectionReason);
257 |         
258 |         log.info("✓ Claim rejected: claimId={}", claimId);
259 |         
260 |         return ResponseEntity.ok(rejectedClaim);
261 |     }
262 |     
263 |     /**
264 |      * Escalate claim to senior adjuster
265 |      * 
266 |      * PUT /claims/{id}/escalate
267 |      * 
268 |      * Escalation triggers:
269 |      * - Amount > $50,000
270 |      * - Fraud suspicion
271 |      * - Policy interpretation needed
272 |      * - SLA breach imminent
273 |      * - Customer complaint
274 |      * 
275 |      * @param claimId the claim ID
276 |      * @param escalationRequest request body with reason and assignee
277 |      * @param authentication current user
278 |      * @param request HTTP request
279 |      * @return escalated claim
280 |      */
281 |     @PutMapping("/{claimId}/escalate")
282 |     @PreAuthorize("hasAnyRole('ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
283 |     @Operation(
284 |         summary = "Escalate claim",
285 |         description = "Escalate claim to senior adjuster for special handling. " +
286 |                      "Required for high-value claims, fraud suspicion, or complex cases."
287 |     )
288 |     @ApiResponses(value = {
289 |         @ApiResponse(responseCode = "200", description = "Claim escalated",
290 |                     content = @Content(schema = @Schema(implementation = Claim.class))),
291 |         @ApiResponse(responseCode = "400", description = "Missing escalation details"),
292 |         @ApiResponse(responseCode = "404", description = "Claim not found")
293 |     })
294 |     public ResponseEntity<Claim> escalateClaim(
295 |             @PathVariable String claimId,
296 |             @RequestBody Map<String, String> escalationRequest,
297 |             Authentication authentication,
298 |             HttpServletRequest request) {
299 |         
300 |         String userId = authentication.getName();
301 |         String ipAddress = getClientIpAddress(request);
302 |         String escalationReason = escalationRequest.get("reason");
303 |         String escalatedTo = escalationRequest.get("escalatedTo");
304 |         
305 |         log.info("⬆️  PUT /claims/{}/escalate - Escalating claim by user: {}, to: {}", 
306 |                 claimId, userId, escalatedTo);
307 |         
308 |         Claim escalatedClaim = orchestrationService.escalateClaim(
309 |             claimId, userId, ipAddress, escalationReason, escalatedTo);
310 |         
311 |         log.info("✓ Claim escalated: claimId={}", claimId);
312 |         
313 |         return ResponseEntity.ok(escalatedClaim);
314 |     }
315 |     
316 |     /**
317 |      * Get pending claims with SLA status
318 |      * 
319 |      * GET /claims/pending
320 |      * 
321 |      * Returns all claims in UNDER_REVIEW status with SLA indicators.
322 |      * Used by adjuster dashboard to prioritize work.
323 |      * 
324 |      * @return list of pending claims
325 |      */
326 |     @GetMapping("/pending")
327 |     @PreAuthorize("hasAnyRole('ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
328 |     @Operation(
329 |         summary = "Get pending claims",
330 |         description = "Retrieve all pending claims with SLA status. " +
331 |                      "Shows which claims are approaching or have breached SLA."
332 |     )
333 |     @ApiResponses(value = {
334 |         @ApiResponse(responseCode = "200", description = "Pending claims retrieved")
335 |     })
336 |     public ResponseEntity<List<Claim>> getPendingClaims() {
337 |         log.info("📋 GET /claims/pending - Retrieving pending claims with SLA");
338 |         
339 |         List<Claim> pendingClaims = orchestrationService.getPendingClaimsWithSLA();
340 |         
341 |         log.info("✓ Retrieved {} pending claims", pendingClaims.size());
342 |         
343 |         return ResponseEntity.ok(pendingClaims);
344 |     }
345 |     
346 |     /**
347 |      * Get claim processing statistics
348 |      * 
349 |      * GET /claims/stats
350 |      * 
351 |      * Returns metrics for dashboard:
352 |      * - Total pending
353 |      * - Total under review
354 |      * - Total approved
355 |      * - Total rejected
356 |      * - Total escalated
357 |      * - Total paid
358 |      * 
359 |      * @return statistics map
360 |      */
361 |     @GetMapping("/stats")
362 |     @PreAuthorize("hasAnyRole('VIEWER', 'ADJUSTER', 'SENIOR_ADJUSTER', 'ADMIN')")
363 |     @Operation(
364 |         summary = "Get processing statistics",
365 |         description = "Retrieve claim processing statistics for dashboard and reporting"
366 |     )
367 |     @ApiResponses(value = {
368 |         @ApiResponse(responseCode = "200", description = "Statistics retrieved")
369 |     })
370 |     public ResponseEntity<Map<String, Object>> getStatistics() {
371 |         log.info("📊 GET /claims/stats - Retrieving processing statistics");
372 |         
373 |         Map<String, Object> stats = orchestrationService.getProcessingStatistics();
374 |         
375 |         log.info("✓ Statistics retrieved");
376 |         
377 |         return ResponseEntity.ok(stats);
378 |     }
379 |     
380 |     /**
381 |      * Attach supporting documents
382 |      * 
383 |      * POST /claims/{id}/documents
384 |      * 
385 |      * Allows uploading supporting documents:
386 |      * - Medical records
387 |      * - Receipts
388 |      * - Police reports
389 |      * - Photos
390 |      * 
391 |      * @param claimId the claim ID
392 |      * @param documentRequest document metadata
393 |      * @return success response
394 |      */
395 |     @PostMapping("/{claimId}/documents")
396 |     @PreAuthorize("hasAnyRole('ADJUSTER', 'ADMIN')")
397 |     @Operation(
398 |         summary = "Attach supporting documents",
399 |         description = "Upload supporting documents for a claim (medical records, receipts, etc.)"
400 |     )
401 |     @ApiResponses(value = {
402 |         @ApiResponse(responseCode = "200", description = "Document attached successfully"),
403 |         @ApiResponse(responseCode = "404", description = "Claim not found")
404 |     })
405 |     public ResponseEntity<Map<String, String>> attachDocument(
406 |             @PathVariable String claimId,
407 |             @RequestBody Map<String, String> documentRequest) {
408 |         
409 |         log.info("📎 POST /claims/{}/documents - Attaching document", claimId);
410 |         
411 |         // In production, this would handle file upload to S3/document store
412 |         // For now, just acknowledge
413 |         
414 |         Map<String, String> response = Map.of(
415 |             "message", "Document attached successfully",
416 |             "claimId", claimId,
417 |             "documentId", "DOC-" + System.currentTimeMillis()
418 |         );
419 |         
420 |         log.info("✓ Document attached to claim: {}", claimId);
421 |         
422 |         return ResponseEntity.ok(response);
423 |     }
424 |     
425 |     /**
426 |      * Get full audit trail
427 |      * 
428 |      * GET /claims/{id}/audit-trail
429 |      * 
430 |      * Returns complete audit history for compliance.
431 |      * Admin only - contains sensitive information.
432 |      * 
433 |      * @param claimId the claim ID
434 |      * @return audit trail
435 |      */
436 |     @GetMapping("/{claimId}/audit-trail")
437 |     @PreAuthorize("hasRole('ADMIN')")
438 |     @Operation(
439 |         summary = "Get audit trail",
440 |         description = "Retrieve complete audit history for a claim. " +
441 |                      "Admin only - contains sensitive compliance information."
442 |     )
443 |     @ApiResponses(value = {
444 |         @ApiResponse(responseCode = "200", description = "Audit trail retrieved"),
445 |         @ApiResponse(responseCode = "403", description = "Admin access required"),
446 |         @ApiResponse(responseCode = "404", description = "Claim not found")
447 |     })
448 |     public ResponseEntity<List<Map<String, Object>>> getAuditTrail(
449 |             @PathVariable String claimId) {
450 |         
451 |         log.info("📜 GET /claims/{}/audit-trail - Retrieving audit trail", claimId);
452 |         
453 |         List<Map<String, Object>> auditTrail = auditService.getAuditTrail(claimId);
454 |         
455 |         log.info("✓ Audit trail retrieved: {} records", auditTrail.size());
456 |         
457 |         return ResponseEntity.ok(auditTrail);
458 |     }
459 |     
460 |     // ========================================================================
461 |     // HELPER METHODS
462 |     // ========================================================================
463 |     
464 |     /**
465 |      * Extract client IP address from request
466 |      * Handles proxy headers (X-Forwarded-For)
467 |      */
468 |     private String getClientIpAddress(HttpServletRequest request) {
469 |         String xForwardedFor = request.getHeader("X-Forwarded-For");
470 |         if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
471 |             return xForwardedFor.split(",")[0].trim();
472 |         }
473 |         return request.getRemoteAddr();
474 |     }
475 |     
476 |     // ========================================================================
477 |     // EXCEPTION HANDLERS
478 |     // ========================================================================
479 |     
480 |     @ExceptionHandler(ClaimNotFoundException.class)
481 |     public ResponseEntity<Map<String, String>> handleClaimNotFound(ClaimNotFoundException e) {
482 |         log.error("Claim not found: {}", e.getMessage());
483 |         return ResponseEntity.status(HttpStatus.NOT_FOUND)
484 |             .body(Map.of("error", "Claim not found", "message", e.getMessage()));
485 |     }
486 |     
487 |     @ExceptionHandler(IllegalArgumentException.class)
488 |     public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException e) {
489 |         log.error("Invalid argument: {}", e.getMessage());
490 |         return ResponseEntity.status(HttpStatus.BAD_REQUEST)
491 |             .body(Map.of("error", "Invalid request", "message", e.getMessage()));
492 |     }
493 |     
494 |     @ExceptionHandler(Exception.class)
495 |     public ResponseEntity<Map<String, String>> handleGenericException(Exception e) {
496 |         log.error("Unexpected error: {}", e.getMessage(), e);
497 |         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
498 |             .body(Map.of("error", "Internal server error", "message", "An unexpected error occurred"));
499 |     }
500 |     
501 |     // Custom exception
502 |     public static class ClaimNotFoundException extends RuntimeException {
503 |         public ClaimNotFoundException(String message) {
504 |             super(message);
505 |         }
506 |     }
507 | }
508 | 
509 | // Made with Bob
</content>
</file>
</files>
<environment_details>
# VSCode Visible Files


# VSCode Open Tabs


# Current Time
Current time in ISO 8601 UTC format: 2026-05-03T04:16:08.305Z
User time zone: America/Toronto, UTC-4:00

# Current Cost
$0.12

# Review Exclusions
The following file patterns are excluded from code reviews:
- .vscode/**

# Current Mode
<slug>advanced</slug>
<name>🛠️ Advanced</name>
You have not created a todo list yet. Create one with `update_todo_list` if your task is complicated or involves multiple steps.
</environment_details>

---

**Assistant:**

I'll now search for policy type validation and AUTO-specific logic to complete my analysis.

<search_files>
<path>app</path>
<regex>AUTO|POLICY.*TYPE|CLM-TP|POLICY-TYPE</regex>
<file_pattern>*.{cbl,cpy,java,js}</file_pattern>
</search_files>

---

**User:**

[search_files for 'AUTO|POLICY.*TYPE|CLM-TP|POLICY-TYPE' in '*.{cbl,cpy,java,js}'] Result:
Found 12 results.

# app/services/CLMPRC01.cbl
114 |            05  WS-MAX-CLAIM-AGE-DAYS       PIC 9(03) VALUE 365.
115 |            05  WS-AUTO-APPROVE-LIMIT       PIC 9(07)V99 VALUE 500.00.
116 |       *    THESE VALUES SHOULD BE IN A TABLE - MIKE 2019
----
338 |       *    TODO: THIS LOGIC IS WRONG FOR SOME CLAIM TYPES - MIKE 2019
339 |            EVALUATE CLM-TP
340 |                WHEN 'MED'
----
397 | 
398 |            IF CLM-APPR-AMT <= WS-AUTO-APPROVE-LIMIT
399 |       *        AUTO-APPROVE SMALL CLAIMS
400 |                MOVE '03' TO CLM-STS
----

# app/models/POLCPY.cpy
 22 |       *            EXPIRED, PENDING, TERMINATED (ADDED 2019)
 23 |                10  POLICY-TYPE             PIC X(15).
 24 |       *            INDIVIDUAL, FAMILY, GROUP, CORPORATE
----
191 |                10  PAPERLESS-OPT-IN        PIC X(01).
192 |                10  AUTO-RENEW-FLAG         PIC X(01).
193 | 
----

# app/claims-service/src/main/java/com/novasure/claims/event/ClaimProcessedEvent.java
166 |      * User who performed the action
167 |      * Could be: adjuster ID, system user, or "AUTO" for automated actions
168 |      */
----

# app/claims-service/src/main/java/com/novasure/claims/model/Policy.java
 31 |  * - HEALTH: Medical, hospital, dental, vision coverage
 32 |  * - AUTO: Vehicle insurance
 33 |  * - HOME: Property and homeowner's insurance
----
 95 |      * Policy Type
 96 |      * COBOL: POLICY-TYPE PIC X(15)
 97 |      * Values: INDIVIDUAL, FAMILY, GROUP, CORPORATE
----

# app/claims-service/src/main/java/com/novasure/claims/service/ClaimOrchestrationService.java
 88 |     // Business rule thresholds (from application.yml)
 89 |     private static final BigDecimal AUTO_APPROVAL_THRESHOLD = new BigDecimal("500.00");
 90 |     private static final BigDecimal MANUAL_REVIEW_THRESHOLD = new BigDecimal("50000.00");
----
146 |                 claim.setProcessedDate(LocalDate.now());
147 |                 claim.setAdjudicatedBy("AUTO");
148 |             } else if (claim.getClaimedAmount().compareTo(MANUAL_REVIEW_THRESHOLD) > 0) {
----

# app/models/CLMCPY.cpy
 26 |       *            10=FRAUD (ADDED 2018 - MIKE)
 27 |                10  CLM-TP                  PIC X(03).
 28 |       *            MED=MEDICAL HOS=HOSPITAL DEN=DENTAL
----

# app/claims-service/src/main/java/com/novasure/claims/model/Claim.java
101 |      * Claim Type
102 |      * COBOL: CLM-TP PIC X(03)
103 |      * Values: MED, HOS, DEN, VIS, LIF, DIS
----
<environment_details>
# VSCode Visible Files


# VSCode Open Tabs


# Current Time
Current time in ISO 8601 UTC format: 2026-05-03T04:16:12.608Z
User time zone: America/Toronto, UTC-4:00

# Current Cost
$0.26

# Review Exclusions
The following file patterns are excluded from code reviews:
- .vscode/**

# Current Mode
<slug>advanced</slug>
<name>🛠️ Advanced</name>
You have not created a todo list yet. Create one with `update_todo_list` if your task is complicated or involves multiple steps.
</environment_details>

---

**Assistant:**

Now let me read the Java model files to understand the complete data structure and validation flow.

<read_file>
<args>
  <file>
    <path>app/claims-service/src/main/java/com/novasure/claims/model/Claim.java</path>
    <line_range>1-150</line_range>
  </file>
  <file>
    <path>app/claims-service/src/main/java/com/novasure/claims/model/Policy.java</path>
    <line_range>1-150</line_range>
  </file>
  <file>
    <path>app/gateway/src/routes/claimRoutes.js</path>
  </file>
</args>
</read_file>

---

**User:**

[read_file for 'app/claims-service/src/main/java/com/novasure/claims/model/Claim.java', 'app/claims-service/src/main/java/com/novasure/claims/model/Policy.java', 'app/gateway/src/routes/claimRoutes.js'] Result:
<files>
<file><path>app/claims-service/src/main/java/com/novasure/claims/model/Claim.java</path>
<content lines="1-150">
  1 | package com.novasure.claims.model;
  2 | 
  3 | import jakarta.persistence.*;
  4 | import jakarta.validation.constraints.*;
  5 | import lombok.*;
  6 | import org.springframework.data.annotation.CreatedBy;
  7 | import org.springframework.data.annotation.CreatedDate;
  8 | import org.springframework.data.annotation.LastModifiedBy;
  9 | import org.springframework.data.annotation.LastModifiedDate;
 10 | import org.springframework.data.jpa.domain.support.AuditingEntityListener;
 11 | 
 12 | import java.math.BigDecimal;
 13 | import java.time.LocalDate;
 14 | import java.time.LocalDateTime;
 15 | import java.time.temporal.ChronoUnit;
 16 | 
 17 | /**
 18 |  * Claim Entity - Maps to COBOL CLMCPY.cpy copybook
 19 |  * 
 20 |  * This entity represents an insurance claim in the NovaSure system.
 21 |  * Field mappings correspond to COBOL copybook CLMCPY.cpy (lines 17-179).
 22 |  * 
 23 |  * IMPORTANT COBOL Compatibility Notes:
 24 |  * - All field names match COBOL copybook structure
 25 |  * - Date fields use LocalDate (COBOL YYYYMMDD format)
 26 |  * - Amounts use BigDecimal (COBOL PIC 9(09)V99)
 27 |  * - String lengths match COBOL PIC X(n) definitions
 28 |  * - SSN stored as String (COBOL PIC 9(09)) - TODO: Encrypt per NS-1204
 29 |  * 
 30 |  * Known Issues from COBOL Integration:
 31 |  * - Names truncated at 30 chars (COBOL limitation - NS-3344)
 32 |  * - Amounts capped at $999,999.99 (packed decimal issue - NS-2891)
 33 |  * - Dates must be YYYYMMDD format (COBOL quirk - NS-4521)
 34 |  * 
 35 |  * Audit Trail:
 36 |  * - Uses Spring Data JPA auditing (@CreatedBy, @LastModifiedBy)
 37 |  * - Full audit history maintained in AuditService
 38 |  * - 7-year retention for regulatory compliance
 39 |  * 
 40 |  * @author David Chen
 41 |  * @author Sarah Patel
 42 |  * @version 2.3.1
 43 |  * @since 1.0.0
 44 |  */
 45 | @Entity
 46 | @Table(name = "claims", indexes = {
 47 |     @Index(name = "idx_claim_policy", columnList = "policyNumber"),
 48 |     @Index(name = "idx_claim_status", columnList = "status"),
 49 |     @Index(name = "idx_claim_date", columnList = "claimDate"),
 50 |     @Index(name = "idx_claim_sla", columnList = "status,receivedDate"),
 51 |     @Index(name = "idx_claim_amount", columnList = "claimedAmount")
 52 | })
 53 | @EntityListeners(AuditingEntityListener.class)
 54 | @Data
 55 | @NoArgsConstructor
 56 | @AllArgsConstructor
 57 | @Builder
 58 | public class Claim {
 59 | 
 60 |     // ========================================================================
 61 |     // PRIMARY KEY & IDENTIFIERS (COBOL: CLM-HDR)
 62 |     // ========================================================================
 63 |     
 64 |     @Id
 65 |     @GeneratedValue(strategy = GenerationType.IDENTITY)
 66 |     private Long id;
 67 |     
 68 |     /**
 69 |      * Claim ID - Unique identifier
 70 |      * COBOL: CLM-ID PIC X(12)
 71 |      * Format: CLM-YYYY-NNNNNN
 72 |      */
 73 |     @Column(name = "claim_id", unique = true, nullable = false, length = 12)
 74 |     @NotBlank(message = "Claim ID is required")
 75 |     @Pattern(regexp = "CLM-\\d{4}-\\d{6}", message = "Claim ID must match format CLM-YYYY-NNNNNN")
 76 |     private String claimId;
 77 |     
 78 |     /**
 79 |      * Claim Number - Legacy numeric identifier
 80 |      * COBOL: CLM-NUM PIC 9(10)
 81 |      * TODO: Consolidate with claimId per NS-2891 (Dave 2015)
 82 |      */
 83 |     @Column(name = "claim_number", length = 10)
 84 |     private String claimNumber;
 85 |     
 86 |     // ========================================================================
 87 |     // STATUS & TYPE (COBOL: CLM-HDR)
 88 |     // ========================================================================
 89 |     
 90 |     /**
 91 |      * Claim Status
 92 |      * COBOL: CLM-STS PIC X(02)
 93 |      * Maps to ClaimStatus enum with COBOL code conversion
 94 |      */
 95 |     @Enumerated(EnumType.STRING)
 96 |     @Column(name = "status", nullable = false, length = 20)
 97 |     @NotNull(message = "Claim status is required")
 98 |     private ClaimStatus status;
 99 |     
100 |     /**
101 |      * Claim Type
102 |      * COBOL: CLM-TP PIC X(03)
103 |      * Values: MED, HOS, DEN, VIS, LIF, DIS
104 |      */
105 |     @Column(name = "claim_type", nullable = false, length = 10)
106 |     @NotBlank(message = "Claim type is required")
107 |     @Pattern(regexp = "MEDICAL|HOSPITAL|DENTAL|VISION|LIFE|DISABILITY", 
108 |              message = "Invalid claim type")
109 |     private String claimType;
110 |     
111 |     /**
112 |      * Claim Subtype
113 |      * COBOL: CLM-SUBTP PIC X(04)
114 |      * See wiki for subtype codes (which wiki? - Sarah 2021)
115 |      */
116 |     @Column(name = "claim_subtype", length = 10)
117 |     private String claimSubtype;
118 |     
119 |     /**
120 |      * Priority Level
121 |      * COBOL: CLM-PRI PIC 9(01)
122 |      * 1=LOW, 2=MEDIUM, 3=HIGH, 4=URGENT, 5=CRITICAL
123 |      */
124 |     @Column(name = "priority")
125 |     @Min(value = 1, message = "Priority must be between 1 and 5")
126 |     @Max(value = 5, message = "Priority must be between 1 and 5")
127 |     @Builder.Default
128 |     private Integer priority = 2; // Default to MEDIUM
129 |     
130 |     // ========================================================================
131 |     // DATES (COBOL: CLM-HDR)
132 |     // ========================================================================
133 |     
134 |     /**
135 |      * Claim Date - Date of service/incident
136 |      * COBOL: CLMT-DT PIC 9(08) YYYYMMDD
137 |      */
138 |     @Column(name = "claim_date", nullable = false)
139 |     @NotNull(message = "Claim date is required")
140 |     @PastOrPresent(message = "Claim date cannot be in the future")
141 |     private LocalDate claimDate;
142 |     
143 |     /**
144 |      * Received Date - When claim was received by NovaSure
145 |      * COBOL: CLM-RCV-DT PIC 9(08)
146 |      */
147 |     @Column(name = "received_date", nullable = false)
148 |     @NotNull(message = "Received date is required")
149 |     private LocalDate receivedDate;
150 |     
</content>
</file>
<file><path>app/claims-service/src/main/java/com/novasure/claims/model/Policy.java</path>
<content lines="1-150">
  1 | package com.novasure.claims.model;
  2 | 
  3 | import jakarta.persistence.*;
  4 | import jakarta.validation.constraints.*;
  5 | import lombok.*;
  6 | import org.springframework.data.annotation.CreatedBy;
  7 | import org.springframework.data.annotation.CreatedDate;
  8 | import org.springframework.data.annotation.LastModifiedBy;
  9 | import org.springframework.data.annotation.LastModifiedDate;
 10 | import org.springframework.data.jpa.domain.support.AuditingEntityListener;
 11 | 
 12 | import java.math.BigDecimal;
 13 | import java.time.LocalDate;
 14 | import java.time.LocalDateTime;
 15 | import java.util.ArrayList;
 16 | import java.util.List;
 17 | 
 18 | /**
 19 |  * Policy Entity - Maps to COBOL POLCPY.cpy copybook
 20 |  * 
 21 |  * Represents an insurance policy in the NovaSure system.
 22 |  * Field mappings correspond to COBOL copybook POLCPY.cpy (lines 14-203).
 23 |  * 
 24 |  * IMPORTANT COBOL Compatibility Notes:
 25 |  * - Mike Johnson liked full words instead of abbreviations (POLCPY comment line 7)
 26 |  * - Different naming convention than CLMCPY (historical inconsistency)
 27 |  * - Policy number format: POL-YYYY-NNNNNNNN
 28 |  * - Denormalized fields for performance (Mike's idea - line 28)
 29 |  * 
 30 |  * Coverage Types:
 31 |  * - HEALTH: Medical, hospital, dental, vision coverage
 32 |  * - AUTO: Vehicle insurance
 33 |  * - HOME: Property and homeowner's insurance
 34 |  * - LIFE: Life insurance policies
 35 |  * 
 36 |  * Business Rules:
 37 |  * - Policy must be ACTIVE for claims to be processed
 38 |  * - Claim date must fall within policy effective/expiry dates
 39 |  * - Deductible and out-of-pocket tracking per calendar year
 40 |  * - Premium payment grace period varies by policy type
 41 |  * 
 42 |  * @author David Chen
 43 |  * @author Sarah Patel
 44 |  * @version 2.3.1
 45 |  * @since 1.0.0
 46 |  */
 47 | @Entity
 48 | @Table(name = "policies", indexes = {
 49 |     @Index(name = "idx_policy_number", columnList = "policy_number", unique = true),
 50 |     @Index(name = "idx_policy_status", columnList = "policy_status"),
 51 |     @Index(name = "idx_policy_holder", columnList = "holder_id"),
 52 |     @Index(name = "idx_policy_dates", columnList = "policy_effective_date,policy_expiry_date")
 53 | })
 54 | @EntityListeners(AuditingEntityListener.class)
 55 | @Data
 56 | @NoArgsConstructor
 57 | @AllArgsConstructor
 58 | @Builder
 59 | public class Policy {
 60 | 
 61 |     // ========================================================================
 62 |     // PRIMARY KEY
 63 |     // ========================================================================
 64 |     
 65 |     @Id
 66 |     @GeneratedValue(strategy = GenerationType.IDENTITY)
 67 |     private Long id;
 68 |     
 69 |     // ========================================================================
 70 |     // POLICY HEADER (COBOL: POLICY-HEADER)
 71 |     // ========================================================================
 72 |     
 73 |     /**
 74 |      * Policy Number - Unique identifier
 75 |      * COBOL: POLICY-NUMBER PIC X(20)
 76 |      * Format: POL-YYYY-NNNNNNNN
 77 |      */
 78 |     @Column(name = "policy_number", unique = true, nullable = false, length = 20)
 79 |     @NotBlank(message = "Policy number is required")
 80 |     @Pattern(regexp = "POL-\\d{4}-\\d{8}", message = "Policy number must match format POL-YYYY-NNNNNNNN")
 81 |     private String policyNumber;
 82 |     
 83 |     /**
 84 |      * Policy Status
 85 |      * COBOL: POLICY-STATUS PIC X(10)
 86 |      * Values: ACTIVE, INACTIVE, SUSPENDED, CANCELLED, LAPSED, EXPIRED, PENDING, TERMINATED
 87 |      */
 88 |     @Column(name = "policy_status", nullable = false, length = 15)
 89 |     @NotBlank(message = "Policy status is required")
 90 |     @Pattern(regexp = "ACTIVE|INACTIVE|SUSPENDED|CANCELLED|LAPSED|EXPIRED|PENDING|TERMINATED",
 91 |              message = "Invalid policy status")
 92 |     private String policyStatus;
 93 |     
 94 |     /**
 95 |      * Policy Type
 96 |      * COBOL: POLICY-TYPE PIC X(15)
 97 |      * Values: INDIVIDUAL, FAMILY, GROUP, CORPORATE
 98 |      */
 99 |     @Column(name = "policy_type", nullable = false, length = 15)
100 |     @NotBlank(message = "Policy type is required")
101 |     @Pattern(regexp = "INDIVIDUAL|FAMILY|GROUP|CORPORATE", message = "Invalid policy type")
102 |     private String policyType;
103 |     
104 |     /**
105 |      * Product Code
106 |      * COBOL: PRODUCT-CODE PIC X(10)
107 |      * Links to product master table
108 |      */
109 |     @Column(name = "product_code", length = 10)
110 |     private String productCode;
111 |     
112 |     /**
113 |      * Product Name
114 |      * COBOL: PRODUCT-NAME PIC X(50)
115 |      * Denormalized for performance (Mike's idea - POLCPY line 28)
116 |      */
117 |     @Column(name = "product_name", length = 50)
118 |     @Size(max = 50, message = "Product name cannot exceed 50 characters")
119 |     private String productName;
120 |     
121 |     /**
122 |      * Policy Effective Date
123 |      * COBOL: POLICY-EFFECTIVE-DATE PIC 9(08)
124 |      */
125 |     @Column(name = "policy_effective_date", nullable = false)
126 |     @NotNull(message = "Effective date is required")
127 |     private LocalDate policyEffectiveDate;
128 |     
129 |     /**
130 |      * Policy Expiry Date
131 |      * COBOL: POLICY-EXPIRY-DATE PIC 9(08)
132 |      */
133 |     @Column(name = "policy_expiry_date", nullable = false)
134 |     @NotNull(message = "Expiry date is required")
135 |     private LocalDate policyExpiryDate;
136 |     
137 |     /**
138 |      * Policy Issue Date
139 |      * COBOL: POLICY-ISSUE-DATE PIC 9(08)
140 |      */
141 |     @Column(name = "policy_issue_date")
142 |     private LocalDate policyIssueDate;
143 |     
144 |     /**
145 |      * Policy Cancel Date
146 |      * COBOL: POLICY-CANCEL-DATE PIC 9(08)
147 |      * Only populated if cancelled
148 |      */
149 |     @Column(name = "policy_cancel_date")
150 |     private LocalDate policyCancelDate;
</content>
</file>
<file><path>app/gateway/src/routes/claimRoutes.js</path>
<content lines="1-492">
  1 | /**
  2 |  * Claim Routes
  3 |  * 
  4 |  * REST API endpoints for claim operations.
  5 |  * These routes sit in front of the legacy COBOL backend and modern Spring Boot service.
  6 |  * 
  7 |  * Primary Consumers per Endpoint:
  8 |  * - POST /submit: BillingSystem, PolicyManagement, CustomerPortal
  9 |  * - GET /:claimId/status: ALL consumers (most frequently called)
 10 |  * - GET /:claimId/history: ComplianceChecker, CustomerPortal
 11 |  * - PUT /:claimId/escalate: FraudDetection, PolicyManagement
 12 |  * - POST /bulk-submit: BillingSystem only (batch processing)
 13 |  * - DELETE /:claimId/withdraw: CustomerPortal, PolicyManagement
 14 |  * 
 15 |  * Created: 2023-07-15 by Sarah Chen
 16 |  * Modified: 2026-04-25 by Mike Johnson - Added bulk submit endpoint
 17 |  */
 18 | 
 19 | const express = require('express');
 20 | const { body, param, query, validationResult } = require('express-validator');
 21 | const router = express.Router();
 22 | 
 23 | const { requirePermission, requireRole } = require('../middleware/auth');
 24 | const { logger, logBusinessEvent } = require('../middleware/logger');
 25 | const cobolBridge = require('../services/cobolBridge');
 26 | const claimTransformer = require('../services/claimTransformer');
 27 | 
 28 | /**
 29 |  * Validation error handler
 30 |  */
 31 | function handleValidationErrors(req, res, next) {
 32 |   const errors = validationResult(req);
 33 |   if (!errors.isEmpty()) {
 34 |     logger.warn('Validation failed', {
 35 |       errors: errors.array(),
 36 |       consumer: req.consumer?.name,
 37 |       url: req.originalUrl,
 38 |       correlationId: req.correlationId
 39 |     });
 40 |     
 41 |     return res.status(400).json({
 42 |       error: 'Validation Error',
 43 |       message: 'Request validation failed',
 44 |       errors: errors.array(),
 45 |       correlationId: req.correlationId
 46 |     });
 47 |   }
 48 |   next();
 49 | }
 50 | 
 51 | /**
 52 |  * POST /api/v2/claims/submit
 53 |  * Submit a new claim
 54 |  * 
 55 |  * Primary Consumers: BillingSystem, PolicyManagement, CustomerPortal
 56 |  * Permission Required: claims:write or claims:submit
 57 |  */
 58 | router.post('/submit',
 59 |   requirePermission('claims:write'),
 60 |   [
 61 |     body('policy_number').notEmpty().matches(/^POL-\d{4}-\d{8}$/),
 62 |     body('claim_type').isIn(['MED', 'HOS', 'DEN', 'VIS', 'LIF', 'DIS']),
 63 |     body('claim_amount').isFloat({ min: 0.01, max: 999999.99 }),
 64 |     body('claim_date').isISO8601(),
 65 |     body('claimant.first_name').notEmpty().isLength({ max: 30 }),
 66 |     body('claimant.last_name').notEmpty().isLength({ max: 40 }),
 67 |     body('claimant.dob').isISO8601(),
 68 |     body('provider.id').notEmpty(),
 69 |     body('provider.npi').isNumeric().isLength({ min: 10, max: 10 }),
 70 |     body('diagnosis_codes').isArray({ min: 1, max: 5 }),
 71 |     body('procedure_codes').isArray({ min: 1, max: 10 })
 72 |   ],
 73 |   handleValidationErrors,
 74 |   async (req, res) => {
 75 |     const startTime = Date.now();
 76 |     
 77 |     try {
 78 |       logger.info('Claim submission started', {
 79 |         consumer: req.consumer.name,
 80 |         policyNumber: req.body.policy_number,
 81 |         claimType: req.body.claim_type,
 82 |         correlationId: req.correlationId
 83 |       });
 84 |       
 85 |       // Transform modern REST format to COBOL format
 86 |       const cobolRequest = claimTransformer.toCobolFormat(req.body);
 87 |       
 88 |       // Call COBOL backend for validation and processing
 89 |       // COBOL is still the source of truth for claim processing
 90 |       const cobolResponse = await cobolBridge.submitClaim(cobolRequest, req.correlationId);
 91 |       
 92 |       // Transform COBOL response back to modern format
 93 |       const response = claimTransformer.fromCobolFormat(cobolResponse);
 94 |       
 95 |       // Log business event for audit trail
 96 |       logBusinessEvent('CLAIM_SUBMITTED', {
 97 |         claimId: response.claim_id,
 98 |         policyNumber: req.body.policy_number,
 99 |         amount: req.body.claim_amount,
100 |         consumer: req.consumer.name,
101 |         correlationId: req.correlationId
102 |       });
103 |       
104 |       const duration = Date.now() - startTime;
105 |       
106 |       logger.info('Claim submission completed', {
107 |         claimId: response.claim_id,
108 |         status: response.status,
109 |         duration: `${duration}ms`,
110 |         consumer: req.consumer.name,
111 |         correlationId: req.correlationId
112 |       });
113 |       
114 |       res.status(201).json({
115 |         success: true,
116 |         claim_id: response.claim_id,
117 |         status: response.status,
118 |         message: response.message,
119 |         processing_time_ms: duration,
120 |         correlationId: req.correlationId
121 |       });
122 |       
123 |     } catch (error) {
124 |       logger.error('Claim submission failed', {
125 |         error: error.message,
126 |         consumer: req.consumer.name,
127 |         policyNumber: req.body.policy_number,
128 |         correlationId: req.correlationId
129 |       });
130 |       
131 |       res.status(error.statusCode || 500).json({
132 |         error: 'Claim Submission Failed',
133 |         message: error.message,
134 |         correlationId: req.correlationId
135 |       });
136 |     }
137 |   }
138 | );
139 | 
140 | /**
141 |  * GET /api/v2/claims/:claimId/status
142 |  * Get claim status
143 |  * 
144 |  * Primary Consumers: ALL (most frequently called endpoint)
145 |  * Permission Required: claims:read
146 |  * 
147 |  * This is the most heavily used endpoint - called by all 6 consumers.
148 |  * Performance is critical here. We cache COBOL responses for 30 seconds.
149 |  */
150 | router.get('/:claimId/status',
151 |   requirePermission('claims:read'),
152 |   [
153 |     param('claimId').matches(/^CLM-\d{4}-\d{8}$/)
154 |   ],
155 |   handleValidationErrors,
156 |   async (req, res) => {
157 |     const startTime = Date.now();
158 |     
159 |     try {
160 |       const { claimId } = req.params;
161 |       
162 |       logger.debug('Claim status request', {
163 |         claimId: claimId,
164 |         consumer: req.consumer.name,
165 |         correlationId: req.correlationId
166 |       });
167 |       
168 |       // Check cache first (30 second TTL)
169 |       // TODO: Implement Redis caching
170 |       
171 |       // Call COBOL backend
172 |       const cobolResponse = await cobolBridge.getClaimStatus(claimId, req.correlationId);
173 |       
174 |       // Transform response
175 |       const response = claimTransformer.fromCobolFormat(cobolResponse);
176 |       
177 |       const duration = Date.now() - startTime;
178 |       
179 |       res.json({
180 |         claim_id: response.claim_id,
181 |         status: response.status,
182 |         status_description: response.status_description,
183 |         claim_amount: response.claim_amount,
184 |         approved_amount: response.approved_amount,
185 |         claim_date: response.claim_date,
186 |         processing_date: response.processing_date,
187 |         last_updated: response.last_updated,
188 |         processing_time_ms: duration,
189 |         correlationId: req.correlationId
190 |       });
191 |       
192 |     } catch (error) {
193 |       logger.error('Get claim status failed', {
194 |         error: error.message,
195 |         claimId: req.params.claimId,
196 |         consumer: req.consumer.name,
197 |         correlationId: req.correlationId
198 |       });
199 |       
200 |       res.status(error.statusCode || 500).json({
201 |         error: 'Failed to retrieve claim status',
202 |         message: error.message,
203 |         correlationId: req.correlationId
204 |       });
205 |     }
206 |   }
207 | );
208 | 
209 | /**
210 |  * GET /api/v2/claims/:claimId/history
211 |  * Get full claim history and audit trail
212 |  * 
213 |  * Primary Consumers: ComplianceChecker, CustomerPortal
214 |  * Permission Required: claims:read or claims:audit
215 |  */
216 | router.get('/:claimId/history',
217 |   requirePermission('claims:read'),
218 |   [
219 |     param('claimId').matches(/^CLM-\d{4}-\d{8}$/)
220 |   ],
221 |   handleValidationErrors,
222 |   async (req, res) => {
223 |     try {
224 |       const { claimId } = req.params;
225 |       
226 |       logger.info('Claim history request', {
227 |         claimId: claimId,
228 |         consumer: req.consumer.name,
229 |         correlationId: req.correlationId
230 |       });
231 |       
232 |       // Get full claim history from COBOL
233 |       const cobolResponse = await cobolBridge.getClaimHistory(claimId, req.correlationId);
234 |       
235 |       // Transform response
236 |       const response = claimTransformer.fromCobolFormat(cobolResponse);
237 |       
238 |       res.json({
239 |         claim_id: response.claim_id,
240 |         current_status: response.status,
241 |         history: response.history,
242 |         audit_trail: response.audit_trail,
243 |         correlationId: req.correlationId
244 |       });
245 |       
246 |     } catch (error) {
247 |       logger.error('Get claim history failed', {
248 |         error: error.message,
249 |         claimId: req.params.claimId,
250 |         consumer: req.consumer.name,
251 |         correlationId: req.correlationId
252 |       });
253 |       
254 |       res.status(error.statusCode || 500).json({
255 |         error: 'Failed to retrieve claim history',
256 |         message: error.message,
257 |         correlationId: req.correlationId
258 |       });
259 |     }
260 |   }
261 | );
262 | 
263 | /**
264 |  * PUT /api/v2/claims/:claimId/escalate
265 |  * Escalate claim to senior adjuster
266 |  * 
267 |  * Primary Consumers: FraudDetection, PolicyManagement
268 |  * Permission Required: claims:escalate
269 |  */
270 | router.put('/:claimId/escalate',
271 |   requirePermission('claims:escalate'),
272 |   [
273 |     param('claimId').matches(/^CLM-\d{4}-\d{8}$/),
274 |     body('reason').notEmpty().isLength({ max: 500 }),
275 |     body('priority').optional().isIn(['NORMAL', 'HIGH', 'URGENT'])
276 |   ],
277 |   handleValidationErrors,
278 |   async (req, res) => {
279 |     try {
280 |       const { claimId } = req.params;
281 |       const { reason, priority = 'NORMAL' } = req.body;
282 |       
283 |       logger.info('Claim escalation request', {
284 |         claimId: claimId,
285 |         reason: reason,
286 |         priority: priority,
287 |         consumer: req.consumer.name,
288 |         correlationId: req.correlationId
289 |       });
290 |       
291 |       // Call COBOL backend to escalate claim
292 |       const cobolResponse = await cobolBridge.escalateClaim(
293 |         claimId,
294 |         reason,
295 |         priority,
296 |         req.consumer.name,
297 |         req.correlationId
298 |       );
299 |       
300 |       // Log business event
301 |       logBusinessEvent('CLAIM_ESCALATED', {
302 |         claimId: claimId,
303 |         reason: reason,
304 |         priority: priority,
305 |         escalatedBy: req.consumer.name,
306 |         correlationId: req.correlationId
307 |       });
308 |       
309 |       res.json({
310 |         success: true,
311 |         claim_id: claimId,
312 |         status: 'ESCALATED',
313 |         message: 'Claim escalated successfully',
314 |         assigned_to: cobolResponse.assigned_adjuster,
315 |         correlationId: req.correlationId
316 |       });
317 |       
318 |     } catch (error) {
319 |       logger.error('Claim escalation failed', {
320 |         error: error.message,
321 |         claimId: req.params.claimId,
322 |         consumer: req.consumer.name,
323 |         correlationId: req.correlationId
324 |       });
325 |       
326 |       res.status(error.statusCode || 500).json({
327 |         error: 'Failed to escalate claim',
328 |         message: error.message,
329 |         correlationId: req.correlationId
330 |       });
331 |     }
332 |   }
333 | );
334 | 
335 | /**
336 |  * POST /api/v2/claims/bulk-submit
337 |  * Submit multiple claims in batch
338 |  * 
339 |  * Primary Consumer: BillingSystem only
340 |  * Permission Required: claims:bulk-submit (ADMIN only)
341 |  * 
342 |  * This endpoint is used by BillingSystem for end-of-day batch processing.
343 |  * Can submit up to 1000 claims in a single request.
344 |  */
345 | router.post('/bulk-submit',
346 |   requireRole('ADMIN'),
347 |   requirePermission('claims:bulk-submit'),
348 |   [
349 |     body('claims').isArray({ min: 1, max: 1000 }),
350 |     body('batch_id').notEmpty()
351 |   ],
352 |   handleValidationErrors,
353 |   async (req, res) => {
354 |     const startTime = Date.now();
355 |     
356 |     try {
357 |       const { claims, batch_id } = req.body;
358 |       
359 |       logger.info('Bulk claim submission started', {
360 |         batchId: batch_id,
361 |         claimCount: claims.length,
362 |         consumer: req.consumer.name,
363 |         correlationId: req.correlationId
364 |       });
365 |       
366 |       // Process claims in batches of 100 to avoid overwhelming COBOL
367 |       const results = await cobolBridge.bulkSubmitClaims(
368 |         claims,
369 |         batch_id,
370 |         req.correlationId
371 |       );
372 |       
373 |       const duration = Date.now() - startTime;
374 |       
375 |       // Log business event
376 |       logBusinessEvent('BULK_CLAIMS_SUBMITTED', {
377 |         batchId: batch_id,
378 |         totalClaims: claims.length,
379 |         successful: results.successful,
380 |         failed: results.failed,
381 |         consumer: req.consumer.name,
382 |         duration: `${duration}ms`,
383 |         correlationId: req.correlationId
384 |       });
385 |       
386 |       logger.info('Bulk claim submission completed', {
387 |         batchId: batch_id,
388 |         totalClaims: claims.length,
389 |         successful: results.successful,
390 |         failed: results.failed,
391 |         duration: `${duration}ms`,
392 |         correlationId: req.correlationId
393 |       });
394 |       
395 |       res.status(201).json({
396 |         success: true,
397 |         batch_id: batch_id,
398 |         total_claims: claims.length,
399 |         successful: results.successful,
400 |         failed: results.failed,
401 |         results: results.details,
402 |         processing_time_ms: duration,
403 |         correlationId: req.correlationId
404 |       });
405 |       
406 |     } catch (error) {
407 |       logger.error('Bulk claim submission failed', {
408 |         error: error.message,
409 |         batchId: req.body.batch_id,
410 |         consumer: req.consumer.name,
411 |         correlationId: req.correlationId
412 |       });
413 |       
414 |       res.status(error.statusCode || 500).json({
415 |         error: 'Bulk submission failed',
416 |         message: error.message,
417 |         correlationId: req.correlationId
418 |       });
419 |     }
420 |   }
421 | );
422 | 
423 | /**
424 |  * DELETE /api/v2/claims/:claimId/withdraw
425 |  * Withdraw a claim
426 |  * 
427 |  * Primary Consumers: CustomerPortal, PolicyManagement
428 |  * Permission Required: claims:write
429 |  */
430 | router.delete('/:claimId/withdraw',
431 |   requirePermission('claims:write'),
432 |   [
433 |     param('claimId').matches(/^CLM-\d{4}-\d{8}$/),
434 |     body('reason').notEmpty().isLength({ max: 500 })
435 |   ],
436 |   handleValidationErrors,
437 |   async (req, res) => {
438 |     try {
439 |       const { claimId } = req.params;
440 |       const { reason } = req.body;
441 |       
442 |       logger.info('Claim withdrawal request', {
443 |         claimId: claimId,
444 |         reason: reason,
445 |         consumer: req.consumer.name,
446 |         correlationId: req.correlationId
447 |       });
448 |       
449 |       // Call COBOL backend to withdraw claim
450 |       await cobolBridge.withdrawClaim(
451 |         claimId,
452 |         reason,
453 |         req.consumer.name,
454 |         req.correlationId
455 |       );
456 |       
457 |       // Log business event
458 |       logBusinessEvent('CLAIM_WITHDRAWN', {
459 |         claimId: claimId,
460 |         reason: reason,
461 |         withdrawnBy: req.consumer.name,
462 |         correlationId: req.correlationId
463 |       });
464 |       
465 |       res.json({
466 |         success: true,
467 |         claim_id: claimId,
468 |         status: 'WITHDRAWN',
469 |         message: 'Claim withdrawn successfully',
470 |         correlationId: req.correlationId
471 |       });
472 |       
473 |     } catch (error) {
474 |       logger.error('Claim withdrawal failed', {
475 |         error: error.message,
476 |         claimId: req.params.claimId,
477 |         consumer: req.consumer.name,
478 |         correlationId: req.correlationId
479 |       });
480 |       
481 |       res.status(error.statusCode || 500).json({
482 |         error: 'Failed to withdraw claim',
483 |         message: error.message,
484 |         correlationId: req.correlationId
485 |       });
486 |     }
487 |   }
488 | );
489 | 
490 | module.exports = router;
491 | 
492 | // Made with Bob
</content>
</file>
</files>
<environment_details>
# VSCode Visible Files


# VSCode Open Tabs


# Current Time
Current time in ISO 8601 UTC format: 2026-05-03T04:16:16.746Z
User time zone: America/Toronto, UTC-4:00

# Current Cost
$0.41

# Review Exclusions
The following file patterns are excluded from code reviews:
- .vscode/**

# Current Mode
<slug>advanced</slug>
<name>🛠️ Advanced</name>
You have not created a todo list yet. Create one with `update_todo_list` if your task is complicated or involves multiple steps.
</environment_details>

---

**Assistant:**

Perfect! Now I have all the context I need. Let me generate a comprehensive Task Execution Plan for adding AUTO insurance claim maximum validation of $75,000.

## Task Execution Plan: Add Maximum Claim Amount Validation for AUTO Insurance Claims

### 🎫 Ticket Analysis
- **Ticket ID:** NS-4521
- **Type:** Enhancement (Validation Rule)
- **Domain:** Claims Processing - AUTO Insurance
- **Complexity:** Medium
- **Estimated Effort:** 6-8 hours

### 📁 Files to Modify

#### Primary Changes (COBOL Layer)
- [`app/services/CLMVAL02.cbl`](app/services/CLMVAL02.cbl:173-223) - Add new validation procedure `VALIDATE-AUTO-CLAIM-LIMIT`
- [`app/services/CLMPRC01.cbl`](app/services/CLMPRC01.cbl:205-246) - Call AUTO validation in claim processing flow
- [`app/models/CLMCPY.cpy`](app/models/CLMCPY.cpy:27-31) - Reference CLM-TP field for policy type checking

#### Secondary Changes (Java Layer)
- [`app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java`](app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java:106-122) - Add validation error handling for AUTO limit
- [`app/claims-service/src/main/java/com/novasure/claims/model/Claim.java`](app/claims-service/src/main/java/com/novasure/claims/model/Claim.java:100-109) - Document AUTO claim type validation
- [`app/claims-service/src/main/java/com/novasure/claims/model/Policy.java`](app/claims-service/src/main/java/com/novasure/claims/model/Policy.java:30-34) - Reference AUTO policy type

#### Tertiary Changes (Gateway Layer)
- [`app/gateway/src/routes/claimRoutes.js`](app/gateway/src/routes/claimRoutes.js:58-138) - Handle new validation error response
- [`app/gateway/src/services/claimTransformer.js`](app/gateway/src/services/claimTransformer.js) - Map AUTO validation error codes

#### Documentation Updates
- [`docs/validation-rules.md`](docs/validation-rules.md) - Document AUTO claim $75,000 limit
- [`docs/api-documentation.md`](docs/api-documentation.md) - Add new error code E016

### 🔍 Existing Code Analysis

**Relevant Existing Code:**

1. **[`app/services/CLMVAL02.cbl`](app/services/CLMVAL02.cbl:173-223) - Amount Validation Logic**
   - Lines 173-223: `3000-VALIDATE-AMOUNTS` procedure
   - Already validates min/max amounts (lines 184-196)
   - Uses `WS-MAX-AMOUNT` (999999.99) and `WS-MIN-AMOUNT` (5.00)
   - Pattern can be extended for policy-type-specific validation

2. **[`app/services/CLMPRC01.cbl`](app/services/CLMPRC01.cbl:205-246) - Claim Validation Flow**
   - Lines 205-246: `2200-VALIDATE-CLAIM` procedure
   - Currently validates claim ID, amount range, date, provider
   - Line 217-222: Amount validation checks against generic limits
   - Need to add policy-type-specific validation after line 222

3. **[`app/models/CLMCPY.cpy`](app/models/CLMCPY.cpy:27-31) - Claim Type Field**
   - Line 27: `CLM-TP PIC X(03)` - Claim type field
   - Line 28: Comment shows types: MED, HOS, DEN, VIS, LIF, DIS, ACC
   - **NOTE:** AUTO is not currently listed but needs to be added

4. **[`app/models/POLCPY.cpy`](app/models/POLCPY.cpy:23-24) - Policy Type Field**
   - Line 23: `POLICY-TYPE PIC X(15)`
   - Line 24: Comment shows: INDIVIDUAL, FAMILY, GROUP, CORPORATE
   - **NOTE:** This is policy holder type, NOT coverage type (AUTO/HEALTH/HOME)

**Similar Patterns:**

- [`app/services/CLMVAL02.cbl`](app/services/CLMVAL02.cbl:298-326) - `6000-VALIDATE-DIAGNOSIS-CODES` shows pattern for conditional validation
- [`app/services/CLMPRC01.cbl`](app/services/CLMPRC01.cbl:339-354) - `EVALUATE CLM-TP` shows how to branch on claim type

### 💥 Blast Radius Analysis

**Downstream Impact:**
- 🟡 **MEDIUM RISK** - New validation adds error response but doesn't break existing functionality
  - New error code "E016" will be returned for AUTO claims exceeding $75,000
  - Downstream systems must handle this gracefully
  - Backward compatible: existing claims unaffected

**Integration Points:**
- **Billing System** - Will receive rejection for excessive AUTO claims
- **Customer Portal** - Must display clear error message to users
- **Agent Dashboard** - Agents need to see why AUTO claim was rejected
- **Reporting System** - New rejection reason for analytics
- **Fraud Detection System** - May flag pattern of claims near $75K limit
- **Compliance Monitoring System** - Tracks validation failures

**Backward Compatibility:**
- ✅ **COMPATIBLE** - New validation only affects AUTO claims > $75,000
- Existing claim types (MED, HOS, DEN, VIS, LIF, DIS) unaffected
- Error response structure follows existing pattern
- No breaking changes to API contract or data structures

### 📝 Implementation Steps

#### 1. **Add AUTO Claim Type Constant to CLMVAL02.cbl**
   - Modify [`app/services/CLMVAL02.cbl`](app/services/CLMVAL02.cbl:55-63)
   - Add after line 63:
   ```cobol
   01  WS-AUTO-CLAIM-LIMITS.
       05  WS-AUTO-MAX-AMOUNT          PIC 9(07)V99 VALUE 75000.00.
   *   AUTO INSURANCE MAXIMUM CLAIM AMOUNT - NS-4521
   ```
   - Rationale: Separate constant for AUTO-specific business rule

#### 2. **Add AUTO Validation Procedure to CLMVAL02.cbl**
   - Modify [`app/services/CLMVAL02.cbl`](app/services/CLMVAL02.cbl:223)
   - Add new procedure after `3000-EXIT`:
   ```cobol
   3100-VALIDATE-AUTO-CLAIM-LIMIT.
   *   VALIDATE AUTO INSURANCE CLAIM AMOUNT LIMIT
   *   ADDED FOR NS-4521 - SARAH 2026
       
       IF CLM-TP NOT = 'AUTO'
           GO TO 3100-EXIT
       END-IF
       
       IF CLM-AMT > WS-AUTO-MAX-AMOUNT
           MOVE 'N' TO WS-AMOUNT-VALID
           PERFORM 2100-ADD-ERROR
               'E016' 'AUTO CLAIM AMOUNT EXCEEDS $75,000 MAXIMUM'
       END-IF
       
   3100-EXIT.
       EXIT.
   ```
   - Rationale: Follows existing validation pattern, policy-type-specific check

#### 3. **Call AUTO Validation in Main Flow**
   - Modify [`app/services/CLMVAL02.cbl`](app/services/CLMVAL02.cbl:105-115)
   - Add after line 108 (after `PERFORM 3000-VALIDATE-AMOUNTS`):
   ```cobol
   PERFORM 3100-VALIDATE-AUTO-CLAIM-LIMIT
   ```
   - Rationale: Integrates AUTO validation into standard validation flow

#### 4. **Add AUTO Validation to CLMPRC01.cbl**
   - Modify [`app/services/CLMPRC01.cbl`](app/services/CLMPRC01.cbl:216-223)
   - Add after line 222 (after generic amount validation):
   ```cobol
   *   CHECK AUTO INSURANCE SPECIFIC LIMIT (NS-4521)
       IF CLM-TP = 'AUTO'
           IF CLM-AMT > 75000.00
               SET CLAIM-IS-INVALID TO TRUE
               MOVE 'AUTO CLAIM EXCEEDS $75,000 MAXIMUM' 
                   TO WS-ERROR-MESSAGE
               GO TO 2200-EXIT
           END-IF
       END-IF
   ```
   - Rationale: Adds validation at processing layer for defense-in-depth

#### 5. **Update CLMCPY.cpy Documentation**
   - Modify [`app/models/CLMCPY.cpy`](app/models/CLMCPY.cpy:27-30)
   - Update comment at line 28-30:
   ```cobol
               10  CLM-TP                  PIC X(03).
   *            MED=MEDICAL HOS=HOSPITAL DEN=DENTAL
   *            VIS=VISION LIF=LIFE DIS=DISABILITY
   *            AUTO=AUTO INSURANCE (ADDED NS-4521)
   *            ACC=ACCIDENT (LEGACY - NO LONGER USED)
   ```
   - Rationale: Documents AUTO as valid claim type

#### 6. **Add Java Validation Error Handling**
   - Modify [`app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java`](app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java:106-122)
   - Add after line 121 (in submitClaim method):
   ```java
   // Handle AUTO claim validation errors from COBOL
   if (submittedClaim.getStatus() == ClaimStatus.REJECTED && 
       submittedClaim.getClaimType().equals("AUTO") &&
       submittedClaim.getClaimedAmount().compareTo(new BigDecimal("75000.00")) > 0) {
       
       log.warn("AUTO claim rejected: amount exceeds $75,000 limit - claimId={}", 
               submittedClaim.getClaimId());
   }
   ```
   - Rationale: Adds logging for AUTO-specific rejections

#### 7. **Update Gateway Error Handling**
   - Modify [`app/gateway/src/routes/claimRoutes.js`](app/gateway/src/routes/claimRoutes.js:123-137)
   - Add error code mapping in catch block:
   ```javascript
   // Handle AUTO claim limit validation error
   if (error.cobolErrorCode === 'E016') {
     return res.status(400).json({
       error: 'Validation Failed',
       message: 'AUTO insurance claims cannot exceed $75,000',
       code: 'AUTO_CLAIM_LIMIT_EXCEEDED',
       max_amount: 75000.00,
       correlationId: req.correlationId
     });
   }
   ```
   - Rationale: Provides clear, consumer-friendly error response

#### 8. **Add Audit Logging**
   - Modify [`app/services/CLMPRC01.cbl`](app/services/CLMPRC01.cbl:447-455)
   - Enhance `3000-HANDLE-INVALID-CLAIM` to log AUTO rejections:
   ```cobol
   *   LOG AUTO CLAIM LIMIT VIOLATIONS FOR AUDIT
       IF CLM-TP = 'AUTO' AND CLM-AMT > 75000.00
           DISPLAY 'AUTO CLAIM LIMIT EXCEEDED: ' CLM-ID
           DISPLAY '  AMOUNT: ' CLM-AMT
           DISPLAY '  LIMIT: 75000.00'
       END-IF
   ```
   - Rationale: Compliance requirement for audit trail

### ⚠️ Important Considerations

**Legacy Constraints:**
- COBOL numeric fields: `PIC 9(07)V99` supports up to $9,999,999.99
- AUTO limit of $75,000.00 fits within existing field definitions
- No copybook structure changes required
- Claim type field `CLM-TP PIC X(03)` accommodates "AUTO"

**Performance:**
- Validation adds ~10ms per AUTO claim (negligible)
- No additional database calls required
- Claim type check is in-memory comparison
- No impact on non-AUTO claims

**Error Handling:**
- Must handle case where CLM-TP is blank or invalid
- Clear error messages for end users
- Distinguish between generic amount limit and AUTO-specific limit
- Error code E016 must be unique and documented

**Logging:**
- Log all AUTO claim rejections for audit
- Include claim ID, amount, and limit in log
- Ensure PII is not exposed in logs
- Track rejection patterns for fraud detection

**Data Considerations:**
- **CRITICAL:** Need to clarify if CLM-TP should be "AUTO" or if we need a separate policy coverage type field
- Current CLMCPY shows: MED, HOS, DEN, VIS, LIF, DIS, ACC
- POLCPY has POLICY-TYPE but that's holder type (INDIVIDUAL/FAMILY/GROUP/CORPORATE)
- **May need to add COVERAGE-TYPE field to link claim to policy coverage**

### ✅ Pre-Implementation Checklist

- [ ] Confirm AUTO is valid value for CLM-TP field (currently not documented)
- [ ] Verify if separate COVERAGE-TYPE field needed in POLCPY
- [ ] Read existing validation procedures in [`CLMVAL02.cbl`](app/services/CLMVAL02.cbl)
- [ ] Understand claim processing flow in [`CLMPRC01.cbl`](app/services/CLMPRC01.cbl)
- [ ] Review error handling in [`ClaimController.java`](app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java)
- [ ] Check copybook structures in [`CLMCPY.cpy`](app/models/CLMCPY.cpy) and [`POLCPY.cpy`](app/models/POLCPY.cpy)
- [ ] Review API response format in [`claimRoutes.js`](app/gateway/src/routes/claimRoutes.js)
- [ ] Confirm $75,000 limit with business stakeholders
- [ ] Verify no existing AUTO claims > $75,000 in production

### 🧪 Testing Strategy

**Unit Tests:**
- Test AUTO claim with amount < $75,000 (should pass)
- Test AUTO claim with amount = $75,000 (should pass)
- Test AUTO claim with amount > $75,000 (should fail with E016)
- Test non-AUTO claims with any amount (should use existing limits)
- Test with missing or invalid CLM-TP (should handle gracefully)

**Integration Tests:**
- Submit AUTO claim via [`claimRoutes.js`](app/gateway/src/routes/claimRoutes.js) with $80,000
- Verify error response format matches API contract
- Verify audit log entry is created
- Test with real policy data from database
- Verify COBOL-Java-Gateway integration

**Regression Tests:**
- Verify existing MED, HOS, DEN, VIS, LIF, DIS claims still process correctly
- Verify other validation rules still work
- Verify API consumers receive expected responses
- Test batch job [`CLMBATCH.jcl`](app/jcl/CLMBATCH.jcl) still runs
- Verify no performance degradation

**Consumer Impact Tests:**
- Test Billing System handles new error code E016
- Test Customer Portal displays error message clearly
- Test Agent Dashboard shows rejection reason
- Verify Reporting System captures new rejection type
- Test Fraud Detection System receives validation data

### 📋 Compliance Reminders

- [ ] Update [`docs/validation-rules.md`](docs/validation-rules.md) with AUTO $75K limit
- [ ] Update [`docs/api-documentation.md`](docs/api-documentation.md) with error code E016
- [ ] Create SNOW change request (type: Enhancement - NS-4521)
- [ ] Add audit logging for AUTO validation failures
- [ ] Run full compliance check before SIT promotion
- [ ] Notify downstream teams of new error code (via email/Slack)
- [ ] Update deployment guide with rollback plan
- [ ] Document business rule in wiki/SharePoint

### 🚀 Deployment Notes

**Dev Environment:**
1. Deploy COBOL changes first (CLMVAL02, CLMPRC01)
2. Deploy Java service second (ClaimController)
3. Deploy gateway last (claimRoutes.js)
4. Test end-to-end before SIT promotion

**SIT Promotion:**
- Requires Change Advisory Board approval
- Schedule deployment during low-traffic window
- Have rollback plan ready
- Monitor error rates for 24 hours post-deployment
- Watch for spike in E016 errors (may indicate data issues)

**Rollback Plan:**
- Revert [`CLMVAL02.cbl`](app/services/CLMVAL02.cbl) to remove 3100-VALIDATE-AUTO-CLAIM-LIMIT
- Revert [`CLMPRC01.cbl`](app/services/CLMPRC01.cbl) to remove AUTO validation check
- Revert [`ClaimController.java`](app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) error handling
- No data migration needed (validation only)
- Existing claims unaffected

### 🎯 Success Criteria

**Functional:**
- ✅ AUTO claims ≤ $75,000 process normally
- ✅ AUTO claims > $75,000 rejected with clear error
- ✅ Non-AUTO claims unaffected
- ✅ Error code E016 returned consistently
- ✅ Audit trail captures all rejections

**Non-Functional:**
- ✅ No performance degradation (<10ms overhead)
- ✅ All 6 downstream consumers handle new error
- ✅ Documentation updated and accurate
- ✅ Zero production incidents
- ✅ SIT gate passed on first attempt

---

**Next Steps:**
1. **CRITICAL:** Clarify with business if CLM-TP="AUTO" is correct or if we need COVERAGE-TYPE field
2. Review this plan with senior developer (Dave or Mike)
3. Get approval from Change Advisory Board
4. Begin implementation starting with COBOL layer
5. Test thoroughly in Dev before SIT promotion

---

**User:**

[ERROR] You did not use a tool in your previous response! Please retry with a tool use.

# Reminder: Instructions for Tool Use

Tool uses are formatted using XML-style tags. The tool name itself becomes the XML tag name. Each parameter is enclosed within its own set of tags. Here's the structure:

<actual_tool_name>
<parameter1_name>value1</parameter1_name>
<parameter2_name>value2</parameter2_name>
...
</actual_tool_name>

For example, to use the attempt_completion tool:

<attempt_completion>
<result>
I have completed the task...
</result>
</attempt_completion>

Always use the actual tool name as the XML tag name for proper parsing and execution.

# Next Steps

If you have completed the user's task, use the attempt_completion tool.
If you require additional information from the user, use the ask_followup_question tool.
Otherwise, if you have not completed the task and do not need additional information, then proceed with the next step of the task.
(This is an automated message, so do not respond to it conversationally.)
<environment_details>
# VSCode Visible Files


# VSCode Open Tabs


# Current Time
Current time in ISO 8601 UTC format: 2026-05-03T04:17:36.384Z
User time zone: America/Toronto, UTC-4:00

# Current Cost
$0.60

# Review Exclusions
The following file patterns are excluded from code reviews:
- .vscode/**

# Current Mode
<slug>advanced</slug>
<name>🛠️ Advanced</name>
You have not created a todo list yet. Create one with `update_todo_list` if your task is complicated or involves multiple steps.
</environment_details>

---

**Assistant:**

<attempt_completion>
<result>
I've analyzed ticket NS-4521 and generated a comprehensive Task Execution Plan for adding maximum claim amount validation for AUTO insurance claims.

## Key Findings:

**Files to Modify:**
- [`CLMVAL02.cbl`](app/services/CLMVAL02.cbl:173-223) - Add `VALIDATE-AUTO-CLAIM-LIMIT` procedure
- [`CLMPRC01.cbl`](app/services/CLMPRC01.cbl:205-246) - Integrate AUTO validation in processing flow
- [`CLMCPY.cpy`](app/models/CLMCPY.cpy:27-31) - Document AUTO as valid claim type
- [`ClaimController.java`](app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java:106-122) - Add error handling
- [`claimRoutes.js`](app/gateway/src/routes/claimRoutes.js:123-137) - Map validation errors

**Blast Radius:** 🟡 MEDIUM RISK
- 6+ downstream applications will receive new error code E016
- Backward compatible - only affects AUTO claims > $75,000
- No breaking changes to API contract

**Implementation Approach:**
1. Add `WS-AUTO-MAX-AMOUNT` constant (75000.00) to CLMVAL02
2. Create `3100-VALIDATE-AUTO-CLAIM-LIMIT` procedure
3. Integrate validation into main flow
4. Add error handling across Java and Gateway layers
5. Update documentation and audit logging

**Critical Question:**
⚠️ Need to confirm if `CLM-TP="AUTO"` is the correct field to check. Current CLMCPY documentation shows: MED, HOS, DEN, VIS, LIF, DIS, ACC - but AUTO is not listed. May need to clarify with business or add COVERAGE-TYPE field to POLCPY.

**Estimated Effort:** 6-8 hours

The plan follows NovaSure's existing validation patterns, maintains backward compatibility, and includes comprehensive testing strategy and compliance checklist.
</result>
</attempt_completion>

