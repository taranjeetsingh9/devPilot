# Access and Environment Guide Skill

## Pillar 2: Access and Environment Guide - Navigate System Access and Promotions

---

## 🎯 Purpose

When a developer needs to implement changes, this skill provides:
- Exact system access requirements based on the files they need to modify
- Step-by-step guide to promote changes from Dev → SIT → Production
- Environment-specific configuration details
- Type-of-change specific guidance

This eliminates the confusion around "what access do I need?" and "how do I promote this to SIT?" that wastes hours of developer time.

---

## 🔐 Access Requirements by Technology Stack

### COBOL Mainframe Access

**Required for:** Changes to [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl), [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl), [`CLMUTL.cbl`](../../app/utils/CLMUTL.cbl)

#### System Access Needed:
1. **TSO/ISPF Access**
   - Request via: ServiceNow → "Mainframe Access Request"
   - Access Level: Developer (READ/WRITE to DEV libraries)
   - Approval: Manager + Mainframe Security Team
   - Turnaround: 2-3 business days

2. **COBOL Development Libraries**
   - `DEV.COBOL.SOURCE` - Source code library
   - `DEV.COBOL.COPYLIB` - Copybook library
   - `DEV.COBOL.LOADLIB` - Compiled load modules
   - Request via: Email to mainframe-admin@novasure.com

3. **JCL Execution Access**
   - Required to run: [`RUNCLAIM.jcl`](../../app/jcl/RUNCLAIM.jcl), [`CLMBATCH.jcl`](../../app/jcl/CLMBATCH.jcl)
   - Access Level: SUBMIT authority on DEV job class
   - Request via: ServiceNow → "JCL Execution Access"
   - Approval: Mainframe Operations Team

4. **CICS Region Access (if API changes)**
   - DEV CICS Region: `CICSD01`
   - Transaction ID: `CLMA` (for [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl))
   - Request via: ServiceNow → "CICS Access Request"
   - Approval: CICS Administrator

5. **DB2 Database Access**
   - Database: `DEVDB2`
   - Schema: `CLAIMS_DEV`
   - Access Level: SELECT, INSERT, UPDATE (no DELETE)
   - Request via: ServiceNow → "DB2 Access Request"
   - Approval: DBA Team

#### Tools Required:
- **IBM Personal Communications** (3270 emulator)
- **File Master** (for viewing/editing datasets)
- **Endevor** (source control for mainframe)
  - Access to: `DEV` stage, `CLAIMS` subsystem
  - Request via: Email to endevor-admin@novasure.com

#### Environment Variables:
```jcl
//JOBLIB   DD DSN=DEV.COBOL.LOADLIB,DISP=SHR
//STEPLIB  DD DSN=DEV.CICS.LOADLIB,DISP=SHR
//SYSPRINT DD SYSOUT=*
//SYSOUT   DD SYSOUT=*
```

---

### Java Spring Boot Access

**Required for:** Changes to [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java), [`ClaimOrchestrationService.java`](../../app/claims-service/src/main/java/com/novasure/claims/service/ClaimOrchestrationService.java), [`application.yml`](../../app/claims-service/src/main/resources/application.yml)

#### System Access Needed:
1. **GitLab Repository Access**
   - Repository: `novasure/claims-service`
   - Access Level: Developer (push to feature branches)
   - Request via: GitLab → "Request Access" button
   - Approval: Tech Lead

2. **Jenkins CI/CD Access**
   - Pipeline: `claims-service-dev`
   - Access Level: Build trigger, view logs
   - Request via: ServiceNow → "Jenkins Access Request"
   - Approval: DevOps Team

3. **OpenShift Dev Namespace**
   - Namespace: `claims-dev`
   - Access Level: Developer (view pods, logs, exec into containers)
   - Request via: ServiceNow → "OpenShift Access Request"
   - Approval: Platform Team

4. **Artifactory Access**
   - Repository: `novasure-maven-dev`
   - Access Level: READ (for dependencies), WRITE (for snapshots)
   - Request via: ServiceNow → "Artifactory Access Request"
   - Approval: Build Team

5. **Database Access**
   - Database: PostgreSQL `claims_dev`
   - Host: `postgres-dev.novasure.internal:5432`
   - Access Level: Application user (via [`application.yml`](../../app/claims-service/src/main/resources/application.yml))
   - Request via: ServiceNow → "Database Access Request"
   - Approval: DBA Team

#### Tools Required:
- **IntelliJ IDEA** or **Eclipse** (with Spring Boot plugin)
- **Maven 3.8+** (configured with Artifactory credentials)
- **OpenShift CLI** (`oc` command)
- **kubectl** (for Kubernetes operations)
- **Postman** or **curl** (for API testing)

#### Configuration Files:
[`application.yml`](../../app/claims-service/src/main/resources/application.yml) - Key settings:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://postgres-dev.novasure.internal:5432/claims_dev
    username: ${DB_USERNAME}  # From OpenShift secret
    password: ${DB_PASSWORD}  # From OpenShift secret
  
cobol:
  integration:
    host: mainframe-dev.novasure.internal
    port: 9001
    timeout: 30000
```

#### Environment Variables (OpenShift):
```bash
DB_USERNAME=claims_app_dev
DB_PASSWORD=<from-secret>
COBOL_HOST=mainframe-dev.novasure.internal
COBOL_PORT=9001
SPRING_PROFILES_ACTIVE=dev
```

---

### Node.js Gateway Access

**Required for:** Changes to [`server.js`](../../app/gateway/src/server.js), [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js), [`package.json`](../../app/gateway/package.json)

#### System Access Needed:
1. **GitLab Repository Access**
   - Repository: `novasure/api-gateway`
   - Access Level: Developer (push to feature branches)
   - Request via: GitLab → "Request Access" button
   - Approval: Tech Lead

2. **Jenkins CI/CD Access**
   - Pipeline: `api-gateway-dev`
   - Access Level: Build trigger, view logs
   - Request via: ServiceNow → "Jenkins Access Request"
   - Approval: DevOps Team

3. **OpenShift Dev Namespace**
   - Namespace: `gateway-dev`
   - Access Level: Developer (view pods, logs, exec into containers)
   - Request via: ServiceNow → "OpenShift Access Request"
   - Approval: Platform Team

4. **NPM Registry Access**
   - Registry: `https://npm.novasure.internal`
   - Access Level: READ (for dependencies)
   - Credentials: Configured in `.npmrc`
   - Request via: ServiceNow → "NPM Registry Access"
   - Approval: Build Team

5. **Redis Cache Access (if needed)**
   - Host: `redis-dev.novasure.internal:6379`
   - Access Level: Application user
   - Request via: ServiceNow → "Redis Access Request"
   - Approval: Platform Team

#### Tools Required:
- **Node.js 18.x** (LTS version)
- **npm 9.x** or **yarn 1.22+**
- **VS Code** (with ESLint, Prettier plugins)
- **OpenShift CLI** (`oc` command)
- **Postman** or **curl** (for API testing)

#### Configuration Files:
[`package.json`](../../app/gateway/package.json) - Key dependencies:
```json
{
  "name": "novasure-api-gateway",
  "version": "1.0.0",
  "dependencies": {
    "express": "^4.18.0",
    "axios": "^1.4.0",
    "redis": "^4.6.0"
  }
}
```

[`server.js`](../../app/gateway/src/server.js) - Key configuration:
```javascript
const PORT = process.env.PORT || 3000;
const COBOL_BRIDGE_URL = process.env.COBOL_BRIDGE_URL || 'http://localhost:9001';
const JAVA_SERVICE_URL = process.env.JAVA_SERVICE_URL || 'http://localhost:8080';
```

#### Environment Variables (OpenShift):
```bash
PORT=3000
NODE_ENV=development
COBOL_BRIDGE_URL=http://cobol-bridge-dev.novasure.internal:9001
JAVA_SERVICE_URL=http://claims-service-dev.novasure.internal:8080
REDIS_URL=redis://redis-dev.novasure.internal:6379
LOG_LEVEL=debug
```

---

## 🚀 Dev to SIT Promotion Guide

### Overview

**Environments:**
- **DEV** - Development environment (your changes)
- **SIT** - System Integration Testing (pre-production)
- **PROD** - Production (live system)

**Promotion Flow:**
```
DEV → SIT Gate (Approval Required) → SIT → PROD Gate (Approval Required) → PROD
```

---

### Step-by-Step Promotion Process

#### Phase 1: Pre-Promotion Checklist (DEV)

**Before requesting SIT promotion, ensure:**

1. **Code Quality**
   - [ ] All code changes committed to feature branch
   - [ ] Code review completed and approved
   - [ ] No linter errors or warnings
   - [ ] All unit tests passing (100% of existing tests)
   - [ ] New tests added for new functionality

2. **Testing in DEV**
   - [ ] Manual testing completed
   - [ ] Integration tests passing
   - [ ] Regression tests passing
   - [ ] Performance testing completed (if applicable)
   - [ ] Security scan passed (no critical/high vulnerabilities)

3. **Documentation**
   - [ ] Technical documentation updated
   - [ ] API documentation updated (if API changes)
   - [ ] Change log entry created
   - [ ] Deployment guide updated

4. **Compliance**
   - [ ] SNOW change request created
   - [ ] Change Advisory Board (CAB) approval obtained
   - [ ] Audit logging implemented
   - [ ] Compliance checklist completed

5. **Deployment Artifacts**
   - [ ] JCL jobs updated (if COBOL changes)
   - [ ] Configuration files prepared for SIT
   - [ ] Database migration scripts ready (if needed)
   - [ ] Rollback plan documented

---

#### Phase 2: COBOL Mainframe Promotion

**For changes to:** [`CLMPRC01.cbl`](../../app/services/CLMPRC01.cbl), [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl), [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl)

**Step 1: Endevor Promotion**
```
1. Log into TSO/ISPF
2. Navigate to Endevor (Option 3.4)
3. Select subsystem: CLAIMS
4. Current stage: DEV
5. Target stage: SIT
6. Action: MOVE
7. Enter change request number: CR-XXXX
8. Approve: Y
9. Wait for promotion job to complete
```

**Step 2: Compile in SIT**
```jcl
//SITCOMP  JOB (ACCT),'COMPILE SIT',CLASS=A,MSGCLASS=X
//STEP1    EXEC PGM=IGYCRCTL
//STEPLIB  DD DSN=SIT.COBOL.LOADLIB,DISP=SHR
//SYSPRINT DD SYSOUT=*
//SYSLIN   DD DSN=&&LOADSET,DISP=(MOD,PASS)
//SYSIN    DD DSN=SIT.COBOL.SOURCE(CLMPRC01),DISP=SHR
```

**Step 3: Update JCL Jobs**
- Promote [`RUNCLAIM.jcl`](../../app/jcl/RUNCLAIM.jcl) to SIT libraries
- Update job card: Change `CLASS=A` to `CLASS=S` (SIT class)
- Update dataset names: `DEV.*` → `SIT.*`
- Submit test run: `SUB 'SIT.JCL.LIBRARY(RUNCLAIM)'`

**Step 4: CICS Deployment (if API changes)**
```
1. Log into CICS SIT region: CICSS01
2. Transaction: CEDA
3. Command: INSTALL PROGRAM(CLMAPI) GROUP(CLAIMS)
4. Verify: CEMT INQ PROG(CLMAPI)
5. Status should show: ENABLED
```

**Step 5: Verification**
```
1. Run batch job: RUNCLAIM.jcl
2. Check SYSOUT for errors
3. Verify CICS transaction: CLMA
4. Check logs: SIT.CLAIMS.LOG
5. Confirm no abends
```

---

#### Phase 3: Java Spring Boot Promotion

**For changes to:** [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java), [`application.yml`](../../app/claims-service/src/main/resources/application.yml)

**Step 1: Merge to Main Branch**
```bash
# Ensure feature branch is up to date
git checkout feature/NOVA-1247
git pull origin main
git rebase main

# Merge to main
git checkout main
git merge feature/NOVA-1247
git push origin main
```

**Step 2: Tag Release**
```bash
# Create release tag
git tag -a v1.2.3-SIT -m "Release for SIT: NOVA-1247"
git push origin v1.2.3-SIT
```

**Step 3: Jenkins Build**
```
1. Navigate to Jenkins: https://jenkins.novasure.internal
2. Job: claims-service-sit-deploy
3. Click "Build with Parameters"
4. Parameters:
   - GIT_TAG: v1.2.3-SIT
   - ENVIRONMENT: SIT
   - CHANGE_REQUEST: CR-XXXX
5. Click "Build"
6. Monitor build logs
```

**Step 4: OpenShift Deployment**
```bash
# Login to OpenShift SIT
oc login https://openshift-sit.novasure.internal
oc project claims-sit

# Verify deployment
oc get pods
oc logs -f claims-service-<pod-id>

# Check application health
oc exec claims-service-<pod-id> -- curl http://localhost:8080/actuator/health
```

**Step 5: Update Configuration**
```bash
# Update ConfigMap for SIT environment
oc edit configmap claims-service-config

# Update application.yml settings:
spring:
  datasource:
    url: jdbc:postgresql://postgres-sit.novasure.internal:5432/claims_sit
  profiles:
    active: sit

cobol:
  integration:
    host: mainframe-sit.novasure.internal
    port: 9001
```

**Step 6: Verification**
```bash
# Test health endpoint
curl https://claims-service-sit.novasure.internal/actuator/health

# Test API endpoint
curl -X POST https://claims-service-sit.novasure.internal/api/claims \
  -H "Content-Type: application/json" \
  -d '{"claimId": "TEST001", "amount": 1000.00}'

# Check logs
oc logs -f claims-service-<pod-id> | grep ERROR
```

---

#### Phase 4: Node.js Gateway Promotion

**For changes to:** [`server.js`](../../app/gateway/src/server.js), [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js), [`package.json`](../../app/gateway/package.json)

**Step 1: Merge to Main Branch**
```bash
# Same as Java process
git checkout feature/NOVA-1247
git pull origin main
git rebase main
git checkout main
git merge feature/NOVA-1247
git push origin main
```

**Step 2: Tag Release**
```bash
git tag -a v2.1.0-SIT -m "Gateway release for SIT: NOVA-1247"
git push origin v2.1.0-SIT
```

**Step 3: Jenkins Build**
```
1. Navigate to Jenkins: https://jenkins.novasure.internal
2. Job: api-gateway-sit-deploy
3. Click "Build with Parameters"
4. Parameters:
   - GIT_TAG: v2.1.0-SIT
   - ENVIRONMENT: SIT
   - CHANGE_REQUEST: CR-XXXX
5. Click "Build"
6. Monitor build logs
```

**Step 4: OpenShift Deployment**
```bash
# Login to OpenShift SIT
oc login https://openshift-sit.novasure.internal
oc project gateway-sit

# Verify deployment
oc get pods
oc logs -f api-gateway-<pod-id>

# Check application health
curl https://api-gateway-sit.novasure.internal/health
```

**Step 5: Update Environment Variables**
```bash
# Update environment variables
oc set env deployment/api-gateway \
  NODE_ENV=sit \
  COBOL_BRIDGE_URL=http://cobol-bridge-sit.novasure.internal:9001 \
  JAVA_SERVICE_URL=http://claims-service-sit.novasure.internal:8080 \
  REDIS_URL=redis://redis-sit.novasure.internal:6379

# Verify deployment rolled out
oc rollout status deployment/api-gateway
```

**Step 6: Verification**
```bash
# Test health endpoint
curl https://api-gateway-sit.novasure.internal/health

# Test claim routes
curl -X GET https://api-gateway-sit.novasure.internal/api/v1/claims/TEST001

# Check logs
oc logs -f api-gateway-<pod-id> | grep ERROR
```

---

#### Phase 5: Post-Promotion Verification

**Smoke Tests (Run in SIT):**

1. **End-to-End API Test**
   ```bash
   # Submit claim via gateway
   curl -X POST https://api-gateway-sit.novasure.internal/api/v1/claims \
     -H "Content-Type: application/json" \
     -d '{
       "claimId": "SIT-TEST-001",
       "policyNumber": "POL-12345",
       "amount": 5000.00,
       "claimDate": "2026-05-03"
     }'
   
   # Verify response
   # Expected: 201 Created or validation error if amount exceeds limit
   ```

2. **COBOL Integration Test**
   ```bash
   # Check COBOL service logs
   oc exec claims-service-<pod-id> -- tail -f /var/log/cobol-integration.log
   
   # Verify COBOL bridge connection
   curl http://cobol-bridge-sit.novasure.internal:9001/health
   ```

3. **Database Verification**
   ```sql
   -- Connect to SIT database
   psql -h postgres-sit.novasure.internal -U claims_app_sit -d claims_sit
   
   -- Verify claim was created
   SELECT * FROM claims WHERE claim_id = 'SIT-TEST-001';
   
   -- Check audit log
   SELECT * FROM audit_log WHERE claim_id = 'SIT-TEST-001';
   ```

4. **Batch Job Test**
   ```
   # Submit batch job in SIT
   SUB 'SIT.JCL.LIBRARY(CLMBATCH)'
   
   # Check job output
   # Verify: RC=0000 (successful completion)
   ```

5. **Downstream Consumer Test**
   - Notify QA team to test from Billing System
   - Notify QA team to test from Customer Portal
   - Verify error handling in Agent Dashboard

**Monitoring (First 24 Hours):**
```bash
# Monitor error rates
oc logs -f api-gateway-<pod-id> | grep ERROR | wc -l

# Monitor response times
curl https://api-gateway-sit.novasure.internal/metrics | grep response_time

# Check CICS transaction stats
# CICS → CEMT INQ TRAN(CLMA) → Check response time and error count
```

---

## 📋 Access Checklist by Change Type

### Change Type: Add New Validation Logic

**Example Task:** Add validation for claim amount exceeding policy limit

**Access Checklist:**

#### COBOL Changes Required
- [x] TSO/ISPF Access (for editing [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl))
- [x] DEV.COBOL.SOURCE library (READ/WRITE)
- [x] DEV.COBOL.COPYLIB library (READ for [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy))
- [x] JCL execution access (to run [`RUNCLAIM.jcl`](../../app/jcl/RUNCLAIM.jcl) for testing)
- [x] DB2 DEV access (SELECT on POLICY table to get policy limits)
- [ ] CICS access (NOT needed - no API contract changes)

#### Java Changes Required
- [x] GitLab access to `novasure/claims-service` repo
- [x] IntelliJ IDEA with Maven configured
- [x] OpenShift `claims-dev` namespace access
- [x] Jenkins `claims-service-dev` pipeline access
- [x] Artifactory READ access (for dependencies)
- [ ] Database admin access (NOT needed - no schema changes)

#### Node.js Changes Required
- [x] GitLab access to `novasure/api-gateway` repo
- [x] VS Code with Node.js 18.x
- [x] OpenShift `gateway-dev` namespace access
- [x] Jenkins `api-gateway-dev` pipeline access
- [x] NPM registry access (for [`package.json`](../../app/gateway/package.json) dependencies)
- [ ] Redis admin access (NOT needed - no cache changes)

#### Promotion Access Required
- [x] Endevor MOVE authority (DEV → SIT)
- [x] SIT.COBOL.SOURCE library (WRITE)
- [x] Jenkins SIT deployment pipelines
- [x] OpenShift SIT namespaces (`claims-sit`, `gateway-sit`)
- [x] SNOW change request creation access
- [x] CAB meeting attendance (for approval)

#### Estimated Access Request Time
- **Mainframe Access:** 2-3 business days
- **OpenShift Access:** 1-2 business days
- **Jenkins Access:** 1 business day
- **GitLab Access:** Same day (if manager approves)
- **Total Lead Time:** ~5 business days (request all in parallel)

---

### Change Type: Add New API Endpoint

**Example Task:** Add new endpoint to retrieve claim history

**Access Checklist:**

#### COBOL Changes Required
- [x] TSO/ISPF Access
- [x] DEV.COBOL.SOURCE library (READ/WRITE)
- [x] DEV.COBOL.COPYLIB library (READ/WRITE for new copybook)
- [x] **CICS DEV access** (NEW transaction ID needed)
- [x] CICS program definition access (CEDA)
- [x] DB2 DEV access (SELECT on CLAIM_HISTORY table)
- [x] JCL execution access

#### Java Changes Required
- [x] GitLab access to `novasure/claims-service` repo
- [x] IntelliJ IDEA with Maven configured
- [x] OpenShift `claims-dev` namespace access
- [x] Jenkins `claims-service-dev` pipeline access
- [x] Artifactory READ access
- [x] **API documentation update access** (Swagger/OpenAPI)

#### Node.js Changes Required
- [x] GitLab access to `novasure/api-gateway` repo
- [x] VS Code with Node.js 18.x
- [x] OpenShift `gateway-dev` namespace access
- [x] Jenkins `api-gateway-dev` pipeline access
- [x] NPM registry access
- [x] **API Gateway route configuration access**

#### Additional Access for API Changes
- [x] **API Management Platform** (for registering new endpoint)
- [x] **Consumer notification list** (to inform 6+ downstream teams)
- [x] **API versioning strategy approval** (from Architecture team)
- [x] **Security review** (for new endpoint authorization)

#### Promotion Access Required
- [x] All standard promotion access (as above)
- [x] **SIT CICS region access** (to install new transaction)
- [x] **API Gateway SIT configuration access**
- [x] **Extended CAB approval** (API changes require senior approval)

#### Estimated Access Request Time
- **Standard Access:** 5 business days
- **CICS Transaction ID:** +2 business days (requires approval)
- **API Management Platform:** +1 business day
- **Total Lead Time:** ~8 business days

---

### Change Type: Database Schema Change

**Example Task:** Add new column to CLAIMS table

**Access Checklist:**

#### Additional Access Required
- [x] **DBA Team approval** (mandatory for schema changes)
- [x] **DB2 DEV admin access** (ALTER TABLE privileges)
- [x] **Database migration script access** (Liquibase/Flyway)
- [x] **Backup/restore access** (in case of rollback)
- [x] **Read access to PROD schema** (to verify compatibility)

#### COBOL Changes Required
- [x] All standard COBOL access
- [x] **Copybook update access** (to add new field to [`CLMCPY.cpy`](../../app/models/CLMCPY.cpy))
- [x] **Recompile all programs** that use CLMCPY.cpy

#### Java Changes Required
- [x] All standard Java access
- [x] **JPA entity update access** (to add new field to Claim.java)
- [x] **Database migration script creation** (Liquibase changelog)

#### Promotion Requirements
- [x] **DBA approval for SIT schema change**
- [x] **Extended testing window** (schema changes are high risk)
- [x] **Rollback script prepared and tested**
- [x] **Data migration plan** (if existing data needs updating)

#### Estimated Access Request Time
- **Standard Access:** 5 business days
- **DBA Approval:** +3-5 business days (requires review meeting)
- **Total Lead Time:** ~10 business days

---

## 🎯 Quick Reference: Access Request URLs

### ServiceNow Request Types
- **Mainframe Access:** https://novasure.service-now.com/sp?id=sc_cat_item&sys_id=mainframe_access
- **OpenShift Access:** https://novasure.service-now.com/sp?id=sc_cat_item&sys_id=openshift_access
- **Jenkins Access:** https://novasure.service-now.com/sp?id=sc_cat_item&sys_id=jenkins_access
- **Database Access:** https://novasure.service-now.com/sp?id=sc_cat_item&sys_id=database_access
- **CICS Access:** https://novasure.service-now.com/sp?id=sc_cat_item&sys_id=cics_access

### Email Requests
- **Endevor Access:** endevor-admin@novasure.com
- **Mainframe Libraries:** mainframe-admin@novasure.com
- **GitLab Access:** Use GitLab "Request Access" button (auto-emails manager)

### Approval Contacts
- **Manager Approval:** Your direct manager
- **Tech Lead Approval:** claims-tech-lead@novasure.com
- **DBA Team:** dba-team@novasure.com
- **DevOps Team:** devops-team@novasure.com
- **Security Team:** security-team@novasure.com

---

## 🔧 Activation

This skill activates when:
- Developer asks "what access do I need?"
- Developer asks "how do I promote to SIT?"
- Developer requests environment setup guidance
- Task Intelligence identifies files requiring specific access

---

## 📊 Success Metrics

A good Access Guide should:
- ✅ List all required system access with request URLs
- ✅ Provide step-by-step promotion instructions
- ✅ Include environment-specific configuration details
- ✅ Estimate access request turnaround times
- ✅ Identify approval requirements and contacts
- ✅ Include verification steps for each phase
- ✅ Provide rollback procedures

---

*This skill eliminates the "what access do I need?" confusion and the "how do I promote this?" knowledge gap that wastes hours of developer time and delays deliveries.*