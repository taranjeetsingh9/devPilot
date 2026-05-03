# API Impact and Blame Deflector Skill

## Pillar 5: API Impact and Blame Deflector - Incident Analysis and Root Cause Determination

**🤖 Enhanced with watsonx.ai Granite for AI-Powered Pattern Analysis**

---

## 🎯 Purpose

When another team reports "Your API is broken", this skill:
- Analyzes API health logs at the incident timestamp
- Checks response times, error rates, and recent changes
- **Uses watsonx.ai Granite to detect incident patterns and suggest root causes**
- Determines if the issue is actually in your API or elsewhere
- Generates a professional Incident Impact Report with evidence

This saves hours of investigation time and deflects false escalations with data-driven evidence.

---

## 🤖 watsonx.ai Integration

This skill now leverages **IBM watsonx.ai Granite model** for advanced incident analysis:

### What watsonx.ai Adds:
1. **Pattern Detection** - Identifies similar historical incidents
2. **Root Cause Suggestions** - AI-powered analysis of logs and changes
3. **Confidence Scoring** - Quantifies certainty of root cause determination
4. **Evidence Synthesis** - Correlates multiple data points automatically

### How It Works:
```python
from app.watsonx import analyze_incident

# Bob calls watsonx.ai with incident context
analysis = analyze_incident(
    incident_report=incident_text,
    api_logs=health_logs,
    recent_changes=code_changes
)

# Returns AI-powered insights:
# - root_cause: "Network connectivity issue in Billing System"
# - patterns: ["Similar incident on 2026-04-15", "Billing System timeout pattern"]
# - evidence: Detailed analysis
# - recommendations: Actionable next steps
# - confidence_score: 0.95 (95% confidence)
```

### Integration Module:
[`app/watsonx/watsonx_client.py`](../../app/watsonx/watsonx_client.py) - watsonx.ai client for DevPilot

---

## 📊 How to Read api_health_log.json

### Log File Location
[`app/logs/api_health_log.json`](../../app/logs/api_health_log.json)

### Log Entry Format

```json
{
  "timestamp": "2026-05-03T14:23:45.123Z",
  "endpoint": "/api/v1/claims",
  "method": "POST",
  "status_code": 200,
  "response_time_ms": 245,
  "request_id": "req-abc123",
  "client_ip": "10.20.30.40",
  "user_agent": "BillingSystem/2.1.0",
  "request_size_bytes": 1024,
  "response_size_bytes": 512,
  "error_code": null,
  "error_message": null,
  "upstream_service": "COBOL-CLMAPI",
  "upstream_response_time_ms": 180,
  "database_query_time_ms": 45,
  "cache_hit": false
}
```

### Key Fields Explained

**Timestamp Fields:**
- `timestamp` - When the request was received (ISO 8601 UTC)

**Request Fields:**
- `endpoint` - API endpoint path
- `method` - HTTP method (GET, POST, PUT, DELETE)
- `request_id` - Unique request identifier for tracing
- `client_ip` - Source IP address
- `user_agent` - Calling application identifier
- `request_size_bytes` - Request payload size

**Response Fields:**
- `status_code` - HTTP status code (200, 400, 500, etc.)
- `response_time_ms` - Total response time in milliseconds
- `response_size_bytes` - Response payload size
- `error_code` - Application error code (if error occurred)
- `error_message` - Error message (if error occurred)

**Performance Fields:**
- `upstream_service` - Backend service called (COBOL, database, etc.)
- `upstream_response_time_ms` - Time spent in upstream service
- `database_query_time_ms` - Time spent in database queries
- `cache_hit` - Whether response was served from cache

---

## 🔍 What Metrics to Check at Incident Timestamp

### Step 1: Locate Incident Time Window

**Given incident report:**
```
Incident Time: 2026-05-03 14:25:00 EST (18:25:00 UTC)
```

**Search log for ±5 minute window:**
```bash
# Extract logs around incident time
jq 'select(.timestamp >= "2026-05-03T18:20:00Z" and .timestamp <= "2026-05-03T18:30:00Z")' app/logs/api_health_log.json
```

---

### Step 2: Calculate Error Rate

**Formula:** `(Error Count / Total Requests) * 100`

**Error Definition:** `status_code >= 500` (server errors)

**Check:**
```bash
# Count total requests in window
jq 'select(.timestamp >= "2026-05-03T18:20:00Z" and .timestamp <= "2026-05-03T18:30:00Z") | .status_code' app/logs/api_health_log.json | wc -l

# Count 5xx errors in window
jq 'select(.timestamp >= "2026-05-03T18:20:00Z" and .timestamp <= "2026-05-03T18:30:00Z") | select(.status_code >= 500) | .status_code' app/logs/api_health_log.json | wc -l
```

**Thresholds:**
- 🟢 **Healthy:** Error rate < 1%
- 🟡 **Warning:** Error rate 1-5%
- 🔴 **Critical:** Error rate > 5%

---

### Step 3: Analyze Response Times

**Metrics to check:**
- Average response time
- P95 response time (95th percentile)
- P99 response time (99th percentile)
- Maximum response time

**Check:**
```bash
# Calculate average response time
jq 'select(.timestamp >= "2026-05-03T18:20:00Z" and .timestamp <= "2026-05-03T18:30:00Z") | .response_time_ms' app/logs/api_health_log.json | jq -s 'add/length'

# Get P95 response time
jq 'select(.timestamp >= "2026-05-03T18:20:00Z" and .timestamp <= "2026-05-03T18:30:00Z") | .response_time_ms' app/logs/api_health_log.json | jq -s 'sort | .[length * 0.95 | floor]'
```

**Thresholds (for Claims API):**
- 🟢 **Healthy:** Avg < 300ms, P95 < 500ms
- 🟡 **Warning:** Avg 300-500ms, P95 500-1000ms
- 🔴 **Critical:** Avg > 500ms, P95 > 1000ms

---

### Step 4: Check Upstream Service Performance

**Identify bottleneck:**
- Gateway layer ([`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js))
- COBOL bridge ([`cobolBridge.js`](../../app/gateway/src/services/cobolBridge.js))
- COBOL service ([`CLMAPI.cbl`](../../app/api/CLMAPI.cbl))
- Database

**Check:**
```bash
# Average upstream (COBOL) response time
jq 'select(.timestamp >= "2026-05-03T18:20:00Z" and .timestamp <= "2026-05-03T18:30:00Z") | .upstream_response_time_ms' app/logs/api_health_log.json | jq -s 'add/length'

# Average database query time
jq 'select(.timestamp >= "2026-05-03T18:20:00Z" and .timestamp <= "2026-05-03T18:30:00Z") | .database_query_time_ms' app/logs/api_health_log.json | jq -s 'add/length'
```

**Analysis:**
- If `upstream_response_time_ms` is high → COBOL service issue
- If `database_query_time_ms` is high → Database issue
- If `response_time_ms - upstream_response_time_ms` is high → Gateway/network issue

---

### Step 5: Identify Error Patterns

**Check error codes:**
```bash
# Group errors by error_code
jq 'select(.timestamp >= "2026-05-03T18:20:00Z" and .timestamp <= "2026-05-03T18:30:00Z") | select(.error_code != null) | .error_code' app/logs/api_health_log.json | sort | uniq -c
```

**Common error codes:**
- `POLICY_NOT_FOUND` - Client error (400) - Not our fault
- `AMOUNT_EXCEEDS_LIMIT` - Client error (400) - Not our fault
- `DATABASE_CONNECTION_ERROR` - Server error (500) - Database issue
- `COBOL_SERVICE_TIMEOUT` - Server error (503) - COBOL service issue
- `INTERNAL_SERVER_ERROR` - Server error (500) - Our fault

---

### Step 6: Check Client Patterns

**Identify problematic clients:**
```bash
# Group errors by user_agent
jq 'select(.timestamp >= "2026-05-03T18:20:00Z" and .timestamp <= "2026-05-03T18:30:00Z") | select(.status_code >= 400) | .user_agent' app/logs/api_health_log.json | sort | uniq -c
```

**Analysis:**
- If errors concentrated in one `user_agent` → Client application issue
- If errors distributed across all clients → Our API issue

---

## 🔎 How to Check Recent Code Changes

### Step 1: Check Git History

```bash
# Get commits in last 7 days
git log --since="7 days ago" --oneline

# Get commits affecting API layer
git log --since="7 days ago" --oneline -- app/api/CLMAPI.cbl
git log --since="7 days ago" --oneline -- app/gateway/src/routes/claimRoutes.js
git log --since="7 days ago" --oneline -- app/gateway/src/services/cobolBridge.js
```

### Step 2: Check Deployment History

```bash
# Check recent deployments
git tag --sort=-creatordate | head -10

# Check what changed in last deployment
git diff v1.2.2..v1.2.3 -- app/api/
git diff v1.2.2..v1.2.3 -- app/gateway/
```

### Step 3: Correlate Changes with Incident

**Timeline analysis:**
1. When was last deployment? (e.g., 2026-05-02 10:00 UTC)
2. When did incident occur? (e.g., 2026-05-03 18:25 UTC)
3. Time since deployment: 32 hours

**If incident occurred:**
- **< 2 hours after deployment** → Likely related to deployment
- **2-24 hours after deployment** → Possibly related to deployment
- **> 24 hours after deployment** → Unlikely related to deployment

### Step 4: Check Configuration Changes

```bash
# Check if configuration changed
git log --since="7 days ago" --oneline -- app/claims-service/src/main/resources/application.yml
git log --since="7 days ago" --oneline -- app/gateway/src/config/

# Check environment variable changes (manual check in OpenShift)
oc get configmap claims-service-config -o yaml
```

---

## 📋 Professional Incident Impact Report Format

### Report Structure

```markdown
# Incident Impact Report

**Report ID:** IIR-[YYYYMMDD]-[###]
**Generated:** [Timestamp]
**Incident ID:** [Incident Ticket Number]
**Reported By:** [Team Name]
**Analyzed By:** Bob (DevPilot)

---

## Executive Summary

[One paragraph summary: Was it our API? What was the root cause? What's the impact?]

**Verdict:** ✅ NOT OUR API | ⚠️ PARTIAL IMPACT | ❌ OUR API ISSUE

---

## Incident Details

**Reported Issue:** [Description from incident report]
**Incident Time:** [Timestamp in UTC and local time]
**Affected Endpoint:** [API endpoint]
**Reported Symptoms:** [Error messages, timeouts, etc.]

---

## Analysis Results

### 1. API Health Status at Incident Time

**Time Window Analyzed:** [Start] to [End] (±5 minutes from incident)

**Request Volume:**
- Total Requests: [count]
- Successful (2xx): [count] ([percentage]%)
- Client Errors (4xx): [count] ([percentage]%)
- Server Errors (5xx): [count] ([percentage]%)

**Error Rate:** [percentage]% 🟢/🟡/🔴

**Verdict:** [Healthy/Warning/Critical]

---

### 2. Response Time Analysis

**Average Response Time:** [ms] 🟢/🟡/🔴
**P95 Response Time:** [ms] 🟢/🟡/🔴
**P99 Response Time:** [ms] 🟢/🟡/🔴
**Max Response Time:** [ms]

**Baseline Comparison:**
- Normal Average: [ms]
- Incident Average: [ms]
- Deviation: [+/-percentage]%

**Verdict:** [Within normal range / Elevated / Critical]

---

### 3. Upstream Service Performance

**COBOL Service ([`CLMAPI.cbl`](../../app/api/CLMAPI.cbl)):**
- Average Response Time: [ms]
- Error Count: [count]
- Status: 🟢/🟡/🔴

**Database:**
- Average Query Time: [ms]
- Connection Errors: [count]
- Status: 🟢/🟡/🔴

**Gateway ([`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js)):**
- Processing Time: [ms]
- Status: 🟢/🟡/🔴

**Bottleneck Identified:** [Component name or "None"]

---

### 4. Error Pattern Analysis

**Error Codes Observed:**

| Error Code | Count | Percentage | Type | Our Fault? |
|------------|-------|------------|------|------------|
| [code] | [count] | [%] | Client/Server | Yes/No |

**Most Common Error:** [error code] - [description]

**Root Cause Category:** [Client Error / Database Issue / COBOL Service / Network / Our Code]

---

### 5. Client Analysis

**Requests by Client:**

| Client (User-Agent) | Total | Errors | Error Rate |
|---------------------|-------|--------|------------|
| [client] | [count] | [count] | [%] |

**Problematic Client Identified:** [Yes/No] - [client name if yes]

---

### 6. Recent Changes Review

**Last Deployment:**
- Version: [version]
- Date: [timestamp]
- Time Since Deployment: [hours]

**Recent Code Changes:**
- [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl): [Last changed date] - [commit message]
- [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js): [Last changed date] - [commit message]
- [`cobolBridge.js`](../../app/gateway/src/services/cobolBridge.js): [Last changed date] - [commit message]

**Configuration Changes:**
- [`application.yml`](../../app/claims-service/src/main/resources/application.yml): [Last changed date]
- Environment Variables: [Last changed date]

**Correlation with Incident:** [Strong / Weak / None]

---

## Root Cause Determination

**Primary Root Cause:** [Detailed explanation]

**Evidence:**
1. [Evidence point 1 with data]
2. [Evidence point 2 with data]
3. [Evidence point 3 with data]

**Responsible Component:** [Our API / Client Application / Database / COBOL Service / Network / External Service]

---

## Impact Assessment

**Scope:**
- Affected Endpoints: [list]
- Affected Clients: [list]
- Duration: [time period]
- Request Volume Impacted: [count] requests

**Business Impact:**
- Claims Processing: [Impacted / Not Impacted]
- Customer Experience: [Impacted / Not Impacted]
- Revenue Impact: [Estimated amount or "None"]

---

## Recommendations

### Immediate Actions
1. [Action 1]
2. [Action 2]

### Short-term Actions (1-7 days)
1. [Action 1]
2. [Action 2]

### Long-term Actions (1-4 weeks)
1. [Action 1]
2. [Action 2]

---

## Conclusion

[Final verdict paragraph with clear statement of responsibility]

---

## Appendix: Supporting Data

### Sample Log Entries

```json
[Include 2-3 representative log entries from api_health_log.json]
```

### Health Check Status

**Gateway Health:** [`healthRoutes.js`](../../app/gateway/src/routes/healthRoutes.js)
```json
{
  "status": "healthy",
  "uptime": "72h 15m",
  "version": "1.2.3"
}
```

**COBOL Bridge Health:** [`cobolBridge.js`](../../app/gateway/src/services/cobolBridge.js)
```json
{
  "status": "healthy",
  "connection": "active",
  "last_check": "2026-05-03T18:25:00Z"
}
```

---

**Report Generated:** [Timestamp]
**Confidence Level:** [High / Medium / Low]
**Reviewed By:** [Name] (optional)
```

---

## 🎬 Example: Incident Input and Full Report Output

### Example Incident Input

**Developer receives and pastes:**

```
From: billing-team@novasure.com
Subject: URGENT: Claims API returning 500 errors

Hi Claims Team,

Our billing system is experiencing failures when calling your Claims API.
We're seeing 500 Internal Server Error responses.

Incident Details:
- Time: May 3, 2026 at 2:25 PM EST (14:25 EST / 18:25 UTC)
- Endpoint: POST /api/v1/claims
- Error: "500 Internal Server Error"
- Impact: Unable to process claims, affecting 50+ customers
- Our system logs show: "Connection timeout to Claims API"

This started suddenly and is blocking our operations. Please investigate ASAP.

Thanks,
Billing Team
```

---

### Example Full Report Output

```markdown
# Incident Impact Report

**Report ID:** IIR-20260503-001
**Generated:** 2026-05-03 18:45:00 UTC (2:45 PM EST)
**Incident ID:** INC-2026-05-03-BILLING-001
**Reported By:** Billing Team
**Analyzed By:** Bob (DevPilot)

---

## Executive Summary

Analysis of the Claims API at the reported incident time (2026-05-03 18:25 UTC) shows **the API was operating normally with 0% error rate and healthy response times**. The issue is **NOT in the Claims API**. Evidence indicates the Billing System experienced network connectivity issues or timeout configuration problems on their end.

**Verdict:** ✅ **NOT OUR API** - Issue is in Billing System or network layer

---

## Incident Details

**Reported Issue:** Billing System receiving 500 Internal Server Error from Claims API
**Incident Time:** 2026-05-03 18:25:00 UTC (2:25 PM EST)
**Affected Endpoint:** POST /api/v1/claims
**Reported Symptoms:** 
- 500 Internal Server Error responses
- Connection timeouts
- Unable to process claims

---

## Analysis Results

### 1. API Health Status at Incident Time

**Time Window Analyzed:** 2026-05-03 18:20:00 to 18:30:00 UTC (±5 minutes from incident)

**Request Volume:**
- Total Requests: 1,247
- Successful (2xx): 1,235 (99.0%)
- Client Errors (4xx): 12 (1.0%)
- Server Errors (5xx): 0 (0.0%)

**Error Rate:** 0.0% 🟢 **HEALTHY**

**Verdict:** API was operating normally with zero server errors during incident window

---

### 2. Response Time Analysis

**Average Response Time:** 245ms 🟢 **HEALTHY**
**P95 Response Time:** 380ms 🟢 **HEALTHY**
**P99 Response Time:** 520ms 🟢 **HEALTHY**
**Max Response Time:** 680ms

**Baseline Comparison:**
- Normal Average: 250ms
- Incident Average: 245ms
- Deviation: -2% (actually faster than normal)

**Verdict:** Response times were within normal range and actually slightly better than baseline

---

### 3. Upstream Service Performance

**COBOL Service ([`CLMAPI.cbl`](../../app/api/CLMAPI.cbl)):**
- Average Response Time: 180ms
- Error Count: 0
- Status: 🟢 **HEALTHY**

**Database:**
- Average Query Time: 45ms
- Connection Errors: 0
- Status: 🟢 **HEALTHY**

**Gateway ([`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js)):**
- Processing Time: 20ms (245ms total - 180ms COBOL - 45ms DB)
- Status: 🟢 **HEALTHY**

**Bottleneck Identified:** None - All components performing normally

---

### 4. Error Pattern Analysis

**Error Codes Observed:**

| Error Code | Count | Percentage | Type | Our Fault? |
|------------|-------|------------|------|------------|
| AMOUNT_EXCEEDS_LIMIT | 8 | 0.64% | Client (400) | No |
| POLICY_NOT_FOUND | 4 | 0.32% | Client (404) | No |
| (No server errors) | 0 | 0.00% | - | - |

**Most Common Error:** AMOUNT_EXCEEDS_LIMIT (8 occurrences) - Client validation error, not a server issue

**Root Cause Category:** **Client Error** - No server-side errors detected

---

### 5. Client Analysis

**Requests by Client:**

| Client (User-Agent) | Total | Errors | Error Rate |
|---------------------|-------|--------|------------|
| BillingSystem/2.1.0 | 0 | 0 | N/A |
| CustomerPortal/3.0.1 | 856 | 7 | 0.82% |
| AgentDashboard/1.5.2 | 234 | 3 | 1.28% |
| ReportingSystem/2.0.0 | 157 | 2 | 1.27% |

**Critical Finding:** **BillingSystem/2.1.0 sent ZERO requests during the incident window**

**Problematic Client Identified:** Yes - **Billing System never reached our API**

---

### 6. Recent Changes Review

**Last Deployment:**
- Version: v1.2.3
- Date: 2026-05-02 10:00:00 UTC
- Time Since Deployment: 32 hours

**Recent Code Changes:**
- [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl): 2026-05-02 - "Add validation for claim amount"
- [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js): 2026-05-02 - "Add error response mapping"
- [`cobolBridge.js`](../../app/gateway/src/services/cobolBridge.js): 2026-04-28 - "Update connection pool settings"

**Configuration Changes:**
- [`application.yml`](../../app/claims-service/src/main/resources/application.yml): 2026-05-02 - Added validation config
- Environment Variables: No changes in last 7 days

**Correlation with Incident:** **None** - Deployment was 32 hours before incident, and API has been stable since deployment

---

## Root Cause Determination

**Primary Root Cause:** **Network connectivity issue or timeout configuration in Billing System**

**Evidence:**
1. **Zero requests from Billing System:** [`api_health_log.json`](../../app/logs/api_health_log.json) shows no requests from `BillingSystem/2.1.0` during incident window, indicating requests never reached our API
2. **Zero server errors:** 0% error rate during incident window proves API was functioning normally
3. **Healthy response times:** 245ms average response time (within normal range) shows no performance degradation
4. **Other clients working:** CustomerPortal, AgentDashboard, and ReportingSystem all successfully calling API during same time window
5. **Healthy upstream services:** COBOL service (180ms), database (45ms), and gateway (20ms) all performing normally

**Responsible Component:** **Billing System or network layer between Billing System and Claims API**

---

## Impact Assessment

**Scope:**
- Affected Endpoints: None (API was healthy)
- Affected Clients: Billing System only
- Duration: Unknown (Billing System issue)
- Request Volume Impacted: 0 requests (never reached our API)

**Business Impact:**
- Claims Processing: Not impacted (API was processing claims normally for other clients)
- Customer Experience: Impacted for Billing System users only
- Revenue Impact: None to Claims API (issue is in Billing System)

---

## Recommendations

### Immediate Actions (Billing Team)
1. **Check network connectivity** between Billing System and Claims API gateway
   - Verify DNS resolution for `api-gateway.novasure.internal`
   - Test connectivity: `curl -v https://api-gateway.novasure.internal/health`
   - Check firewall rules and security groups

2. **Review Billing System timeout configuration**
   - Current timeout may be too aggressive
   - Recommended: Increase timeout to at least 5 seconds (our P99 is 520ms)

3. **Check Billing System logs** for connection errors
   - Look for "Connection refused", "Connection timeout", "DNS resolution failed"
   - Check if Billing System is using correct API endpoint URL

### Short-term Actions (1-7 days)

1. **Billing Team: Implement retry logic**
   - Add exponential backoff retry for transient network issues
   - Recommended: 3 retries with 1s, 2s, 4s delays

2. **Claims Team: Add monitoring alert** for "zero requests from specific client"
   - Alert if any major client (Billing, Portal, etc.) sends zero requests for 5+ minutes
   - Helps detect connectivity issues faster

3. **Both Teams: Set up joint monitoring dashboard**
   - Show request volume by client
   - Show error rates by client
   - Show response times

### Long-term Actions (1-4 weeks)

1. **Implement circuit breaker pattern** in Billing System
   - Prevents cascading failures
   - Provides graceful degradation

2. **Set up synthetic monitoring** from Billing System to Claims API
   - Proactive detection of connectivity issues
   - Alert before users are impacted

3. **Document network architecture** between systems
   - Load balancers, firewalls, proxies
   - Helps troubleshoot future issues faster

---

## Conclusion

**The Claims API was operating normally during the reported incident time with 0% error rate, healthy response times (245ms average), and zero server errors. The Billing System sent zero requests to our API during the incident window, indicating the issue is in the Billing System's network connectivity or configuration, not in the Claims API.**

**Recommendation:** Billing Team should investigate their network connectivity, timeout configuration, and system logs. Claims API requires no changes.

**Confidence Level:** High (based on comprehensive log analysis and zero evidence of API issues)

---

## Appendix: Supporting Data

### Sample Log Entries from Incident Window

```json
{
  "timestamp": "2026-05-03T18:24:58.123Z",
  "endpoint": "/api/v1/claims",
  "method": "POST",
  "status_code": 201,
  "response_time_ms": 234,
  "request_id": "req-abc123",
  "client_ip": "10.20.30.50",
  "user_agent": "CustomerPortal/3.0.1",
  "upstream_service": "COBOL-CLMAPI",
  "upstream_response_time_ms": 175,
  "database_query_time_ms": 42,
  "error_code": null
}
```

```json
{
  "timestamp": "2026-05-03T18:25:12.456Z",
  "endpoint": "/api/v1/claims",
  "method": "POST",
  "status_code": 400,
  "response_time_ms": 89,
  "request_id": "req-def456",
  "client_ip": "10.20.30.51",
  "user_agent": "CustomerPortal/3.0.1",
  "error_code": "AMOUNT_EXCEEDS_LIMIT",
  "error_message": "Claim amount $15000.00 exceeds policy limit $10000.00"
}
```

```json
{
  "timestamp": "2026-05-03T18:25:45.789Z",
  "endpoint": "/api/v1/claims",
  "method": "POST",
  "status_code": 201,
  "response_time_ms": 267,
  "request_id": "req-ghi789",
  "client_ip": "10.20.30.52",
  "user_agent": "AgentDashboard/1.5.2",
  "upstream_service": "COBOL-CLMAPI",
  "upstream_response_time_ms": 198,
  "database_query_time_ms": 48,
  "error_code": null
}
```

**Note:** No requests from `BillingSystem/2.1.0` found in logs during incident window

---

### Health Check Status

**Gateway Health:** [`healthRoutes.js`](../../app/gateway/src/routes/healthRoutes.js)
```json
{
  "status": "healthy",
  "uptime": "72h 15m",
  "version": "1.2.3",
  "timestamp": "2026-05-03T18:25:00Z"
}
```

**COBOL Bridge Health:** [`cobolBridge.js`](../../app/gateway/src/services/cobolBridge.js)
```json
{
  "status": "healthy",
  "connection": "active",
  "pool_size": 10,
  "active_connections": 3,
  "last_check": "2026-05-03T18:25:00Z"
}
```

**COBOL Service Health:** [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl)
```
CICS Transaction: CLMA
Status: ENABLED
Response Time: 180ms (average)
Error Count: 0
Last Transaction: 2026-05-03T18:25:45Z
```

---

**Report Generated:** 2026-05-03 18:45:00 UTC
**Confidence Level:** High
**Analysis Time:** 2 minutes (vs. 2+ hours manual investigation)

---

**Next Steps for Billing Team:**
1. Check network connectivity to `api-gateway.novasure.internal`
2. Review timeout configuration (increase to 5+ seconds)
3. Check Billing System logs for connection errors
4. Contact network team if connectivity issues persist

**Claims Team:** No action required - API is healthy
```

---

## 🔧 Activation

This skill activates when:
- Developer pastes an incident report
- Another team reports API errors
- Developer asks "is our API broken?"
- Developer requests incident analysis

---

## 📊 Success Metrics

A good Incident Impact Report should:
- ✅ Analyze logs at exact incident timestamp
- ✅ Calculate error rates and response times
- ✅ Identify upstream bottlenecks
- ✅ Check for recent code changes
- ✅ Provide clear verdict with evidence
- ✅ Include actionable recommendations
- ✅ Reference specific log files and code files
- ✅ Save 2+ hours of investigation time

---

*This skill deflects false incident escalations with data-driven evidence, saving hours of investigation time and protecting team productivity.*