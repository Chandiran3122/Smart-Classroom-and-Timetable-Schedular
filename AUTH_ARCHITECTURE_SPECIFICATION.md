# Enterprise Authentication & Authorization Architecture Specification

## Overview
This document specifies the enterprise security, authentication, and Role-Based Access Control (RBAC) architecture for the **AI-Powered Smart Classroom & Timetable Scheduler**.

---

## 1. JWT Authentication Flow

```mermaid
sequenceDiagram
    autonumber
    actor User as Client Application (Web/Mobile)
    participant Gateway as API Gateway / Controller
    participant Auth as AuthService
    participant Sec as Spring Security Context
    participant DB as MySQL Database
    participant Cache as Redis Token Cache

    User->>Gateway: POST /api/v1/auth/login {tenantCode, email, password}
    Gateway->>Auth: login(LoginRequest)
    Auth->>DB: Validate Tenant & User Status (Non-locked, Active)
    Auth->>Auth: Verify BCrypt Password Hash
    alt Bad Password
        Auth->>DB: Increment failed_login_attempts (Lock if >= 5)
        Auth-->>User: 401 Unauthorized Envelope
    else Valid Password
        Auth->>Auth: Reset failed_login_attempts = 0
        Auth->>Auth: Generate Access Token (JWT with JTI, Tenant, Roles)
        Auth->>Auth: Generate Secure Refresh Token UUID
        Auth->>DB: Store Hashed Refresh Token (SHA-256)
        Auth->>DB: Record Login History (IP, Browser, OS, Device)
        Auth-->>User: 200 OK {token, refreshToken, userDetails}
    end

    note over User, Gateway: Subsequent Protected API Requests
    User->>Gateway: GET /api/v1/protected (Header: Bearer AccessToken)
    Gateway->>Cache: Check if JTI is Blacklisted
    alt JTI Blacklisted
        Gateway-->>User: 401 Unauthorized (Token Revoked)
    else JTI Valid
        Gateway->>Sec: Populate SecurityContext (UserPrincipal & Authorities)
        Gateway-->>User: 200 OK Protected Resource
    end
```

---

## 2. RBAC & Permission Hierarchy

```mermaid
graph TD
    SA[Super Admin] --> CA[College Admin]
    CA --> HOD[Head of Department]
    HOD --> FAC[Faculty]
    HOD --> LAB[Lab Assistant]
    CA --> STU[Student]

    subgraph System Permissions
        P1[USER_CREATE / USER_READ / USER_UPDATE / USER_DELETE]
        P2[TIMETABLE_GENERATE / TIMETABLE_PUBLISH / TIMETABLE_OVERRIDE]
        P3[LEAVE_APPLY / LEAVE_APPROVE / SUBSTITUTE_ASSIGN]
        P4[ATTENDANCE_SESSION_START / ATTENDANCE_SCAN]
    end

    SA --> P1
    SA --> P2
    CA --> P2
    HOD --> P3
    FAC --> P3
    FAC --> P4
    STU --> P4
```

---

## 3. REST API Endpoint Catalog

| Endpoint | Method | Security | Summary |
| :--- | :--- | :--- | :--- |
| `/api/v1/auth/login` | `POST` | Public | Authenticate user & issue JWT/Refresh tokens |
| `/api/v1/auth/register` | `POST` | Public | Register new user under tenant |
| `/api/v1/auth/logout` | `POST` | Authenticated | Revoke Access Token JTI & Refresh Token |
| `/api/v1/auth/refresh-token` | `POST` | Public | Renew Access Token using Refresh Token |
| `/api/v1/auth/validate-token` | `POST` | Public | Inspect JWT signature & claims validity |
| `/api/v1/auth/me` | `GET` | Authenticated | Retrieve current user profile & permissions |
| `/api/v1/auth/change-password` | `POST` | Authenticated | Change user password |
| `/api/v1/auth/forgot-password` | `POST` | Public | Request password reset email |
| `/api/v1/auth/reset-password` | `POST` | Public | Reset password using email token |
| `/api/v1/auth/verify-otp` | `POST` | Public | Verify 6-digit OTP code |
| `/api/v1/auth/resend-otp` | `POST` | Public | Resend OTP code |
| `/api/v1/auth/verify-email` | `POST` | Public | Verify email address using token |
| `/api/v1/auth/refresh-session` | `POST` | Authenticated | Refresh active session |
| `/api/v1/auth/invalidate-session`| `POST` | Authenticated | Revoke all active user sessions |
