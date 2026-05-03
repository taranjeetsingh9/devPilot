--after first session failed to generate java microservices used this 2nd or 3rd session for generating the microservices.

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