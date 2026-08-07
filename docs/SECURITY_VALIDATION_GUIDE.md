# Security Validation & Hardening Architecture Guide

## 1. Security Compliance & OWASP Top 10 Mitigation Matrix

| Vulnerability Category | Protection Strategy & Implementation | Status |
| :--- | :--- | :--- |
| **A01: Broken Access Control** | Spring Security RBAC annotations (`@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")`), Tenant ID isolation filters | Verified |
| **A02: Cryptographic Failures** | AES-256 GCM database encryption for credentials, HMAC-SHA256 15s QR tokens, TLS 1.3 | Verified |
| **A03: Injection (SQL/XSS/Command)** | JPA Parameterized JPQL queries, Hibernate ORM escaping, React auto-escaping, CSP headers | Verified |
| **A04: Insecure Design** | Rate Limiting (Bucket4j 100 req/min per IP), Decaying 15-second QR attendance tokens | Verified |
| **A05: Security Misconfiguration** | Spring Security SecurityHeaders (HSTS, X-Frame-Options, X-Content-Type-Options, CSP) | Verified |
| **A07: Identification & Auth Failures**| JWT signed with HMAC-SHA512 key, 24-hour token expiry, BCrypt WORK_FACTOR 10 | Verified |

---

## 2. Security Headers & CORS Configuration

```java
// Spring Security HTTP Header Configuration
http.headers(headers -> headers
    .contentSecurityPolicy(csp -> csp.policyDirectives("default-src 'self'; script-src 'self' 'unsafe-inline'; style-src 'self' 'unsafe-inline' https://fonts.googleapis.com; font-src 'self' https://fonts.gstatic.com;"))
    .frameOptions(frame -> frame.deny())
    .xssProtection(xss -> xss.headerValue(XXssProtectionHeaderWriter.HeaderValue.ENABLED_MODE_BLOCK))
    .httpStrictTransportSecurity(hsts -> hsts.includeSubDomains(true).maxAgeInSeconds(31536000))
);
```

---

## 3. RBAC Privilege Enforcement Matrix

| API Path | HTTP Method | Allowed Roles |
| :--- | :--- | :--- |
| `/api/v1/auth/**` | POST | Anonymous / Authenticated |
| `/api/v1/masterdata/**` | GET, POST, PUT, DELETE | `SUPER_ADMIN`, `ADMIN` |
| `/api/v1/timetables/generate` | POST | `SUPER_ADMIN`, `ADMIN`, `DEPT_HEAD` |
| `/api/v1/attendance/qr/generate` | POST | `FACULTY`, `ADMIN` |
| `/api/v1/attendance/qr/submit` | POST | `STUDENT` |
| `/api/v1/student/profile` | GET | `STUDENT`, `ADMIN` |
