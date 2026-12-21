# Security Review Checklist

## Sample configuration review

| # | Potential weakness / missing control | Risk | Recommended improvement |
|---|---|---|---|
| 1 | CSRF is disabled globally | Unsafe if browser cookies are later used for authentication | Keep stateless bearer tokens out of automatically sent cookies, or enable CSRF protection for cookie-based authentication |
| 2 | Demo credentials are hard-coded in source | Credentials can be discovered and reused | Use a database or identity provider; store only BCrypt/Argon2 hashes |
| 3 | Signing key is supplied by one environment variable | Weak, leaked, or shared key compromises token trust | Use a secrets manager, strong random key, rotation plan, and separate keys per environment |
| 4 | No refresh-token lifecycle | Long-lived refresh tokens can be stolen and replayed if added carelessly | Rotate refresh tokens, detect reuse, revoke sessions, store hashed identifiers, and protect cookies |
| 5 | No login rate limiting or account lockout | Brute-force and password-spraying attacks | Add rate limits, progressive delays, monitoring, and carefully designed lockout controls |
| 6 | No audit/security event logging | Suspicious login and authorization activity may go unnoticed | Log login success/failure and access denials without logging passwords or full tokens |
| 7 | No HTTPS enforcement in the sample | Tokens and credentials can be exposed in transit | Require HTTPS; configure trusted proxy and secure transport headers |
| 8 | No CORS policy is defined | Browser clients may have broader access than intended | Configure an explicit allowlist of trusted origins, methods, and headers |
| 9 | No account disable/revocation mechanism for issued access tokens | A stolen JWT may remain usable until expiry | Keep access tokens short-lived; check account status or use a revocation/version strategy where required |
| 10 | Roles are loaded from the current user store, but no fine-grained resource ownership rule exists | Role-only access may expose another student's data in a larger application | Add object-level authorization and verify the requested resource belongs to the caller |

## Additional review notes
- Confirm the token algorithm is fixed by server configuration; do not trust an algorithm selected by untrusted token input.
- Validate issuer and audience when tokens are shared across services or environments.
- Keep access-token lifetime short and avoid placing secrets or sensitive personal data in JWT claims.
- Return generic login errors so callers cannot easily enumerate valid usernames.
- Do not expose stack traces or internal security details in API responses.
- Review dependency versions and apply security updates.
- Add automated tests for missing, malformed, expired, tampered, and wrong-role tokens.

## Review conclusion
The sample demonstrates the core authentication and role checks. It is a learning project, not a production-ready identity platform. Production deployment requires the controls above and an environment-specific security review.
