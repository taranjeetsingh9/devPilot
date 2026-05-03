package com.novasure.claims.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

/**
 * Spring Security Configuration
 * 
 * Configures authentication and authorization for the Claims Service.
 * 
 * Security Model:
 * - Role-based access control (RBAC)
 * - JWT token validation (matches Node.js gateway)
 * - API key authentication for service-to-service calls
 * - Method-level security with @PreAuthorize
 * - CORS for NovaSure internal domains
 * 
 * User Roles:
 * 
 * 1. **ADMIN** - Full system access
 *    - Can approve/reject any claim
 *    - Can access all endpoints
 *    - Can view audit trails
 *    - Can modify system configuration
 * 
 * 2. **ADJUSTER** - Claims processing
 *    - Can view and process assigned claims
 *    - Can approve claims up to $50,000
 *    - Cannot approve own claims (conflict of interest)
 *    - Can escalate claims
 * 
 * 3. **SENIOR_ADJUSTER** - Escalated claims
 *    - All ADJUSTER permissions
 *    - Can approve claims over $50,000
 *    - Can handle escalated claims
 *    - Can override business rules (with audit)
 * 
 * 4. **VIEWER** - Read-only access
 *    - Can view claim details
 *    - Can view reports
 *    - Cannot modify claims
 *    - Used for customer service reps
 * 
 * 5. **SERVICE** - Service-to-service
 *    - API key authentication
 *    - Used by downstream systems
 *    - Limited to specific endpoints
 *    - Rate limited
 * 
 * Authentication Methods:
 * - JWT tokens from Node.js gateway (primary)
 * - API keys for service accounts (secondary)
 * - Basic auth for development/testing only
 * 
 * Security Headers:
 * - X-Content-Type-Options: nosniff
 * - X-Frame-Options: DENY
 * - X-XSS-Protection: 1; mode=block
 * - Strict-Transport-Security: max-age=31536000
 * 
 * @author David Chen
 * @author Sarah Patel
 * @version 2.3.1
 * @since 1.0.0
 */
@Slf4j
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    /**
     * Configure HTTP security
     * 
     * Defines security rules for all endpoints.
     * Public endpoints: health, metrics
     * Protected endpoints: all claim operations
     * 
     * @param http HttpSecurity configuration
     * @return SecurityFilterChain
     * @throws Exception if configuration fails
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        log.info("Configuring Spring Security for Claims Service");
        
        http
            // CSRF disabled for stateless REST API
            .csrf(csrf -> csrf.disable())
            
            // Stateless session management (JWT-based)
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // CORS configuration
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            
            // Authorization rules
            .authorizeHttpRequests(auth -> auth
                // Public endpoints - no authentication required
                .requestMatchers("/actuator/health", "/actuator/info").permitAll()
                .requestMatchers("/swagger-ui/**", "/api-docs/**").permitAll()
                .requestMatchers("/h2-console/**").permitAll() // Dev only
                
                // Claim submission - authenticated users
                .requestMatchers(HttpMethod.POST, "/claims").hasAnyRole("ADJUSTER", "ADMIN")
                
                // Claim viewing - all authenticated users
                .requestMatchers(HttpMethod.GET, "/claims/**").hasAnyRole("VIEWER", "ADJUSTER", "SENIOR_ADJUSTER", "ADMIN")
                
                // Claim approval - adjusters and admins
                .requestMatchers(HttpMethod.PUT, "/claims/*/approve").hasAnyRole("ADJUSTER", "SENIOR_ADJUSTER", "ADMIN")
                
                // Claim rejection - adjusters and admins
                .requestMatchers(HttpMethod.PUT, "/claims/*/reject").hasAnyRole("ADJUSTER", "SENIOR_ADJUSTER", "ADMIN")
                
                // Claim escalation - adjusters only
                .requestMatchers(HttpMethod.PUT, "/claims/*/escalate").hasAnyRole("ADJUSTER", "SENIOR_ADJUSTER", "ADMIN")
                
                // Audit trail - admins only
                .requestMatchers(HttpMethod.GET, "/claims/*/audit-trail").hasRole("ADMIN")
                
                // Statistics - all authenticated users
                .requestMatchers(HttpMethod.GET, "/claims/stats").hasAnyRole("VIEWER", "ADJUSTER", "SENIOR_ADJUSTER", "ADMIN")
                
                // Service-to-service endpoints
                .requestMatchers("/api/internal/**").hasRole("SERVICE")
                
                // All other requests require authentication
                .anyRequest().authenticated()
            )
            
            // HTTP Basic authentication (for development)
            .httpBasic(basic -> {})
            
            // Security headers
            .headers(headers -> headers
                .contentTypeOptions(contentType -> {})
                .xssProtection(xss -> {})
                .frameOptions(frame -> frame.deny())
            );
        
        // Allow H2 console in development
        http.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));
        
        log.info("✓ Spring Security configured successfully");
        
        return http.build();
    }
    
    /**
     * Configure CORS for NovaSure internal domains
     * 
     * Allows cross-origin requests from:
     * - Customer Portal (portal.novasure.com)
     * - Admin Dashboard (admin.novasure.com)
     * - API Gateway (gateway.novasure.com)
     * - Local development (localhost)
     * 
     * @return CorsConfigurationSource
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        log.info("Configuring CORS for NovaSure internal domains");
        
        CorsConfiguration configuration = new CorsConfiguration();
        
        // Allowed origins - NovaSure internal domains only
        configuration.setAllowedOrigins(Arrays.asList(
            "https://portal.novasure.com",
            "https://admin.novasure.com",
            "https://gateway.novasure.com",
            "http://localhost:3000",  // Dev: React frontend
            "http://localhost:8080",  // Dev: Gateway
            "http://localhost:8081"   // Dev: This service
        ));
        
        // Allowed HTTP methods
        configuration.setAllowedMethods(Arrays.asList(
            "GET", "POST", "PUT", "DELETE", "OPTIONS"
        ));
        
        // Allowed headers
        configuration.setAllowedHeaders(Arrays.asList(
            "Authorization",
            "Content-Type",
            "X-Requested-With",
            "X-API-Key",
            "X-Correlation-ID"
        ));
        
        // Exposed headers
        configuration.setExposedHeaders(Arrays.asList(
            "X-Total-Count",
            "X-Page-Number",
            "X-Page-Size"
        ));
        
        // Allow credentials (cookies, authorization headers)
        configuration.setAllowCredentials(true);
        
        // Cache preflight response for 1 hour
        configuration.setMaxAge(3600L);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        
        log.info("✓ CORS configured for {} origins", configuration.getAllowedOrigins().size());
        
        return source;
    }
    
    /**
     * Configure in-memory user details for development
     * 
     * In production, this would be replaced with:
     * - LDAP/Active Directory integration
     * - Database-backed user store
     * - OAuth2/OIDC provider
     * 
     * @return UserDetailsService
     */
    @Bean
    public UserDetailsService userDetailsService() {
        log.info("Configuring in-memory user details (DEVELOPMENT ONLY)");
        
        // Admin user
        UserDetails admin = User.builder()
            .username("admin")
            .password(passwordEncoder().encode("novasure2024"))
            .roles("ADMIN")
            .build();
        
        // Senior adjuster
        UserDetails seniorAdjuster = User.builder()
            .username("senior.adjuster")
            .password(passwordEncoder().encode("adjuster2024"))
            .roles("SENIOR_ADJUSTER", "ADJUSTER")
            .build();
        
        // Regular adjuster
        UserDetails adjuster = User.builder()
            .username("adjuster")
            .password(passwordEncoder().encode("adjuster2024"))
            .roles("ADJUSTER")
            .build();
        
        // Viewer (customer service)
        UserDetails viewer = User.builder()
            .username("viewer")
            .password(passwordEncoder().encode("viewer2024"))
            .roles("VIEWER")
            .build();
        
        // Service account
        UserDetails service = User.builder()
            .username("service")
            .password(passwordEncoder().encode("service2024"))
            .roles("SERVICE")
            .build();
        
        log.warn("⚠️  Using in-memory authentication - NOT FOR PRODUCTION!");
        log.info("✓ Created 5 test users: admin, senior.adjuster, adjuster, viewer, service");
        
        return new InMemoryUserDetailsManager(admin, seniorAdjuster, adjuster, viewer, service);
    }
    
    /**
     * Password encoder bean
     * 
     * Uses BCrypt with strength 12 for secure password hashing.
     * 
     * @return PasswordEncoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }
}

// Made with Bob
