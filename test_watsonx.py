#!/usr/bin/env python3
"""
Quick test script for watsonx.ai integration
Run this to verify your credentials and test the integration
"""

import sys
import os
from pathlib import Path

# Add app directory to path
sys.path.insert(0, str(Path(__file__).parent))

def test_credentials():
    """Test if credentials are configured"""
    print("🔍 Checking watsonx.ai credentials...")
    
    api_key = os.getenv('WATSONX_API_KEY')
    project_id = os.getenv('WATSONX_PROJECT_ID')
    
    if not api_key:
        print("❌ WATSONX_API_KEY not set in .env file")
        return False
    
    if not project_id:
        print("❌ WATSONX_PROJECT_ID not set in .env file")
        return False
    
    print(f"✅ API Key: {api_key[:10]}... (hidden)")
    print(f"✅ Project ID: {project_id}")
    return True


def test_incident_analysis():
    """Test incident analysis with watsonx.ai"""
    print("\n🧪 Testing Incident Analysis...")
    
    try:
        from app.watsonx import analyze_incident
        
        # Sample incident data
        incident_report = """
        From: billing-team@novasure.com
        Subject: Claims API returning 500 errors
        
        Our billing system is experiencing failures when calling your Claims API.
        Time: May 3, 2026 at 2:25 PM EST
        Error: 500 Internal Server Error
        """
        
        api_logs = [
            {
                "timestamp": "2026-05-03T18:25:00Z",
                "status_code": 200,
                "response_time_ms": 245,
                "user_agent": "CustomerPortal/3.0.1"
            },
            {
                "timestamp": "2026-05-03T18:25:15Z",
                "status_code": 201,
                "response_time_ms": 267,
                "user_agent": "AgentDashboard/1.5.2"
            }
        ]
        
        recent_changes = [
            "Added validation logic in CLMVAL02.cbl",
            "Updated error handling in ClaimController.java"
        ]
        
        print("📤 Sending request to watsonx.ai Granite...")
        result = analyze_incident(incident_report, api_logs, recent_changes)
        
        print("\n✅ SUCCESS! watsonx.ai Response:")
        print(f"   Root Cause: {result.get('root_cause', 'N/A')}")
        print(f"   Confidence: {result.get('confidence_score', 0) * 100:.0f}%")
        print(f"   Patterns: {len(result.get('patterns', []))} detected")
        print(f"   Model: {result.get('watsonx_model', 'N/A')}")
        
        if 'error' in result:
            print(f"\n⚠️  Error occurred: {result['error']}")
            return False
        
        return True
        
    except Exception as e:
        print(f"\n❌ Error: {str(e)}")
        import traceback
        traceback.print_exc()
        return False


def test_doc_enhancement():
    """Test documentation enhancement with watsonx.ai"""
    print("\n🧪 Testing Documentation Enhancement...")
    
    try:
        from app.watsonx import enhance_docs
        
        current_doc = """
        ## API Endpoints
        
        POST /api/claims - Submit a new claim
        GET /api/claims/{id} - Get claim details
        """
        
        code_changes = [
            "Added AMOUNT_EXCEEDS_LIMIT validation",
            "New error code for policy limit checks"
        ]
        
        print("📤 Sending request to watsonx.ai Granite...")
        result = enhance_docs(current_doc, code_changes, standard="IBM")
        
        print("\n✅ SUCCESS! watsonx.ai Response:")
        print(f"   Compliance Score: {result.get('standard_compliance_score', 0) * 100:.0f}%")
        print(f"   Changes Made: {len(result.get('changes_made', []))}")
        print(f"   Standard: {result.get('doc_standard', 'N/A')}")
        print(f"   Model: {result.get('watsonx_model', 'N/A')}")
        
        if 'error' in result:
            print(f"\n⚠️  Error occurred: {result['error']}")
            return False
        
        return True
        
    except Exception as e:
        print(f"\n❌ Error: {str(e)}")
        import traceback
        traceback.print_exc()
        return False


def main():
    """Run all tests"""
    print("=" * 60)
    print("🤖 DevPilot watsonx.ai Integration Test")
    print("=" * 60)
    
    # Load environment variables
    from dotenv import load_dotenv
    load_dotenv()
    
    # Test credentials
    if not test_credentials():
        print("\n❌ Please configure your credentials in .env file")
        print("\nSteps:")
        print("1. Get API Key: https://cloud.ibm.com/iam/apikeys")
        print("2. Get Project ID: https://dataplatform.cloud.ibm.com/wx/home?context=wx")
        print("3. Add them to .env file")
        return 1
    
    # Test incident analysis
    incident_success = test_incident_analysis()
    
    # Test doc enhancement
    doc_success = test_doc_enhancement()
    
    # Summary
    print("\n" + "=" * 60)
    print("📊 Test Summary")
    print("=" * 60)
    print(f"Incident Analysis: {'✅ PASS' if incident_success else '❌ FAIL'}")
    print(f"Doc Enhancement:   {'✅ PASS' if doc_success else '❌ FAIL'}")
    
    if incident_success and doc_success:
        print("\n🎉 All tests passed! watsonx.ai integration is working!")
        return 0
    else:
        print("\n⚠️  Some tests failed. Check the errors above.")
        return 1


if __name__ == "__main__":
    sys.exit(main())

# Made with Bob
