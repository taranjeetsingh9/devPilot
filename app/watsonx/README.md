# watsonx.ai Integration for DevPilot

## 🤖 Overview

This module integrates IBM watsonx.ai Granite model into DevPilot for:
- **Incident Pattern Analysis** (Pillar 5: API Blame Deflector)
- **Documentation Enhancement** (Pillar 4: Doc Auto-Updater)

---

## 🚀 Quick Setup

### 1. Install Dependencies

```bash
cd app/watsonx
pip install -r requirements.txt
```

### 2. Configure Credentials

Copy the example environment file:
```bash
cp ../../.env.example ../../.env
```

Edit `.env` and add your watsonx.ai credentials:
```bash
WATSONX_API_KEY=your-api-key-here
WATSONX_PROJECT_ID=your-project-id-here
WATSONX_URL=https://us-south.ml.cloud.ibm.com
```

### 3. Get Your Credentials

**API Key:**
1. Go to [IBM Cloud API Keys](https://cloud.ibm.com/iam/apikeys)
2. Click "Create an IBM Cloud API key"
3. Copy the key (you won't see it again!)

**Project ID:**
1. Go to [watsonx.ai Projects](https://dataplatform.cloud.ibm.com/wx/home?context=wx)
2. Open your project
3. Copy the Project ID from the URL or project settings

---

## 📖 Usage Examples

### Incident Pattern Analysis

```python
from app.watsonx import analyze_incident

# Analyze an incident report
analysis = analyze_incident(
    incident_report="BillingSystem reporting 500 errors at 2:25 PM",
    api_logs=[
        {"timestamp": "2026-05-03T18:25:00Z", "status_code": 200, "response_time_ms": 245},
        # ... more logs
    ],
    recent_changes=[
        "Added validation logic in CLMVAL02.cbl",
        "Updated error handling in ClaimController.java"
    ]
)

print(f"Root Cause: {analysis['root_cause']}")
print(f"Confidence: {analysis['confidence_score']}")
print(f"Patterns: {analysis['patterns']}")
```

**Output:**
```json
{
  "root_cause": "Network connectivity issue in Billing System",
  "patterns": [
    "Similar incident on 2026-04-15 with same client",
    "Billing System timeout pattern detected"
  ],
  "evidence": "Zero requests from BillingSystem during incident window...",
  "recommendations": [
    "Check Billing System network connectivity",
    "Review timeout configuration"
  ],
  "confidence_score": 0.95,
  "watsonx_model": "ibm/granite-13b-chat-v2",
  "timestamp": "2026-05-03T18:45:00Z"
}
```

---

### Documentation Enhancement

```python
from app.watsonx import enhance_docs

# Enhance documentation with enterprise standards
enhanced = enhance_docs(
    current_doc="""
    ## API Endpoints
    POST /api/claims - Submit claim
    """,
    code_changes=[
        "Added AMOUNT_EXCEEDS_LIMIT validation",
        "New error code for policy limit checks"
    ],
    standard="IBM"  # or "Google", "Microsoft"
)

print(enhanced['enhanced_doc'])
print(f"Compliance Score: {enhanced['standard_compliance_score']}")
```

**Output:**
```json
{
  "enhanced_doc": "## API Endpoints\n\n### Submit Claim\n- **Endpoint:** `POST /api/v1/claims`\n- **Description:** Submit a new insurance claim with comprehensive validation\n- **Validation:** Policy limit verification, required field validation\n- **Error Codes:**\n  - `AMOUNT_EXCEEDS_LIMIT` - Claim amount exceeds policy coverage limit\n...",
  "changes_made": [
    "Added versioned endpoint path",
    "Expanded validation description",
    "Added error code documentation",
    "Improved formatting per IBM standards"
  ],
  "standard_compliance_score": 0.92,
  "doc_standard": "IBM",
  "watsonx_model": "ibm/granite-13b-chat-v2",
  "timestamp": "2026-05-03T18:50:00Z"
}
```

---

## 🏗️ Architecture

```
DevPilot (IBM Bob)
    ↓
watsonx_client.py
    ↓
IBM watsonx.ai API
    ↓
Granite Model (ibm/granite-13b-chat-v2)
    ↓
AI-Powered Analysis
```

---

## 🔧 Configuration Options

### Model Selection

Default model: `ibm/granite-13b-chat-v2`

To use a different model, set in `.env`:
```bash
WATSONX_MODEL_ID=ibm/granite-20b-multilingual
```

### API Region

Default region: US South (`https://us-south.ml.cloud.ibm.com`)

For other regions:
```bash
# EU Germany
WATSONX_URL=https://eu-de.ml.cloud.ibm.com

# Japan Tokyo
WATSONX_URL=https://jp-tok.ml.cloud.ibm.com
```

---

## 🧪 Testing

### Test Incident Analysis

```bash
python -c "
from app.watsonx import analyze_incident
result = analyze_incident(
    'Test incident',
    [{'status_code': 200, 'response_time_ms': 100}],
    ['Test change']
)
print(result)
"
```

### Test Documentation Enhancement

```bash
python -c "
from app.watsonx import enhance_docs
result = enhance_docs('# Test Doc', ['Test change'], 'IBM')
print(result)
"
```

---

## 🐛 Troubleshooting

### Error: "WATSONX_API_KEY must be set"

**Solution:** Ensure `.env` file exists and contains valid credentials:
```bash
cat .env
# Should show WATSONX_API_KEY=...
```

### Error: "401 Unauthorized"

**Solution:** API key may be invalid or expired. Generate a new one:
1. Go to [IBM Cloud API Keys](https://cloud.ibm.com/iam/apikeys)
2. Delete old key
3. Create new key
4. Update `.env`

### Error: "403 Forbidden"

**Solution:** Project ID may be incorrect or you don't have access:
1. Verify Project ID in [watsonx.ai](https://dataplatform.cloud.ibm.com/wx/home?context=wx)
2. Ensure you have "Editor" or "Admin" role in the project

### Error: "Connection timeout"

**Solution:** Check network connectivity and API URL:
```bash
curl -v https://us-south.ml.cloud.ibm.com
```

---

## 📊 Performance

**Typical Response Times:**
- Incident Analysis: 2-5 seconds
- Documentation Enhancement: 3-8 seconds

**Token Usage:**
- Incident Analysis: ~500-1000 tokens
- Documentation Enhancement: ~800-2000 tokens

---

## 🔐 Security Best Practices

1. **Never commit `.env` file** - Already in `.gitignore`
2. **Rotate API keys regularly** - Every 90 days recommended
3. **Use least privilege** - Only grant necessary project permissions
4. **Monitor usage** - Check IBM Cloud billing dashboard

---

## 📚 Additional Resources

- [watsonx.ai Documentation](https://www.ibm.com/docs/en/watsonx-as-a-service)
- [Granite Model Details](https://www.ibm.com/products/watsonx-ai/foundation-models)
- [IBM Cloud API Keys](https://cloud.ibm.com/docs/account?topic=account-userapikey)

---

## 🤝 Support

For issues with:
- **DevPilot Integration:** Check `.bob/skills/` documentation
- **watsonx.ai API:** Contact IBM Cloud Support
- **Credentials:** Check IBM Cloud IAM settings

---

*Built for IBM Bob Dev Day Hackathon 2026*
## 🔐 Authentication Architecture

This module uses the **IBM watsonx.ai Python SDK** (`ibm-watsonx-ai`) for authentication, which provides automatic IAM token management:

### Key Components

1. **APIClient with Credentials**: Handles token generation and automatic refresh
   ```python
   from ibm_watsonx_ai import APIClient, Credentials
   
   credentials = Credentials(
       url="https://us-south.ml.cloud.ibm.com",
       api_key="your_api_key"
   )
   client = APIClient(credentials=credentials)
   ```

2. **ModelInference**: Used for text generation with Granite models
   ```python
   from ibm_watsonx_ai.foundation_models import ModelInference
   
   model = ModelInference(
       model_id="ibm/granite-13b-chat-v2",
       credentials={
           "apikey": "your_api_key",
           "url": "https://us-south.ml.cloud.ibm.com"
       },
       project_id="your_project_id"
   )
   ```

### Benefits

- ✅ **No manual token management** - SDK handles it automatically
- ✅ **Automatic token refresh** - No expired token errors
- ✅ **Simplified code** - Focus on business logic, not auth
- ✅ **IBM best practices** - Uses official SDK patterns

### Previous Approach (Deprecated)

The old implementation manually called IAM token endpoints and managed tokens. This is **no longer recommended** as the SDK handles this better.

---
