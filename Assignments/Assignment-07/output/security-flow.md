# Security Flow Diagram

```mermaid
sequenceDiagram
    autonumber
    actor Client
    participant API as Spring Boot API
    participant AM as AuthenticationManager
    participant UDS as UserDetailsService
    participant JWT as JwtService
    participant Filter as JWT Filter
    participant AuthZ as Spring Security Authorization

    Client->>API: POST /api/auth/login (username + password)
    API->>AM: authenticate(credentials)
    AM->>UDS: Load demo user
    UDS-->>AM: User + BCrypt password hash + role
    AM->>AM: Verify password
    AM-->>API: Authentication success
    API->>JWT: Generate signed access token
    JWT-->>API: JWT with subject, roles, issued-at, expiry
    API-->>Client: 200 + access token

    Client->>API: GET protected endpoint + Bearer token
    API->>Filter: Inspect Authorization header
    Filter->>JWT: Parse token and verify signature/expiry
    JWT-->>Filter: Valid claims or validation exception
    Filter->>UDS: Load current user by subject
    UDS-->>Filter: Current authorities
    Filter->>AuthZ: Set SecurityContext
    AuthZ->>AuthZ: Check endpoint role
    alt Required role matches
        AuthZ-->>API: Permit request
        API-->>Client: 200 response
    else Role missing or mismatched
        AuthZ-->>Client: 403 Forbidden
    else Token missing, invalid or expired
        AuthZ-->>Client: 401 Unauthorized
    end
```

## In simple words
1. The client sends username and password to the public login endpoint.
2. Spring Security checks the credentials against the configured user store.
3. On success, the API creates a signed JWT and returns it.
4. The client sends that token in the Authorization header for every protected request.
5. The JWT filter verifies the signature and expiry, then loads the user's current authorities.
6. Spring Security checks whether the user has the role required by the endpoint.
7. The request is allowed only when authentication and role authorization both succeed.
