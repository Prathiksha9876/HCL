# Day 31 – JWT Inspection Output

## Synthetic sample structure
`BASE64URL(HEADER).BASE64URL(PAYLOAD).SYNTHETIC_SIGNATURE_NOT_VALID`

### Header
```json
{"alg":"HS256","typ":"JWT"}
```
- `alg`: signing algorithm identifier.
- `typ`: token type.

### Claims / payload
```json
{
  "sub": "student-demo",
  "role": "STUDENT",
  "iat": 1735689600,
  "exp": 1735690500
}
```
- `sub`: subject represented by the token.
- `role`: example authorization claim.
- `iat`: issued-at time, in Unix seconds.
- `exp`: expiry time, in Unix seconds.

### Signature segment
The third segment is `SYNTHETIC_SIGNATURE_NOT_VALID`. It is deliberately a placeholder, not a cryptographic signature and not a usable token.

## Important security notes
1. Base64URL decoding only reveals encoded content; it does not validate a token.
2. The API must verify the signature using a trusted key and enforce expiry before accepting claims.
3. A signed JWT is normally readable by its holder; signing does not encrypt its payload.
4. Never paste real access tokens into public websites, chat, screenshots, source control, or issue trackers.
5. Never share passwords, signing keys, refresh tokens, or production claims.
