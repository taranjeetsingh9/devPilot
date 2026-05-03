# DevPilot Project Architecture

## Complete NovaSure Insurance Technology Stack

This document describes the complete technology architecture built for the DevPilot hackathon project, demonstrating the strangler fig pattern for legacy modernization.

---

## 🏗️ Architecture Overview

```
┌─────────────────────────────────────────────────────────────┐
│                    6 Downstream Consumers                    │
│  BillingSystem │ FraudDetection │ PolicyManagement │        │
│  CustomerPortal │ ReportingEngine │ ComplianceChecker       │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│              Node.js API Gateway (Port 3000)                 │
│  • JWT Authentication                                        │
│  • Rate Limiting (per consumer)                             │
│  • Request/Response Logging                                 │
│  • CORS & Security                                          │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│         Java Spring Boot Claims Service (Port 8081)         │
│  • Business Logic Orchestration                             │
│  • Auto-approval Rules                                      │
│  • SLA Tracking                                             │
│  • Event Publishing                                         │
│  • Audit Trail                                              │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│              COBOL Bridge with Circuit Breaker              │
│  • Retry Logic (3 attempts)                                 │
│  • Timeout Handling (10s connect, 30s read)                │
│  • Response Caching (30s TTL)                               │
