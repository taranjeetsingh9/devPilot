"""
watsonx.ai Integration Module for DevPilot
Provides AI-powered analysis for incident patterns and documentation standards
"""

import os
import json
from typing import Dict, List, Optional
from datetime import datetime

try:
    from ibm_watsonx_ai.foundation_models import ModelInference
    from ibm_watsonx_ai import APIClient, Credentials
    WATSONX_AVAILABLE = True
except ImportError:
    WATSONX_AVAILABLE = False
    print("⚠️  ibm-watsonx-ai library not installed. Run: pip install ibm-watsonx-ai")


class WatsonxClient:
    """Client for interacting with watsonx.ai API using IBM Python library"""
    
    def __init__(self):
        """Initialize watsonx.ai client with credentials from environment"""
        if not WATSONX_AVAILABLE:
            raise ImportError("ibm-watsonx-ai library is required. Install with: pip install ibm-watsonx-ai")
        
        self.api_key = os.getenv('WATSONX_API_KEY')
        self.project_id = os.getenv('WATSONX_PROJECT_ID')
        self.url = os.getenv('WATSONX_URL', 'https://us-south.ml.cloud.ibm.com')
        
        if not self.api_key or not self.project_id:
            raise ValueError("WATSONX_API_KEY and WATSONX_PROJECT_ID must be set")
        
        self.model_id = "ibm/granite-8b-code-instruct"  # Using Granite 8B Code Instruct model
        
        # Initialize APIClient with credentials (handles token management automatically)
        self.credentials = Credentials(
            url=self.url,
            api_key=self.api_key
        )
        self.client = APIClient(credentials=self.credentials)
        
        # Initialize ModelInference for text generation
        self.model = ModelInference(
            model_id=self.model_id,
            credentials={
                "apikey": self.api_key,
                "url": self.url
            },
            project_id=self.project_id
        )
    
    def analyze_incident_patterns(self,
                                  incident_report: str,
                                  api_logs: List[Dict],
                                  recent_changes: List[str]) -> Dict:
        """
        Analyze incident patterns using watsonx.ai Granite model
        
        Args:
            incident_report: The incident description from another team
            api_logs: Recent API health logs
            recent_changes: List of recent code changes
            
        Returns:
            Dict with root cause analysis, pattern detection, and recommendations
        """
        
        # Prepare context for Granite
        context = self._prepare_incident_context(incident_report, api_logs, recent_changes)
        
        prompt = f"""You are an expert enterprise system analyst specializing in API incident investigation.

INCIDENT REPORT:
{incident_report}

API HEALTH DATA:
{json.dumps(api_logs, indent=2)}

RECENT CHANGES:
{chr(10).join(f"- {change}" for change in recent_changes)}

TASK:
Analyze this incident and provide:
1. Root cause determination (is it the API or the consumer?)
2. Pattern detection (similar incidents, timing patterns)
3. Evidence-based conclusion
4. Recommendations for resolution

Format your response as JSON with keys: root_cause, patterns, evidence, recommendations, confidence_score"""

        try:
            # Use ModelInference.generate() method with parameters
            response = self.model.generate(
                prompt=prompt,
                params={
                    "decoding_method": "greedy",
                    "max_new_tokens": 1000,
                    "temperature": 0.3,
                    "stop_sequences": ["\n\n\n"]
                }
            )
            
            # Extract generated text from response
            generated_text = response.get("results", [{}])[0].get("generated_text", "")
            
            # Parse JSON response from Granite
            try:
                analysis = json.loads(generated_text)
            except json.JSONDecodeError:
                # Fallback if Granite doesn't return valid JSON
                analysis = {
                    "root_cause": "Analysis in progress",
                    "patterns": ["Pattern detection requires valid JSON response"],
                    "evidence": generated_text,
                    "recommendations": ["Review Granite model output format"],
                    "confidence_score": 0.5
                }
            
            analysis["watsonx_model"] = self.model_id
            analysis["timestamp"] = datetime.utcnow().isoformat()
            
            return analysis
            
        except Exception as e:
            return {
                "error": str(e),
                "root_cause": "Unable to analyze with watsonx.ai",
                "patterns": [],
                "evidence": "Analysis failed",
                "recommendations": ["Manual investigation required"],
                "confidence_score": 0.0
            }
    
    def enhance_documentation(self,
                            current_doc: str,
                            code_changes: List[str],
                            doc_standard: str = "IBM") -> Dict:
        """
        Enhance documentation using watsonx.ai to match enterprise standards
        
        Args:
            current_doc: Current documentation text
            code_changes: List of code changes made
            doc_standard: Documentation standard (IBM, Google, etc.)
            
        Returns:
            Dict with enhanced documentation and change summary
        """
        
        prompt = f"""You are a technical documentation expert specializing in {doc_standard} documentation standards.

CURRENT DOCUMENTATION:
{current_doc}

CODE CHANGES:
{chr(10).join(f"- {change}" for change in code_changes)}

TASK:
Rewrite the documentation following {doc_standard} standards. Include:
1. Clear, concise descriptions
2. Updated technical details reflecting code changes
3. Proper formatting and structure
4. API endpoint documentation if applicable
5. Examples where helpful

Format your response as JSON with keys: enhanced_doc, changes_made, standard_compliance_score"""

        try:
            # Use ModelInference.generate() method with parameters
            response = self.model.generate(
                prompt=prompt,
                params={
                    "decoding_method": "greedy",
                    "max_new_tokens": 2000,
                    "temperature": 0.5,
                    "stop_sequences": ["\n\n\n"]
                }
            )
            
            # Extract generated text from response
            generated_text = response.get("results", [{}])[0].get("generated_text", "")
            
            # Parse JSON response
            try:
                enhancement = json.loads(generated_text)
            except json.JSONDecodeError:
                # Fallback
                enhancement = {
                    "enhanced_doc": generated_text,
                    "changes_made": ["Documentation enhanced by watsonx.ai"],
                    "standard_compliance_score": 0.8
                }
            
            enhancement["watsonx_model"] = self.model_id
            enhancement["doc_standard"] = doc_standard
            enhancement["timestamp"] = datetime.utcnow().isoformat()
            
            return enhancement
            
        except Exception as e:
            return {
                "error": str(e),
                "enhanced_doc": current_doc,
                "changes_made": ["Enhancement failed - using original"],
                "standard_compliance_score": 0.0
            }
    
    def _prepare_incident_context(self,
                                  incident: str,
                                  logs: List[Dict],
                                  changes: List[str]) -> str:
        """Prepare formatted context for incident analysis"""
        
        # Extract key metrics from logs
        if logs:
            avg_response_time = sum(log.get('response_time_ms', 0) for log in logs) / len(logs)
            error_count = sum(1 for log in logs if log.get('status_code', 200) >= 400)
            success_rate = ((len(logs) - error_count) / len(logs) * 100) if logs else 0
        else:
            avg_response_time = 0
            error_count = 0
            success_rate = 100
        
        context = f"""
INCIDENT: {incident}

API METRICS:
- Average Response Time: {avg_response_time:.2f}ms
- Error Count: {error_count}
- Success Rate: {success_rate:.1f}%
- Total Requests: {len(logs)}

RECENT CHANGES:
{chr(10).join(f"- {change}" for change in changes)}
"""
        return context


# Convenience functions for easy import
def analyze_incident(incident_report: str, 
                    api_logs: List[Dict],
                    recent_changes: List[str]) -> Dict:
    """Analyze incident using watsonx.ai"""
    client = WatsonxClient()
    return client.analyze_incident_patterns(incident_report, api_logs, recent_changes)


def enhance_docs(current_doc: str,
                code_changes: List[str],
                standard: str = "IBM") -> Dict:
    """Enhance documentation using watsonx.ai"""
    client = WatsonxClient()
    return client.enhance_documentation(current_doc, code_changes, standard)

# Made with Bob
