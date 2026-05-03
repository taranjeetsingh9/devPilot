# DevPilot — NovaSure Insurance Architecture

## Overview

NovaSure Insurance is a large enterprise insurance company 
running a 3-tier technology stack that represents 15+ years 
of evolution from pure mainframe to modern microservices.
DevPilot uses this realistic codebase to demonstrate AI-powered
developer tooling built on IBM Bob IDE.

---

## Technology Stack
┌─────────────────────────────────────────────────────────┐
│                   DOWNSTREAM CONSUMERS                   │
│  BillingSystem  │  FraudDetection  │  PolicyManagement  │
│  CustomerPortal │  ReportingEngine │  ComplianceChecker  │
└─────────────────────────────┬───────────────────────────┘
│ REST/JSON
┌─────────────────────────────▼───────────────────────────┐
│           Node.js / Express API Gateway                  │
│                      Port 3000                           │
│  • JWT Authentication per consumer                       │
│  • Rate limiting (BillingSystem: 1000/min)               │
│  • Request routing and transformation                    │
│  • Circuit breaker for COBOL unavailability              │
│  • Winston structured logging                            │
└─────────────────────────────┬───────────────────────────┘
│ Internal API
┌─────────────────────────────▼───────────────────────────┐
│          Java Spring Boot Claims Service                 │
│                      Port 8081                           │
│  • Business orchestration and rules engine               │
│  • Auto-approval for claims under $500                   │
│  • Mandatory review for claims over $50,000              │
│  • Event publishing to downstream consumers              │
│  • 7-year audit trail for compliance                     │
│  • SLA tracking (standard 5 days, urgent 24 hours)       │
└─────────────────────────────┬───────────────────────────┘
│ COBOL Integration
┌─────────────────────────────▼───────────────────────────┐
│              COBOL / JCL Mainframe Backend               │
│                   Legacy Layer (2009+)                   │
│                                                          │
│  CLMPRC01.cbl   Core claim processing (502 lines)        │
│  CLMVAL02.cbl   Validation — built independently         │
│  CLMAPI.cbl     API interface for all consumers          │
│  CLMUTL.cbl     Utilities (2021 currency rates)          │
│  CLMCPY.cpy     Claim data copybook                      │
│  POLCPY.cpy     Policy data copybook                     │
│  RUNCLAIM.jcl   On-demand claim processing job           │
│  CLMBATCH.jcl   Nightly batch (runs 2-3 hours)           │
└─────────────────────────────────────────────────────────┘

---

## Layer Details

### Layer 1 — COBOL/JCL Mainframe (2009-present)

The legacy foundation of NovaSure Insurance. Written by
multiple developers over 15+ years with inconsistent
style, hardcoded business rules, and references to
decommissioned systems like LEGASYS (retired 2019).

Key characteristics:
- Cryptic field names: CLM-AMT, POL-TP, CLMT-DT
- Dead code nobody removed
- TODO comments from Dave, Mike, and Sarah
- Duplicate validation logic in CLMPRC01 and CLMVAL02
- JCL batch window: 2:00 AM - 4:00 AM EST daily
- Currency rates last updated 2021

### Layer 2 — Java Spring Boot (2023-present)

Modern orchestration layer implementing the strangler
fig pattern to gradually replace COBOL logic.

Key features:
- ClaimOrchestrationService — core business rules
- CobolIntegrationService — COBOL bridge with retry
- ClaimEventPublisher — notifies 6 downstream consumers
- AuditService — immutable compliance audit trail
- SecurityConfig — ADMIN, ADJUSTER, VIEWER roles
- CobolConfig — circuit breaker after 5 failures

### Layer 3 — Node.js/Express Gateway (2023-present)

Entry point for all 6 downstream consumers.
Handles authentication, rate limiting, and
JSON to COBOL format transformation.

Key features:
- cobolBridge.js — circuit breaker pattern
- claimTransformer.js — date/currency format conversion
- auth.js — JWT validation per consumer
- rateLimiter.js — sliding window algorithm
- consumerConfig.js — 6 consumer profiles

---

## DevPilot AI Layer
┌─────────────────────────────────────────────────────────┐
│                    IBM Bob IDE                           │
│                                                          │
│  .bob/rules/devpilot.md     Project memory & context    │
│  .bob/skills/               5 skill definitions         │
│    task-intelligence.md     Pillar 1                    │
│    access-guide.md          Pillar 2                    │
│    compliance-guardian.md   Pillar 3                    │
│    update-docs.md           Pillar 4                    │
│    api-blame-deflector.md   Pillar 5                    │
└─────────────────────────────┬───────────────────────────┘
│ Python SDK
┌─────────────────────────────▼───────────────────────────┐
│              IBM watsonx.ai Granite                      │
│         ibm/granite-8b-code-instruct                     │
│                                                          │
│  Pillar 4: Doc enhancement — 92% compliance score        │
│  Pillar 5: Incident analysis — 95% confidence score      │
│  Region: US South                                        │
│  Auth: Official IBM Python SDK (ibm-watsonx-ai)          │
└─────────────────────────────────────────────────────────┘

---

## Key Enterprise Patterns

### Strangler Fig Pattern
Modern Java and Node.js layers wrap the COBOL backend.
COBOL remains the source of truth. Java gradually
takes over business logic. Both systems run simultaneously.

### Circuit Breaker
COBOL backend unavailability handled gracefully.
Opens after 5 failures. Closes after 60 seconds.
Mock responses served during COBOL batch window.

### Event-Driven Architecture
Each claim action publishes an event:
- ClaimSubmitted → FraudDetection notified
- ClaimApproved → BillingSystem notified
- ClaimRejected → CustomerPortal notified
- ClaimEscalated → PolicyManagement notified
- ClaimPaid → ReportingEngine notified

### Audit Trail
Every claim action logged with before/after values,
user identity, IP address, and timestamp.
7-year retention for regulatory compliance.
Required for NovaSure annual compliance review.

---

## Environment Promotion
Developer workstation
↓
DEV environment
(local COBOL datasets)
↓
SIT environment
(different dataset names — see RUNCLAIM.jcl)
↓
UAT environment
↓
PRODUCTION

DevPilot Pillar 2 (Access & Environment Guide) generates
the exact promotion steps for each environment transition
based on the type of change being made.

---

## Compliance Framework

NovaSure Insurance operates under strict regulatory
requirements. DevPilot Pillar 3 (Compliance Guardian)
checks all of the following before SIT promotion:
Code Quality
✓ COBOL standards followed
✓ No hardcoded values
✓ Error handling implemented
✓ Logging statements added
Documentation
✓ Technical docs updated
✓ API contract current
✓ Change log entry created
Testing
✓ Unit tests written
✓ Integration tests executed
✓ Regression tests passed
Change Management
✓ SNOW change request created
✓ Change advisory board approval
✓ Rollback plan documented
Security
✓ Security scan completed
✓ No sensitive data exposed
✓ Audit trail implemented

---

## File Structure
devpilot/
├── .bob/
│   ├── rules/
│   │   └── devpilot.md          Bob's project bible
│   └── skills/
│       ├── task-intelligence.md  Pillar 1
│       ├── access-guide.md       Pillar 2
│       ├── compliance-guardian.md Pillar 3
│       ├── update-docs.md        Pillar 4
│       └── api-blame-deflector.md Pillar 5
├── app/
│   ├── api/
│   │   └── CLMAPI.cbl           COBOL API interface
│   ├── services/
│   │   ├── CLMPRC01.cbl         Core claim processing
│   │   └── CLMVAL02.cbl         Claim validation
│   ├── models/
│   │   ├── CLMCPY.cpy           Claim copybook
│   │   └── POLCPY.cpy           Policy copybook
│   ├── utils/
│   │   └── CLMUTL.cbl           Utility functions
│   ├── jcl/
│   │   ├── RUNCLAIM.jcl         On-demand job
│   │   └── CLMBATCH.jcl         Nightly batch job
│   ├── gateway/                 Node.js API gateway
│   │   └── src/
│   │       ├── server.js
│   │       ├── routes/
│   │       ├── middleware/
│   │       ├── services/
│   │       └── config/
│   ├── claims-service/          Java Spring Boot
│   │   └── src/main/java/
│   │       └── com/novasure/claims/
│   ├── watsonx/                 watsonx.ai integration
│   │   └── watsonx_client.py
│   └── logs/
│       └── api_health_log.json  API health data
├── UI/
│   └── dashboard.html           DevPilot dashboard
├── docs/
│   └── README_OLD.md            Intentionally stale docs
├── tests/
├── bob_sessions/                Exported Bob sessions
│   ├── demo1_task_intelligence.md
│   ├── demo2-compliance-guardian.md
│   ├── demo3-api-blame-deflector.md
│   ├── demo4_update_docs.md
│   └── Access_requirement.md
├── test_watsonx.py              watsonx.ai tests
├── dashboard.html               UI mockup
├── README.md                    Project overview
└── ARCHITECTURE.md              This file

---

## Why This Architecture Matters for DevPilot

This codebase represents exactly the kind of system
that makes enterprise developers feel lost:

- COBOL that nobody fully understands anymore
- Java that wraps COBOL in ways that are undocumented
- Node.js that transforms data between formats
- 6 downstream consumers with different requirements
- Compliance steps nobody has written down
- Environments that differ in undocumented ways

DevPilot exists to navigate this complexity so
developers can focus on solving problems instead
of finding them.

---

*NovaSure Insurance is a fictional company created
for the IBM Bob Dev Day Hackathon 2026.*
*DevPilot is built with IBM Bob IDE and watsonx.ai.*

