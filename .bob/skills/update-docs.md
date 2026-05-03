# Doc Auto-Updater Skill

## Pillar 4: Doc Auto-Updater - Automatic Documentation Updates

**🤖 Enhanced with watsonx.ai Granite for Enterprise Documentation Standards**

---

## 🎯 Purpose

When a developer types "update docs", this skill:
- Analyzes what changed in the current session
- Identifies which documentation needs updating
- **Uses watsonx.ai Granite to rewrite docs following IBM/Google/Enterprise standards**
- Rewrites outdated sections with current information
- Asks user where to push updates (SharePoint, Confluence, or local)

This eliminates the "documentation is always outdated" problem by making doc updates automatic and effortless.

---

## 🤖 watsonx.ai Integration

This skill now leverages **IBM watsonx.ai Granite model** for intelligent documentation enhancement:

### What watsonx.ai Adds:
1. **Standards Compliance** - Automatically formats docs to IBM, Google, or custom enterprise standards
2. **Clarity Enhancement** - Rewrites technical jargon for better readability
3. **Completeness Check** - Identifies missing sections (examples, error handling, etc.)
4. **Consistency Enforcement** - Ensures terminology and formatting consistency

### How It Works:
```python
from app.watsonx import enhance_docs

# Bob calls watsonx.ai with documentation context
enhanced = enhance_docs(
    current_doc=outdated_documentation,
    code_changes=["Added AMOUNT_EXCEEDS_LIMIT validation"],
    standard="IBM"  # or "Google", "Microsoft", etc.
)

# Returns enhanced documentation:
# - enhanced_doc: Rewritten documentation following standards
# - changes_made: List of improvements
# - standard_compliance_score: 0.95 (95% compliant)
```

### Supported Documentation Standards:
- **IBM Documentation Standards** - IBM's technical writing guidelines
- **Google Developer Documentation Style Guide** - Google's style guide
- **Microsoft Writing Style Guide** - Microsoft's documentation standards
- **Custom Enterprise Standards** - Your organization's specific guidelines

### Integration Module:
[`app/watsonx/watsonx_client.py`](../../app/watsonx/watsonx_client.py) - watsonx.ai client for DevPilot

---

## 🔍 How to Detect What Changed in Session

### Step 1: Analyze Git Diff

```bash
# Get all changes since last commit
git diff HEAD

# Get changes in specific files
git diff HEAD -- app/services/CLMPRC01.cbl
git diff HEAD -- app/api/CLMAPI.cbl
git diff HEAD -- app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java
git diff HEAD -- app/gateway/src/routes/claimRoutes.js
```

### Step 2: Categorize Changes by Type

**API Contract Changes:**
- New endpoints in [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java)
- New routes in [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js)
- New error codes in [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl)
- New request/response fields

**Business Logic Changes:**
- New validation rules in CLMVAL02.cbl
- New processing logic in CLMPRC01.cbl
- New business rules in service layer

**Configuration Changes:**
- New properties in [`application.yml`](../../app/claims-service/src/main/resources/application.yml)
- New environment variables
- New database connections

**Data Model Changes:**
- New fields in copybooks (CLMCPY.cpy)
- New database columns
- New entity fields

**Deployment Changes:**
- JCL job modifications
- New deployment steps
- New configuration requirements

### Step 3: Extract Key Information

For each change, extract:
- **What changed:** Function name, endpoint, field name
- **Why it changed:** Business requirement, bug fix, enhancement
- **Impact:** Who is affected, what breaks, what's new
- **Examples:** Request/response samples, usage examples

---

## 📚 Which Docs to Update Based on Change Type

### Change Type: New API Endpoint

**Trigger:** New `@GetMapping`, `@PostMapping`, `@PutMapping`, or `@DeleteMapping` in [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java)

**Docs to Update:**
1. **`docs/api-documentation.md`** - Add endpoint documentation
   - Endpoint path and method
   - Request parameters
   - Request body schema
   - Response schema
   - Error codes
   - curl examples

2. **`docs/README_OLD.md`** - Update API overview section
   - Add endpoint to list of available APIs
   - Update endpoint count

3. **`CHANGELOG.md`** - Add change log entry
   - Version number
   - Date
   - Description of new endpoint

4. **`docs/integration-guide.md`** - Update integration examples
   - Add code samples for new endpoint
   - Update downstream consumer guidance

---

### Change Type: New Validation Rule

**Trigger:** New validation logic in CLMVAL02.cbl or service layer

**Docs to Update:**
1. **`docs/validation-rules.md`** - Add validation rule
   - Rule name
   - Business logic
   - Error code returned
   - Examples of valid/invalid data

2. **`docs/api-documentation.md`** - Update error codes section
   - Add new error code
   - Add error message
   - Add when error occurs

3. **`docs/README_OLD.md`** - Update business rules section
   - Add high-level description of rule

4. **`docs/testing-guide.md`** - Add test scenarios
   - Test cases for new validation
   - Expected results

---

### Change Type: Configuration Change

**Trigger:** New properties in [`application.yml`](../../app/claims-service/src/main/resources/application.yml) or environment variables

**Docs to Update:**
1. **`docs/configuration-guide.md`** - Add configuration property
   - Property name
   - Description
   - Default value
   - Required/optional
   - Example values

2. **`docs/deployment-guide.md`** - Update deployment steps
   - Add configuration step
   - Update environment setup

3. **`docs/README_OLD.md`** - Update configuration section
   - Add property to configuration overview

---

### Change Type: New Error Code

**Trigger:** New error code in [`CLMAPI.cbl`](../../app/api/CLMAPI.cbl), [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java), or [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js)

**Docs to Update:**
1. **`docs/api-documentation.md`** - Add to error codes section
   - Error code
   - HTTP status
   - Description
   - When it occurs
   - How to resolve

2. **`docs/troubleshooting-guide.md`** - Add troubleshooting entry
   - Error code
   - Common causes
   - Resolution steps

3. **`docs/README_OLD.md`** - Update error handling section
   - Add error code to list

---

### Change Type: JCL Job Change

**Trigger:** Changes to RUNCLAIM.jcl or CLMBATCH.jcl

**Docs to Update:**
1. **`docs/deployment-guide.md`** - Update JCL deployment steps
   - New job parameters
   - New dataset names
   - New job dependencies

2. **`docs/operations-guide.md`** - Update operations procedures
   - How to run job
   - How to monitor job
   - How to troubleshoot failures

3. **`docs/README_OLD.md`** - Update batch processing section
   - Update job descriptions

---

### Change Type: Database Schema Change

**Trigger:** New columns, tables, or indexes

**Docs to Update:**
1. **`docs/database-schema.md`** - Update schema documentation
   - New table/column definitions
   - Data types
   - Constraints
   - Relationships

2. **`docs/migration-guide.md`** - Add migration steps
   - SQL scripts
   - Data migration procedures
   - Rollback procedures

3. **`docs/api-documentation.md`** - Update data models
   - New fields in request/response
   - Field descriptions

---

## ✍️ How to Rewrite Outdated Sections

### Step 1: Identify Outdated Content

**Scan for indicators:**
- Mentions of removed features
- Old endpoint paths
- Deprecated error codes
- Old configuration properties
- Outdated examples
- TODO/FIXME comments
- References to old versions

**Example outdated content in [`README_OLD.md`](../../docs/README_OLD.md):**
```markdown
## API Endpoints

The Claims API provides the following endpoints:

- POST /api/claims - Submit a new claim
- GET /api/claims/{id} - Retrieve claim details

Note: Validation is minimal. Claims are accepted without policy verification.
```

### Step 2: Extract Current Information

**From code analysis:**
- Current endpoint: `POST /api/v1/claims` (versioned)
- New validation: Policy limit validation implemented
- New error code: `AMOUNT_EXCEEDS_LIMIT`

**From [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java):**
```java
@PostMapping("/api/v1/claims")
public ResponseEntity<ClaimResponse> submitClaim(@RequestBody ClaimRequest request) {
    // Validation logic
    if (request.getAmount() > policy.getLimit()) {
        throw new ClaimValidationException("AMOUNT_EXCEEDS_LIMIT");
    }
}
```

**From [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js):**
```javascript
router.post('/api/v1/claims', async (req, res) => {
    // Route to Java service
    const response = await claimService.submitClaim(req.body);
    res.status(201).json(response);
});
```

### Step 3: Rewrite with Current Information

**Updated content:**
```markdown
## API Endpoints

The Claims API provides the following versioned endpoints:

### Submit Claim
- **Endpoint:** `POST /api/v1/claims`
- **Description:** Submit a new claim with comprehensive validation
- **Validation:** 
  - Policy existence verification
  - Claim amount vs policy limit validation
  - Required field validation
- **Error Codes:**
  - `AMOUNT_EXCEEDS_LIMIT` - Claim amount exceeds policy coverage limit
  - `POLICY_NOT_FOUND` - Policy number not found in system
  - `INVALID_CLAIM_DATA` - Required fields missing or invalid

### Retrieve Claim
- **Endpoint:** `GET /api/v1/claims/{id}`
- **Description:** Retrieve claim details by claim ID

For detailed API documentation, see [API Documentation](api-documentation.md).
```

### Step 4: Maintain Consistency

**Ensure consistency across:**
- Endpoint paths (use versioned paths everywhere)
- Error code names (use exact names from code)
- Field names (match request/response schemas)
- Configuration property names (match [`application.yml`](../../app/claims-service/src/main/resources/application.yml))
- Terminology (use same terms as code comments)

---

## 📤 Push Destination Options

### Option 1: Local (Git Repository)

**When to use:**
- Quick updates during development
- Documentation lives in Git
- Version control needed

**Process:**
```bash
# Update local docs
# Commit changes
git add docs/
git commit -m "docs: Update API documentation for NOVA-1247"
git push origin feature/NOVA-1247
```

**Advantages:**
- Version controlled
- Part of code review
- Easy to rollback

**Disadvantages:**
- Not immediately visible to non-developers
- Requires Git access to view

---

### Option 2: SharePoint

**When to use:**
- Documentation for business users
- Compliance documentation
- Formal documentation repository

**Process:**
1. Generate updated documentation
2. Ask user for SharePoint details:
   - Site URL
   - Document library
   - Folder path
3. Use watsonx Orchestrate to push:
   ```
   Orchestrate Skill: SharePoint Document Upload
   Parameters:
     - site_url: https://novasure.sharepoint.com/sites/claims
     - library: Documents
     - folder: API Documentation
     - file_name: Claims API Documentation.docx
     - content: [generated documentation]
   ```

**Advantages:**
- Accessible to business users
- Searchable in SharePoint
- Supports Word/PDF formats

**Disadvantages:**
- Requires SharePoint permissions
- Not version controlled like Git
- May require manual formatting

---

### Option 3: Confluence

**When to use:**
- Team wiki documentation
- Cross-team collaboration
- Rich formatting needed

**Process:**
1. Generate updated documentation in Confluence format
2. Ask user for Confluence details:
   - Space key
   - Parent page ID
   - Page title
3. Use watsonx Orchestrate to push:
   ```
   Orchestrate Skill: Confluence Page Update
   Parameters:
     - space_key: CLAIMS
     - page_id: 123456
     - title: Claims API Documentation
     - content: [generated documentation in Confluence markup]
   ```

**Advantages:**
- Rich formatting (tables, code blocks, diagrams)
- Comments and collaboration features
- Version history built-in

**Disadvantages:**
- Requires Confluence permissions
- Markup conversion needed
- May require page structure setup

---

## 🎬 Example: Trigger and Output

### Example Trigger

**Developer completes task and types:**
```
update docs
```

**Bob analyzes session and detects:**
- Modified [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl) - Added validation logic
- Modified [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java) - Added error handling
- Modified [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js) - Added error response
- Modified [`application.yml`](../../app/claims-service/src/main/resources/application.yml) - Added validation config

---

### Example Output

```markdown
# Documentation Update Analysis

I've analyzed your changes and identified documentation that needs updating.

---

## Changes Detected

### 1. New Validation Rule
**File:** [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:89-123)
**Change:** Added `VALIDATE-CLAIM-AMOUNT-LIMIT` procedure
**Impact:** New validation rule checks if claim amount exceeds policy limit

### 2. New Error Handling
**File:** [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java:95-112)
**Change:** Added handling for `AMOUNT_EXCEEDS_LIMIT` error code
**Impact:** New error response returned to API consumers

### 3. New Error Response
**File:** [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js:78-89)
**Change:** Added error response mapping for validation failure
**Impact:** Gateway returns 400 Bad Request with error details

### 4. New Configuration
**File:** [`application.yml`](../../app/claims-service/src/main/resources/application.yml:45-48)
**Change:** Added `validation.claim-amount.enabled` property
**Impact:** Validation can be toggled via configuration

---

## Documentation Updates Required

### 📄 docs/api-documentation.md

**Section to Update:** Error Codes

**Current Content:**
```markdown
## Error Codes

| Code | HTTP Status | Description |
|------|-------------|-------------|
| POLICY_NOT_FOUND | 404 | Policy number not found |
| INVALID_CLAIM_DATA | 400 | Required fields missing |
```

**Updated Content:**
```markdown
## Error Codes

| Code | HTTP Status | Description | When It Occurs |
|------|-------------|-------------|----------------|
| POLICY_NOT_FOUND | 404 | Policy number not found | Policy number doesn't exist in system |
| INVALID_CLAIM_DATA | 400 | Required fields missing | Required fields are null or invalid format |
| AMOUNT_EXCEEDS_LIMIT | 400 | Claim amount exceeds policy limit | Claim amount is greater than policy coverage limit |

### AMOUNT_EXCEEDS_LIMIT Details

**Error Response:**
```json
{
  "error": "Validation Failed",
  "message": "Claim amount $15000.00 exceeds policy limit $10000.00",
  "code": "AMOUNT_EXCEEDS_LIMIT",
  "timestamp": "2026-05-03T04:00:00Z"
}
```

**Resolution:**
- Verify claim amount is correct
- Check policy coverage limit
- Contact customer to increase coverage if needed
```

---

### 📄 docs/validation-rules.md

**Section to Update:** Claim Validation Rules

**Current Content:**
```markdown
## Claim Validation Rules

1. **Required Fields Validation**
   - Claim ID must be present
   - Policy number must be present
   - Claim amount must be present
```

**Updated Content:**
```markdown
## Claim Validation Rules

1. **Required Fields Validation**
   - Claim ID must be present
   - Policy number must be present
   - Claim amount must be present

2. **Claim Amount vs Policy Limit Validation** ⭐ NEW
   - **Rule:** Claim amount must not exceed policy coverage limit
   - **Implementation:** [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:89-123) - `VALIDATE-CLAIM-AMOUNT-LIMIT`
   - **Error Code:** `AMOUNT_EXCEEDS_LIMIT`
   - **Business Logic:**
     ```
     IF CLAIM-AMOUNT > POLICY-LIMIT THEN
         REJECT with error "Claim amount $X exceeds policy limit $Y"
     END-IF
     ```
   - **Examples:**
     - ✅ Valid: Claim $5,000 with Policy Limit $10,000
     - ✅ Valid: Claim $10,000 with Policy Limit $10,000
     - ❌ Invalid: Claim $15,000 with Policy Limit $10,000
```

---

### 📄 docs/configuration-guide.md

**Section to Update:** Application Configuration

**Current Content:**
```markdown
## Application Configuration

Configuration is managed via `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/claims
```
```

**Updated Content:**
```markdown
## Application Configuration

Configuration is managed via [`application.yml`](../../app/claims-service/src/main/resources/application.yml):

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/claims

validation:
  claim-amount:
    enabled: true  # Enable/disable claim amount validation
    log-failures: true  # Log validation failures for audit
```

### Validation Configuration ⭐ NEW

**Property:** `validation.claim-amount.enabled`
- **Type:** Boolean
- **Default:** `true`
- **Description:** Enable or disable claim amount vs policy limit validation
- **When to disable:** Only for testing or emergency bypass (requires approval)

**Property:** `validation.claim-amount.log-failures`
- **Type:** Boolean
- **Default:** `true`
- **Description:** Log all validation failures to audit log
- **Recommendation:** Always keep enabled for compliance
```

---

### 📄 docs/README_OLD.md

**Section to Update:** Overview and Features

**Current Content:**
```markdown
# Claims Processing System

The Claims Processing System handles insurance claim submissions.

## Features
- Claim submission
- Claim retrieval
- Basic validation
```

**Updated Content:**
```markdown
# Claims Processing System

The Claims Processing System handles insurance claim submissions with comprehensive validation and compliance features.

## Features
- Claim submission with real-time validation
- Claim retrieval and status tracking
- **Comprehensive validation including:**
  - Required field validation
  - Policy existence verification
  - **Claim amount vs policy limit validation** ⭐ NEW
  - Data format validation
- Audit logging for compliance
- Multi-layer architecture (Gateway → Java → COBOL)

## Recent Updates

### Version 1.2.3 (2026-05-03)
- ✨ Added claim amount validation against policy limits
- 🔒 Enhanced audit logging for validation failures
- 📝 New error code: `AMOUNT_EXCEEDS_LIMIT`
- ⚙️ Configurable validation via `application.yml`

For detailed changes, see [CHANGELOG.md](CHANGELOG.md).
```

---

### 📄 CHANGELOG.md

**Section to Update:** Latest Version

**New Entry:**
```markdown
## [1.2.3] - 2026-05-03

### Added
- [NOVA-1247] Claim amount validation against policy coverage limit
  - New validation procedure in [`CLMVAL02.cbl`](../../app/services/CLMVAL02.cbl:89-123)
  - New error code `AMOUNT_EXCEEDS_LIMIT` in [`ClaimController.java`](../../app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java)
  - Error response mapping in [`claimRoutes.js`](../../app/gateway/src/routes/claimRoutes.js:78-89)
  - Configuration property `validation.claim-amount.enabled` in [`application.yml`](../../app/claims-service/src/main/resources/application.yml)

### Impact
- **Downstream Systems:** All 6+ consumer applications must handle new error code
- **Backward Compatible:** Yes - only adds new error response, doesn't change success path
- **Configuration:** Validation can be disabled via config if needed

### Files Modified
- `app/services/CLMVAL02.cbl` - New validation logic
- `app/services/CLMPRC01.cbl` - Call new validation
- `app/api/CLMAPI.cbl` - Error handling
- `app/claims-service/src/main/java/com/novasure/claims/controller/ClaimController.java` - Error handling
- `app/gateway/src/routes/claimRoutes.js` - Error response
- `app/claims-service/src/main/resources/application.yml` - Configuration
```

---

## 📤 Where would you like to push these documentation updates?

Please choose one or more destinations:

1. **Local (Git Repository)** ✅ Recommended
   - Updates will be committed to your feature branch
   - Included in code review
   - Version controlled

2. **SharePoint**
   - Accessible to business users
   - Requires: Site URL, Document Library, Folder Path

3. **Confluence**
   - Team wiki format
   - Requires: Space Key, Parent Page ID

**Your choice:** (type 1, 2, 3, or "1,2" for multiple)
```

---

## 🔧 Activation

This skill activates when:
- Developer types "update docs"
- Developer asks "what docs need updating?"
- Compliance check identifies outdated documentation
- Task completion triggers doc update reminder

---

## 📊 Success Metrics

A good Doc Update should:
- ✅ Identify all affected documentation files
- ✅ Show before/after comparison
- ✅ Reference specific code changes with line numbers
- ✅ Maintain consistency across all docs
- ✅ Provide multiple push destination options
- ✅ Include examples and code snippets
- ✅ Mark new content clearly (⭐ NEW)

---

*This skill eliminates the "documentation is always outdated" problem by making doc updates automatic, accurate, and effortless.*
