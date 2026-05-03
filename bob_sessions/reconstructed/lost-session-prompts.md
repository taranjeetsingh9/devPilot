# Lost Session Prompts (Initial DevPilot Setup)

- Have to drop initial idea of python codebase, as still most of financial insitutions, insurance companies, ATMs, etc. are still using legacy systems with Cobol, PL/I and other.
- Generate COBOL/JCL legacy insurance system
- Create Node.js gateway layer
- Build Java Spring Boot services
- Simulate enterprise messy architecture
- Add realistic inter-service dependencies
- Create sample claims processing flows
- prompts are prepared with the reference from online prompt guidance and awesome-prompt library.

# DevPilot - Initial Setup Prompts

This document contains the five foundational prompts used to build the DevPilot hackathon project for NovaSure Insurance.

---

## Prompt 1: Initial Python Codebase Creation

I am building a hackathon project called DevPilot for an 
enterprise insurance company called "NovaSure Insurance".

Please create the following files with realistic, messy, 
legacy-style Python code that looks like it was written by 
multiple developers over several years with inconsistent 
style, poor variable names, hardcoded values, leftover TODO 
comments from developers who have left the team, and 
minimal documentation:

1. app/models/claim.py
- Claim and Policy models
- Poor variable names like c, amt, dt, tp
- Minimal comments

2. app/services/claim_service.py
- Core claim processing and approval logic
- Overly complex, doing too many things in one class
- At least 3 TODO comments referencing old developers or 
  old JIRA tickets
- Hardcoded business rules with no explanation

3. app/api/claim_api.py
- API endpoints consumed by these 6 downstream applications:
  BillingSystem, FraudDetection, PolicyManagement, 
  CustomerPortal, ReportingEngine, ComplianceChecker
- A health check endpoint called get_api_health()
- Comments showing which app consumes which endpoint

4. app/utils/validator.py
- Validation utilities for claims and policies
- Some missing validations with JIRA ticket references
- Inconsistent coding style

5. docs/README_OLD.md
- Intentionally outdated documentation
- Last updated March 2022
- Vague instructions like "ask Dave for details"
- Missing critical information about endpoints and setup

6. app/logs/api_health_log.json
- API health logs for today dated 2026-05-02
- Timestamps spread throughout the day from 08:00 to 16:00
- All green, healthy response times under 200ms
- Zero errors, 99.97% uptime
- Endpoints: /submit_claim, /get_claim_status, /get_api_health

Make it look like a real legacy enterprise codebase that a 
new developer would struggle to understand without AI help.
Create all files directly in the project.

---

## Prompt 2: Project Rules File Creation

Please write the content for our project rules file at 
.bob/rules/devpilot.md

This file is Bob's permanent memory and context for the 
DevPilot project. It should tell Bob everything it needs 
to know about what we are building, how to behave, and 
what conventions to follow.

Here is the full context for the project:

PROJECT NAME: DevPilot
TAGLINE: The AI-Powered Enterprise Developer Workspace Companion

WHAT WE ARE BUILDING:
DevPilot is a hackathon project built on IBM Bob that solves 
a real problem experienced by enterprise developers at large 
organizations like insurance companies, banks, and telecoms.

THE PROBLEM DEVPILOT SOLVES:
When a developer joins a new enterprise team they face these 
painful problems every single day:

1. They get a ticket assigned but don't know if code already 
exists, which files to touch, or where to start

2. They don't know what system access they need or how to 
promote changes from Dev to SIT environment — this knowledge 
lives in someone's head or a stale wiki

3. They sit through irrelevant meetings because they don't 
know which one involves their application. The one meeting 
that matters — they miss it.

4. They finish coding and realize they forgot to update docs, 
create a SNOW change request, or follow compliance steps — 
change gets rejected at SIT gate

5. Documentation is always outdated. Nobody has time to 
update it. New developers build wrong mental models from 
stale docs.

6. Another team's application breaks and they call your 
developer because your app provides their API. Developer 
spends 2 hours investigating only to find it had nothing 
to do with their code. Sprint time wasted.

THE SEVEN PILLARS OF DEVPILOT:
Pillar 1 - Task Intelligence
Paste a ticket, Bob analyzes the repo and generates a 
personalized Task Execution Plan showing which files to 
touch, what code exists, and what the blast radius is

Pillar 2 - Access and Environment Guide  
Based on the task, generates exactly what access is needed 
and a step by step Dev to SIT promotion guide specific to 
the type of change

Pillar 3 - Compliance Guardian
When developer signals they are done, runs a full compliance 
scan and produces Green/Yellow/Red status on every required 
step before SIT promotion

Pillar 4 - Doc Auto-Updater
Developer types "update docs" and Bob reads what changed, 
rewrites affected documentation sections, and asks where 
to push it — SharePoint, Confluence, or local

Pillar 5 - API Impact and Blame Deflector
When another team reports an incident involving your API, 
Bob checks health logs, response times, error rates, and 
recent changes then generates a professional Incident 
Impact Report proving whether your API is the cause or not

Pillar 6 - Smart To-Do and Deadline Tracker
One unified dashboard for all tasks, deadlines, compliance 
steps, and meeting action items so nothing falls through 
the cracks

Pillar 7 - Meeting Intelligence Agent
Bob reads the meeting agenda, determines if your application 
is involved, attends on your behalf if not, monitors the 
transcript in real time, notifies you the moment your 
application is mentioned, and captures action items 
automatically after the meeting

THE FICTIONAL COMPANY WE ARE BUILDING AGAINST:
Company Name: NovaSure Insurance
Type: Large enterprise insurance company running legacy 
mainframe systems
Tech Stack: COBOL, JCL, legacy enterprise patterns
The codebase is messy, written by multiple developers over 
many years, poorly documented, with inconsistent style

IBM TOOLS USED:
- IBM Bob IDE: Core brain — analyzes repo, generates plans, 
  runs compliance, executes slash commands
- watsonx.ai Granite: Meeting intelligence, incident pattern 
  analysis, documentation summarization  
- watsonx Orchestrate: Automation — SNOW requests, SharePoint 
  pushes, incident reports, notifications

HOW BOB SHOULD BEHAVE IN THIS PROJECT:
- Always think like a senior enterprise developer who 
  understands legacy systems
- When analyzing code always consider downstream impact — 
  6 other applications consume NovaSure APIs
- When generating documentation always write for two 
  audiences: junior developers who are new and senior 
  developers who need technical depth
- When running compliance checks always reference the 
  NovaSure compliance checklist defined in the skills files
- Always be specific — reference actual file names, actual 
  line numbers, actual function names from the codebase
- Never give generic advice — every response should be 
  tied to the actual NovaSure Insurance codebase
- When developer says "update docs" trigger the Doc 
  Auto-Updater skill
- When developer pastes a ticket trigger the Task 
  Intelligence skill
- When developer says "compliance check" trigger the 
  Compliance Guardian skill
- When developer pastes an incident report trigger the 
  API Blame Deflector skill

PROJECT STRUCTURE:
.bob/rules/devpilot.md — this file, Bob's permanent memory
.bob/skills/ — individual skill definitions for each pillar
app/api/ — API layer COBOL programs
app/services/ — Business logic COBOL programs  
app/models/ — Data models and copybooks
app/utils/ — Validation and utility programs
app/jcl/ — JCL job definitions for mainframe execution
app/logs/ — API health and transaction logs
docs/ — Documentation (intentionally outdated)
tests/ — Test cases
bob_sessions/ — Exported Bob task session reports for judges

Write this as a well structured markdown file that Bob 
will read as its project bible. Make it clear, organized, 
and comprehensive. This is the most important file in 
the entire project.

---

## Prompt 3: COBOL Legacy Codebase Creation

You are now building the NovaSure Insurance legacy codebase 
as defined in our project rules file at .bob/rules/devpilot.md

Please create a realistic, complex, messy legacy enterprise 
insurance codebase using COBOL and JCL. This codebase should 
look like it was built over 15+ years by different developers 
with different coding styles, some who have left the company.

Create the following files:

1. app/models/CLMCPY.cpy
A COBOL copybook defining claim and policy data structures.
Make it complex with nested structures, cryptic field names 
like CLM-AMT, POL-TP, CLMT-DT. Include outdated comments 
referencing systems that no longer exist.

2. app/models/POLCPY.cpy  
A COBOL copybook for policy structures. Different naming 
convention than CLMCPY.cpy because it was written by a 
different developer in a different decade.

3. app/services/CLMPRC01.cbl
The core claim processing COBOL program. Make it very 
complex with:
- At least 400 lines
- Multiple nested perform loops
- Hardcoded business rules with no explanation
- At least 5 TODO comments from developers named Dave, 
  Mike, and Sarah who have left the team
- References to old JIRA tickets like NS-2891, NS-1204
- Some dead code that nobody removed
- Inconsistent paragraph naming conventions
- A critical validation section that is incomplete
- Comments in mixed English and abbreviations

4. app/services/CLMVAL02.cbl
A claim validation COBOL program that partially overlaps 
with CLMPRC01.cbl because two developers built them 
independently. Make it clear they did not coordinate.
Include references to a system called LEGASYS that was 
decommissioned in 2019 but the code was never cleaned up.

5. app/api/CLMAPI.cbl
The API interface COBOL program consumed by these 6 
downstream applications:
- BillingSystem
- FraudDetection  
- PolicyManagement
- CustomerPortal
- ReportingEngine
- ComplianceChecker
Include a health check section. Make it clear which 
paragraph handles which downstream consumer. Add a 
comment block at the top showing the API contract 
that is 3 versions out of date.

6. app/utils/CLMUTL.cbl
Utility and validation functions. Mix of useful and 
completely obsolete functions that nobody removed. 
Include a currency conversion table that stops at 2021 
rates because nobody updated it. Reference a validation 
framework called VALFRAME that was replaced in 2020.

7. app/jcl/RUNCLAIM.jcl
A JCL job that runs the claim processing batch job. 
Include:
- Multiple job steps
- References to datasets that may or may not exist
- A commented out step that says "DO NOT REMOVE - Dave 2019"
- Outdated REGION and TIME parameters
- A note saying SIT uses different dataset names but 
  nobody documented what they are

8. app/jcl/CLMBATCH.jcl  
A nightly batch processing JCL job. Make it complex 
with conditional steps, restart logic, and a comment 
saying the restart logic has never actually been tested.

9. docs/README_OLD.md
Intentionally terrible documentation:
- Last updated March 2022
- Says "ask Dave for SIT details" (Dave left in 2023)
- Missing critical API endpoint information
- Wrong environment details
- A section that just says "TBD" from 2021
- References a setup guide that no longer exists

10. app/logs/api_health_log.json
API health logs for today 2026-05-02 showing:
- Timestamps from 08:00 to 16:00
- All endpoints healthy
- Response times under 200ms
- Zero errors
- 99.97% uptime
- Endpoints: /submit_claim, /get_claim_status, 
  /get_api_health, /get_policy_details
- Include a summary block at the bottom

Make everything feel authentically painful to work with. 
A new developer should look at this codebase and feel 
completely lost. That is the point — DevPilot exists 
to solve exactly this problem.

Create all files directly in the project at the 
correct folder paths.

---

## Prompt 4: Modern Technology Layer Creation

Based on our DevPilot project rules in .bob/rules/devpilot.md 
and the existing NovaSure Insurance COBOL codebase, please 
create the modern technology layer that wraps the legacy 
mainframe system.

This represents NovaSure's modernization effort started 
in 2023 — they are using the strangler fig pattern to 
gradually replace COBOL with modern services while keeping 
the mainframe running.

PART 1: Node.js/Express API Gateway
Create these files in app/gateway/:

app/gateway/package.json
- Express, jsonwebtoken, express-rate-limit, winston, 
  axios, helmet, cors, dotenv dependencies
- Scripts for start, dev, test

app/gateway/src/server.js
- Express server setup
- JWT middleware
- Rate limiting per consumer (BillingSystem gets higher 
  limits than CustomerPortal)
- Request logging with winston
- Routes mounting
- Error handling middleware
- Graceful shutdown handling
- Health check endpoint
- CORS configured for NovaSure internal domains only

app/gateway/src/routes/claimRoutes.js
- POST /api/v2/claims/submit
- GET /api/v2/claims/:claimId/status  
- GET /api/v2/claims/:claimId/history
- PUT /api/v2/claims/:claimId/escalate
- POST /api/v2/claims/bulk-submit
- DELETE /api/v2/claims/:claimId/withdraw
Each route should have comments showing which downstream 
consumer primarily uses it

app/gateway/src/routes/policyRoutes.js
- GET /api/v2/policies/:policyId
- GET /api/v2/policies/:policyId/claims
- POST /api/v2/policies/:policyId/validate
- GET /api/v2/policies/search
- PUT /api/v2/policies/:policyId/update-coverage

app/gateway/src/routes/healthRoutes.js
- GET /health - basic health
- GET /health/detailed - full system health including 
  COBOL backend status, Spring Boot status, DB status
- GET /health/consumers - status of all 6 downstream 
  consumers and their last successful call

app/gateway/src/middleware/auth.js
- JWT validation
- Consumer identification from JWT claims
- Different permission levels per consumer
- BillingSystem and ComplianceChecker get admin access
- CustomerPortal gets read-only access
- Audit logging of every authenticated request
- Token refresh logic
- Blacklisted token checking

app/gateway/src/middleware/rateLimiter.js
- Different rate limits per consumer
- BillingSystem: 1000 req/min
- FraudDetection: 500 req/min  
- PolicyManagement: 300 req/min
- CustomerPortal: 100 req/min
- ReportingEngine: 200 req/min
- ComplianceChecker: 150 req/min
- Sliding window algorithm
- Rate limit headers in response
- Alert when consumer hits 80% of limit

app/gateway/src/middleware/logger.js
- Winston logger configuration
- Different log levels per environment
- Structured JSON logging
- Request/response logging with timing
- Sensitive data masking (policy numbers, claim amounts)
- Log rotation configuration
- Correlation ID for request tracing

app/gateway/src/services/cobolBridge.js
- Simulates calling COBOL backend
- Transforms modern JSON requests to COBOL-friendly format
- Handles COBOL response parsing
- Circuit breaker pattern for COBOL unavailability
- Retry logic with exponential backoff
- Timeout handling (COBOL can be slow)
- Mock responses for when COBOL is in batch window
- Add realistic comments about COBOL quirks like 
  "COBOL returns packed decimal, need to convert"

app/gateway/src/services/claimTransformer.js
- Transforms between modern REST format and legacy format
- Handles date format differences (COBOL uses YYYYMMDD)
- Currency conversion and formatting
- Claim status code mapping (COBOL uses codes like 
  'A' for approved, 'R' for rejected)
- Policy type mapping
- Error code translation
- Add comments about format inconsistencies discovered 
  over time like "COBOL truncates names at 30 chars"

app/gateway/src/config/consumerConfig.js
- Configuration for all 6 downstream consumers
- Their allowed endpoints
- Their rate limits
- Their notification preferences
- Contact information for their teams
- SLA requirements per consumer
- Add realistic comments about each consumer team

PART 2: Java Spring Boot Claims Microservice
Create these files in app/claims-service/:

app/claims-service/pom.xml
- Spring Boot 3.2
- Spring Web, Spring Data JPA, Spring Security
- Spring Events, Spring Actuator
- Lombok, MapStruct
- H2 for demo, PostgreSQL driver
- SpringDoc OpenAPI for documentation

app/claims-service/src/main/resources/application.yml
- Server port 8081
- H2 console enabled for demo
- Actuator endpoints exposed
- Logging levels
- Custom NovaSure properties
- COBOL integration timeout settings
- Audit settings

app/claims-service/src/main/java/com/novasure/claims/ClaimsApplication.java
- Spring Boot main class
- Enable scheduling
- Enable async
- Add startup banner saying NovaSure Claims Service v2.3.1

app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java
- REST controller with full OpenAPI annotations
- POST /claims - submit new claim
- GET /claims/{id} - get claim details
- PUT /claims/{id}/approve - approve claim (admin only)
- PUT /claims/{id}/reject - reject claim with reason
- PUT /claims/{id}/escalate - escalate to senior adjuster
- GET /claims/pending - get all pending claims
- GET /claims/stats - get processing statistics
- POST /claims/{id}/documents - attach documents
- GET /claims/{id}/audit-trail - full audit history

app/claims-service/src/main/java/com/novasure/claims/service/ClaimOrchestrationService.java
- Core orchestration logic
- Coordinates between COBOL backend and modern services
- Implements NovaSure business rules
- Fraud check integration
- Auto-approval logic for small claims under $500
- Escalation rules for claims over $50,000
- SLA tracking and breach alerting
- Batch processing coordination with COBOL

app/claims-service/src/main/java/com/novasure/claims/service/CobolIntegrationService.java
- Handles all communication with COBOL backend
- Retry logic
- Circuit breaker
- Response caching for expensive COBOL calls
- Add detailed comments about COBOL integration 
  challenges discovered over time

app/claims-service/src/main/java/com/novasure/claims/model/Claim.java
- JPA entity
- All claim fields matching COBOL copybook structure
- Validation annotations
- Audit fields (createdBy, modifiedBy, timestamps)
- Status enum
- Type enum matching COBOL type codes

app/claims-service/src/main/java/com/novasure/claims/model/Policy.java
- JPA entity for policy
- Relationship to claims
- Coverage details
- Premium calculation fields

app/claims-service/src/main/java/com/novasure/claims/model/ClaimStatus.java
- Enum mapping COBOL status codes to modern values
- PENDING, UNDER_REVIEW, APPROVED, REJECTED, 
  ESCALATED, WITHDRAWN, PAID
- Each with COBOL code and description

app/claims-service/src/main/java/com/novasure/claims/repository/ClaimRepository.java
- JPA repository
- Custom queries for business use cases
- Find pending claims over SLA threshold
- Find claims by policy and date range
- Find escalated claims by adjuster
- Statistics queries

app/claims-service/src/main/java/com/novasure/claims/event/ClaimEventPublisher.java
- Spring event publisher
- Events: ClaimSubmitted, ClaimApproved, ClaimRejected, 
  ClaimEscalated, ClaimPaid
- Each event triggers notifications to relevant consumers
- Add comments about which consumer listens to which event

app/claims-service/src/main/java/com/novasure/claims/event/ClaimProcessedEvent.java
- Event model
- Claim details
- Processing metadata
- Timestamp and correlation ID

app/claims-service/src/main/java/com/novasure/claims/audit/AuditService.java
- Full audit trail for every claim action
- Who did what and when
- Before and after values for changes
- Compliance-friendly audit format
- Required for NovaSure regulatory reporting

app/claims-service/src/main/java/com/novasure/claims/config/SecurityConfig.java
- Spring Security configuration
- Role-based access control
- ADMIN role for approvals and rejections
- ADJUSTER role for processing
- VIEWER role for read-only
- API key authentication for service-to-service calls

app/claims-service/src/main/java/com/novasure/claims/config/CobolConfig.java
- Configuration for COBOL backend connection
- Timeout settings
- Retry configuration
- Circuit breaker thresholds
- Batch window schedule (when COBOL is unavailable)
- Add comments about why these values were chosen 
  based on painful production experience

Make all code deeply functional, realistic, and 
enterprise-grade. This is not a demo skeleton — 
this is real production code that happens to be 
used in a hackathon demo. Every class should have 
real logic, real error handling, and real comments 
that tell the story of an enterprise development team.

---

## Prompt 5: Java Spring Boot Service Completion

Based on our DevPilot project rules in .bob/rules/devpilot.md 
and the existing NovaSure Insurance codebase, create the 
Java Spring Boot Claims Microservice at app/claims-service/

This represents NovaSure's modern Java layer that orchestrates 
between the Node.js gateway and the legacy COBOL mainframe.

Create these files:

1. app/claims-service/pom.xml
Spring Boot 3.2, Spring Web, Spring Data JPA, Spring 
Security, Spring Events, Spring Actuator, Lombok, 
MapStruct, H2 for demo, PostgreSQL driver, SpringDoc 
OpenAPI. Include NovaSure company details in the POM.

2. app/claims-service/src/main/resources/application.yml
Server port 8081, H2 console enabled, actuator endpoints 
exposed, logging levels, custom NovaSure properties, 
COBOL integration timeout settings, JWT settings, 
audit configuration.

3. app/claims-service/src/main/java/com/novasure/claims/ClaimsApplication.java
Main Spring Boot class, enable scheduling and async, 
custom startup banner showing:
NovaSure Claims Service v2.3.1
Connecting to COBOL backend...
6 downstream consumers registered

4. app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java
Full REST controller with OpenAPI annotations:
- POST /claims - submit new claim
- GET /claims/{id} - get claim with full details
- PUT /claims/{id}/approve - admin only
- PUT /claims/{id}/reject - with mandatory reason
- PUT /claims/{id}/escalate - to senior adjuster
- GET /claims/pending - all pending with SLA status
- GET /claims/stats - processing statistics
- POST /claims/{id}/documents - attach supporting docs
- GET /claims/{id}/audit-trail - full compliance history
Each endpoint should have realistic business validation,
error handling, and OpenAPI documentation.

5. app/claims-service/src/main/java/com/novasure/claims/service/ClaimOrchestrationService.java
Core business logic:
- Auto-approval for claims under $500 (NovaSure policy)
- Mandatory manual review for claims over $50,000
- Fraud check integration before processing
- SLA tracking - standard 5 days, urgent 24 hours
- Escalation rules with notification logic
- Batch coordination with COBOL nightly job
- Add realistic comments about business rules that 
  were added over the years with JIRA references

6. app/claims-service/src/main/java/com/novasure/claims/service/CobolIntegrationService.java
Handles all COBOL communication:
- Retry with exponential backoff
- Circuit breaker (open after 5 failures)
- Response caching for expensive calls
- Batch window awareness (2-4 AM unavailable)
- Detailed comments about COBOL quirks discovered 
  in production like packed decimal issues, 
  30 char name truncation, YYYYMMDD dates

7. app/claims-service/src/main/java/com/novasure/claims/model/Claim.java
Full JPA entity:
- All fields matching COBOL copybook CLMCPY.cpy
- JSR-303 validation annotations
- Audit fields with @CreatedBy @ModifiedBy
- ClaimStatus and ClaimType enums
- Relationship to Policy entity
- Calculated fields like isOverSLA(), requiresEscalation()

8. app/claims-service/src/main/java/com/novasure/claims/model/Policy.java
JPA entity for NovaSure policies:
- Policy number in NovaSure format
- Coverage types: HEALTH, AUTO, HOME, LIFE
- Premium calculation fields
- One to many relationship with claims
- Policy validation business rules

9. app/claims-service/src/main/java/com/novasure/claims/model/ClaimStatus.java
Enum with COBOL code mapping:
- PENDING (COBOL: P)
- UNDER_REVIEW (COBOL: U)  
- APPROVED (COBOL: A)
- REJECTED (COBOL: R)
- ESCALATED (COBOL: E)
- WITHDRAWN (COBOL: W)
- PAID (COBOL: X)
Each with description and whether it is a terminal state

10. app/claims-service/src/main/java/com/novasure/claims/repository/ClaimRepository.java
JPA repository with custom queries:
- Find pending claims exceeding SLA threshold
- Find claims by policy and date range
- Find escalated claims by adjuster ID
- Monthly statistics by claim type
- Fraud flagged claims requiring review
- Claims approaching SLA breach in next 24 hours

11. app/claims-service/src/main/java/com/novasure/claims/event/ClaimEventPublisher.java
Spring event publisher:
- ClaimSubmitted event -> notifies FraudDetection
- ClaimApproved event -> notifies BillingSystem
- ClaimRejected event -> notifies CustomerPortal
- ClaimEscalated event -> notifies PolicyManagement
- ClaimPaid event -> notifies ReportingEngine
- Add comments about which consumer listens and why

12. app/claims-service/src/main/java/com/novasure/claims/event/ClaimProcessedEvent.java
Event model with:
- Claim snapshot at time of event
- Processing metadata
- Correlation ID for request tracing
- Timestamp and processing duration
- Consumer notification list

13. app/claims-service/src/main/java/com/novasure/claims/audit/AuditService.java
Full compliance audit trail:
- Every claim action logged with before/after values
- Who did what and when with IP address
- Immutable audit records
- Regulatory reporting format
- 7 year retention policy comment
- Integration with NovaSure compliance system

14. app/claims-service/src/main/java/com/novasure/claims/config/SecurityConfig.java
Spring Security:
- Role based access: ADMIN, ADJUSTER, VIEWER, SERVICE
- API key auth for service to service calls
- JWT validation matching Node.js gateway tokens
- Method level security annotations
- CORS for NovaSure internal domains

15. app/claims-service/src/main/java/com/novasure/claims/config/CobolConfig.java
COBOL backend configuration:
- Connection timeout: 10 seconds
- Read timeout: 30 seconds (COBOL is slow)
- Circuit breaker: opens after 5 failures
- Retry: 3 attempts with exponential backoff
- Batch window: 02:00-04:00 EST daily
- Add comments explaining why each value was chosen 
  based on painful production incidents with dates 
  like "Increased timeout after incident INC-20241103"

Make all 15 files deeply functional with real business 
logic, real error handling, and realistic enterprise 
comments. This is production-grade NovaSure Insurance 
code, not demo skeletons.

---

## Prompt 6: Architecture Documentation

Please complete the ARCHITECTURE.md file in the 
root of the devpilot project.

Based on what you know from devpilot.md, create 
a concise architecture document covering:

1. NovaSure Insurance 3-tier architecture overview
2. Simple ASCII diagram showing:
   6 consumers → Node.js Gateway → Spring Boot → COBOL
3. Technology stack per layer
4. Key enterprise patterns used
5. How DevPilot's 7 pillars map to this architecture

Maximum 150 lines. Concise and clean.

---

*Document Purpose: This file preserves the exact prompts used to build the DevPilot project for hackathon judges to review the project's development process.*
