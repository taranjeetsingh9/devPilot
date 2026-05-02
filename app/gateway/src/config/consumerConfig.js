/**
 * Consumer Configuration
 * 
 * Configuration for all 6 downstream consumers of the NovaSure API Gateway.
 * Each consumer has different requirements, SLAs, and contact information.
 * 
 * This configuration is used for:
 * - Rate limiting
 * - Permission management
 * - Notification routing
 * - SLA monitoring
 * - Incident escalation
 * 
 * Created: 2023-09-01 by Mike Johnson
 * Modified: 2026-04-15 by Sarah Chen - Updated contact information
 */

const CONSUMER_PROFILES = {
  'billing-system': {
    id: 'billing-system',
    name: 'BillingSystem',
    description: 'Handles claim payments, invoicing, and financial reconciliation',
    
    // Team information
    team: {
      name: 'Billing & Payments Team',
      lead: 'Jennifer Martinez',
      email: 'billing-team@novasure.com',
      slack: '#billing-team',
      oncall: '+1-555-0101'
    },
    
    // Technical contacts
    technical_contacts: [
      {
        name: 'Jennifer Martinez',
        role: 'Tech Lead',
        email: 'jennifer.martinez@novasure.com',
        phone: '+1-555-0101'
      },
      {
        name: 'Robert Chen',
        role: 'Senior Developer',
        email: 'robert.chen@novasure.com',
        phone: '+1-555-0102'
      }
    ],
    
    // Rate limits
    rate_limits: {
      requests_per_minute: 1000,
      burst_allowance: 1200,
      daily_quota: 1000000
    },
    
    // SLA requirements
    sla: {
      availability: '99.9%',
      response_time_p95: '500ms',
      response_time_p99: '1000ms',
      error_rate_max: '0.1%'
    },
    
    // Allowed endpoints
    allowed_endpoints: [
      '/api/v2/claims/submit',
      '/api/v2/claims/:claimId/status',
      '/api/v2/claims/bulk-submit',
      '/api/v2/policies/:policyId',
      '/api/v2/policies/:policyId/claims'
    ],
    
    // Notification preferences
    notifications: {
      rate_limit_warning: true,
      api_degradation: true,
      maintenance_window: true,
      breaking_changes: true,
      channels: ['email', 'slack', 'pagerduty']
    },
    
    // Usage patterns
    usage_patterns: {
      peak_hours: '9:00-17:00 EST',
      peak_days: 'End of month (28-31)',
      batch_processing: 'Daily at 23:00 EST',
      notes: 'Heavy usage during end-of-month billing cycle'
    },
    
    // Integration notes
    notes: [
      'Critical path for payment processing',
      'Requires high availability and fast response times',
      'Uses bulk-submit endpoint for batch processing',
      'Escalate any issues immediately to billing team'
    ]
  },
  
  'fraud-detection': {
    id: 'fraud-detection',
    name: 'FraudDetection',
    description: 'Real-time fraud detection and suspicious claim identification',
    
    team: {
      name: 'Fraud Prevention Team',
      lead: 'David Thompson',
      email: 'fraud-team@novasure.com',
      slack: '#fraud-detection',
      oncall: '+1-555-0201'
    },
    
    technical_contacts: [
      {
        name: 'David Thompson',
        role: 'Fraud Analytics Lead',
        email: 'david.thompson@novasure.com',
        phone: '+1-555-0201'
      }
    ],
    
    rate_limits: {
      requests_per_minute: 500,
      burst_allowance: 600,
      daily_quota: 500000
    },
    
    sla: {
      availability: '99.5%',
      response_time_p95: '1000ms',
      response_time_p99: '2000ms',
      error_rate_max: '0.5%'
    },
    
    allowed_endpoints: [
      '/api/v2/claims/:claimId/status',
      '/api/v2/claims/:claimId/history',
      '/api/v2/claims/:claimId/escalate',
      '/api/v2/policies/:policyId'
    ],
    
    notifications: {
      rate_limit_warning: true,
      api_degradation: true,
      maintenance_window: true,
      breaking_changes: true,
      channels: ['email', 'slack']
    },
    
    usage_patterns: {
      peak_hours: '24/7 real-time monitoring',
      peak_days: 'All days',
      batch_processing: 'Hourly fraud analysis',
      notes: 'Continuous real-time fraud checks on all claims'
    },
    
    notes: [
      'Real-time fraud detection system',
      'Requires low latency for fraud checks',
      'Can escalate suspicious claims',
      'Integrates with external fraud databases'
    ]
  },
  
  'policy-management': {
    id: 'policy-management',
    name: 'PolicyManagement',
    description: 'Policy CRUD operations and policy lifecycle management',
    
    team: {
      name: 'Policy Administration Team',
      lead: 'Lisa Anderson',
      email: 'policy-team@novasure.com',
      slack: '#policy-admin',
      oncall: '+1-555-0301'
    },
    
    technical_contacts: [
      {
        name: 'Lisa Anderson',
        role: 'Policy Systems Lead',
        email: 'lisa.anderson@novasure.com',
        phone: '+1-555-0301'
      }
    ],
    
    rate_limits: {
      requests_per_minute: 300,
      burst_allowance: 360,
      daily_quota: 300000
    },
    
    sla: {
      availability: '99.5%',
      response_time_p95: '800ms',
      response_time_p99: '1500ms',
      error_rate_max: '0.3%'
    },
    
    allowed_endpoints: [
      '/api/v2/claims/submit',
      '/api/v2/claims/:claimId/status',
      '/api/v2/claims/:claimId/escalate',
      '/api/v2/claims/:claimId/withdraw',
      '/api/v2/policies/:policyId',
      '/api/v2/policies/:policyId/claims',
      '/api/v2/policies/:policyId/validate',
      '/api/v2/policies/:policyId/update-coverage'
    ],
    
    notifications: {
      rate_limit_warning: true,
      api_degradation: true,
      maintenance_window: true,
      breaking_changes: true,
      channels: ['email', 'slack']
    },
    
    usage_patterns: {
      peak_hours: '9:00-17:00 EST',
      peak_days: 'Monday-Friday',
      batch_processing: 'None',
      notes: 'Moderate usage during business hours'
    },
    
    notes: [
      'Manages policy lifecycle and updates',
      'Can submit and withdraw claims',
      'Requires policy validation capabilities',
      'Integrates with underwriting system'
    ]
  },
  
  'customer-portal': {
    id: 'customer-portal',
    name: 'CustomerPortal',
    description: 'End-user facing web portal for policyholders',
    
    team: {
      name: 'Customer Experience Team',
      lead: 'Michael Rodriguez',
      email: 'customer-portal@novasure.com',
      slack: '#customer-portal',
      oncall: '+1-555-0401'
    },
    
    technical_contacts: [
      {
        name: 'Michael Rodriguez',
        role: 'Portal Tech Lead',
        email: 'michael.rodriguez@novasure.com',
        phone: '+1-555-0401'
      }
    ],
    
    rate_limits: {
      requests_per_minute: 100,
      burst_allowance: 120,
      daily_quota: 100000
    },
    
    sla: {
      availability: '99.9%',
      response_time_p95: '500ms',
      response_time_p99: '1000ms',
      error_rate_max: '0.1%'
    },
    
    allowed_endpoints: [
      '/api/v2/claims/submit',
      '/api/v2/claims/:claimId/status',
      '/api/v2/claims/:claimId/history',
      '/api/v2/claims/:claimId/withdraw',
      '/api/v2/policies/:policyId',
      '/api/v2/policies/:policyId/claims'
    ],
    
    notifications: {
      rate_limit_warning: true,
      api_degradation: true,
      maintenance_window: true,
      breaking_changes: true,
      channels: ['email', 'slack', 'statuspage']
    },
    
    usage_patterns: {
      peak_hours: '12:00-14:00 EST (lunch hour)',
      peak_days: 'Monday, Friday',
      batch_processing: 'None',
      notes: 'End-user traffic, protect backend from overload'
    },
    
    notes: [
      'End-user facing application',
      'Rate limited to protect backend',
      'Read-only access to own data only',
      'High availability required for customer satisfaction',
      'Any downtime directly impacts customer experience'
    ]
  },
  
  'reporting-engine': {
    id: 'reporting-engine',
    name: 'ReportingEngine',
    description: 'Business intelligence and analytics reporting',
    
    team: {
      name: 'Data Analytics Team',
      lead: 'Emily Watson',
      email: 'analytics-team@novasure.com',
      slack: '#data-analytics',
      oncall: '+1-555-0501'
    },
    
    technical_contacts: [
      {
        name: 'Emily Watson',
        role: 'Analytics Lead',
        email: 'emily.watson@novasure.com',
        phone: '+1-555-0501'
      }
    ],
    
    rate_limits: {
      requests_per_minute: 200,
      burst_allowance: 240,
      daily_quota: 200000
    },
    
    sla: {
      availability: '99.0%',
      response_time_p95: '2000ms',
      response_time_p99: '5000ms',
      error_rate_max: '1.0%'
    },
    
    allowed_endpoints: [
      '/api/v2/claims/:claimId/status',
      '/api/v2/claims/:claimId/history',
      '/api/v2/policies/:policyId',
      '/api/v2/policies/:policyId/claims',
      '/api/v2/policies/search'
    ],
    
    notifications: {
      rate_limit_warning: false,
      api_degradation: true,
      maintenance_window: true,
      breaking_changes: true,
      channels: ['email']
    },
    
    usage_patterns: {
      peak_hours: 'Off-hours (18:00-06:00 EST)',
      peak_days: 'All days',
      batch_processing: 'Nightly at 02:00 EST',
      notes: 'Batch queries, can tolerate slower response times'
    },
    
    notes: [
      'Batch analytics and reporting',
      'Can tolerate slower response times',
      'Runs during off-peak hours',
      'Read-only access',
      'Large data queries - may impact performance'
    ]
  },
  
  'compliance-checker': {
    id: 'compliance-checker',
    name: 'ComplianceChecker',
    description: 'Regulatory compliance monitoring and audit trail',
    
    team: {
      name: 'Compliance & Audit Team',
      lead: 'Patricia Williams',
      email: 'compliance-team@novasure.com',
      slack: '#compliance',
      oncall: '+1-555-0601'
    },
    
    technical_contacts: [
      {
        name: 'Patricia Williams',
        role: 'Compliance Systems Lead',
        email: 'patricia.williams@novasure.com',
        phone: '+1-555-0601'
      }
    ],
    
    rate_limits: {
      requests_per_minute: 150,
      burst_allowance: 180,
      daily_quota: 150000
    },
    
    sla: {
      availability: '99.5%',
      response_time_p95: '1000ms',
      response_time_p99: '2000ms',
      error_rate_max: '0.5%'
    },
    
    allowed_endpoints: [
      '/api/v2/claims/:claimId/status',
      '/api/v2/claims/:claimId/history',
      '/api/v2/policies/:policyId',
      '/api/v2/policies/:policyId/claims'
    ],
    
    notifications: {
      rate_limit_warning: true,
      api_degradation: true,
      maintenance_window: true,
      breaking_changes: true,
      channels: ['email', 'slack']
    },
    
    usage_patterns: {
      peak_hours: '9:00-17:00 EST',
      peak_days: 'Monday-Friday',
      batch_processing: 'Weekly compliance reports',
      notes: 'Periodic compliance checks and audit trail reviews'
    },
    
    notes: [
      'Regulatory compliance monitoring',
      'Requires full audit trail access',
      'Admin-level permissions',
      'Critical for regulatory reporting',
      'Must maintain complete audit logs'
    ]
  }
};

/**
 * Get consumer profile by ID
 */
function getConsumerProfile(consumerId) {
  return CONSUMER_PROFILES[consumerId] || null;
}

/**
 * Get all consumer profiles
 */
function getAllConsumerProfiles() {
  return Object.values(CONSUMER_PROFILES);
}

/**
 * Get consumer contact information
 */
function getConsumerContacts(consumerId) {
  const profile = CONSUMER_PROFILES[consumerId];
  return profile ? {
    team: profile.team,
    technical_contacts: profile.technical_contacts
  } : null;
}

/**
 * Check if consumer is allowed to access endpoint
 */
function isEndpointAllowed(consumerId, endpoint) {
  const profile = CONSUMER_PROFILES[consumerId];
  if (!profile) return false;
  
  return profile.allowed_endpoints.some(allowed => {
    // Simple pattern matching (in production, use proper route matching)
    const pattern = allowed.replace(':claimId', '[^/]+').replace(':policyId', '[^/]+');
    const regex = new RegExp(`^${pattern}$`);
    return regex.test(endpoint);
  });
}

module.exports = {
  CONSUMER_PROFILES,
  getConsumerProfile,
  getAllConsumerProfiles,
  getConsumerContacts,
  isEndpointAllowed
};

// Made with Bob
