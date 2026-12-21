# Day 31 – Inspecting a JSON Web Token (JWT)

## Task
Inspect a sample JWT and identify its header, claims/payload, and signature segments without sharing a real token.

## JWT structure
A compact signed JWT has three Base64URL-encoded segments separated by dots:

`header.payload.signature`

- **Header:** describes the token type and signing algorithm, for example `{"alg":"HS256","typ":"JWT"}`.
- **Claims/payload:** contains statements such as subject (`sub`), role, issue time (`iat`) and expiry (`exp`). A JWT payload is encoded, not encrypted; do not put passwords or secrets in it.
- **Signature:** cryptographic output used by the server to detect modification. It is not readable JSON.

## Run
From `code/`, run `mvn compile exec:java` only after configuring the exec plugin, or compile and run the class with your IDE. The simple standalone class uses a synthetic sample token and Java's Base64 URL decoder.

## Output
See [output/jwt-inspection.md](output/jwt-inspection.md) for the sample segment breakdown and safety notes.
