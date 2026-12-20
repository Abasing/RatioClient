# Phase 13 - Microsoft Authentication Recovery

## Objective

Recover and reconstruct the Microsoft OAuth 2.0 authentication flow used by
Badlion Client 4.5.12 for Minecraft account authentication.

## Authentication Architecture

The Badlion Client uses Microsoft OAuth 2.0 for Minecraft account authentication.
The flow is split between the Electron launcher (UI) and the native core
(badlion_js.dll, token exchange).

## OAuth Flow (Recovered from app.asar background.js)

```
┌─────────────┐     ┌──────────────────┐     ┌─────────────────┐
│   Renderer  │────▶│   Main Process   │────▶│   Native Core   │
│  (UI)       │     │  (OAuth Window)  │     │  (badlion_js.dll) │
└─────────────┘     └──────────────────┘     └─────────────────┘
       │                   │                      │
       │                   │                      │
       ▼                   ▼                      ▼
   User clicks           Browser loads           Code exchanged for
   "Sign in"             authorize URL           access token at
                                           login.live.com (token
                                           endpoint not statically
                                           recoverable)
```

### Step 1: Authorization Request

The launcher opens a browser window to:

```
https://login.live.com/oauth20_authorize.srf
?client_id=00000000402b5328
&response_type=code
&scope=service%3A%3Auser.auth.xboxlive.com%3A%3AMBI_SSL
&redirect_uri=https%3A%2F%2Flogin.live.com%2Foauth20_desktop.srf
```

### Step 2: User Authentication & Consent

The user signs in with their Microsoft account and authorizes the Badlion Client
application. Microsoft redirects to:

```
https://login.live.com/oauth20_desktop.srf?code=AUTHORIZATION_CODE
```

### Step 3: Code Capture

The main process intercepts the redirect, captures the `code` parameter, and
destroys the browser window. The code is passed to the native core via
`launchApp.microsoftOAuth(code, onData)`.

### Step 4: Token Exchange (Native Core)

The native core exchanges the authorization code for an access token at
`login.live.com`. The exact token endpoint and request format are **not
statically recoverable** from the shipped bundle (grep for `oauth20_token`
returns 0 hits). The exchange is performed inside `badlion_js.dll` and the
HTTP surface is not recoverable.

### Step 5: Token Return

The native core invokes `onData(result)` with the flow result, which the main
process forwards to the renderer as `microsoft-oauth-flow-end`.

## Recovered Code

### OAuth Window (`reconstructed/launcher/src/oauth-window.ts`)

The OAuth window lifecycle is fully recovered:
- Window creation with verify URL
- `will-redirect` interception for code capture
- Cookie cleanup (live.com domains only)
- Flow-end event sending
- Error mapping (access_denied -> 1, server_error -> -22, other -> -23)

### OAuth Surface Driver (`reconstructed/native-core/src/oauth.ts`)

The OAuth surface driver is implemented but requires a `microsoftTokenExchanger`
callback that is **not statically recoverable**. Without it, the driver rejects
with an explicit not-reconstructed error.

## Phase 13 Implementation

### Task 1: OAuth Token Exchanger Implementation

Implement a `microsoftTokenExchanger` that performs the Microsoft OAuth 2.0
authorization code exchange. Since the exact token endpoint is not statically
recoverable, implement based on the standard Microsoft OAuth 2.0 flow:

**Token Endpoint:** `https://login.live.com/oauth20_token.srf` (inferred from
Microsoft OAuth 2.0 documentation)

**Request:**
```
POST https://login.live.com/oauth20_token.srf
Content-Type: application/x-www-form-urlencoded

client_id=00000000402b5328
&code=AUTHORIZATION_CODE
&grant_type=authorization_code
&redirect_uri=https://login.live.com/oauth20_desktop.srf
&client_secret=CLIENT_SECRET
```

**Note:** The `client_secret` is not statically recoverable. It may be embedded
in badlion_js.dll or obtained at runtime.

### Task 2: Account Link Completion

Implement `newMicrosoftAccountCompleter` for the `newMicrosoftOAuth` flow. The
account link protocol is not statically recoverable.

## Implementation Status

| Component | Status | Notes |
| --- | --- | --- |
| OAuth authorize URL | RECOVERED | `https://login.live.com/oauth20_authorize.srf` with client_id, scope, redirect_uri |
| OAuth redirect interception | RECOVERED | `will-redirect` handler captures code |
| Cookie cleanup | RECOVERED | live.com domains cleaned on window close |
| Flow-end event | RECOVERED | `microsoft-oauth-flow-end` forwarded to renderer |
| Error mapping | RECOVERED | access_denied -> 1, server_error -> -22, other -> -23 |
| Token exchanger | NOT RECOVERED | Endpoint and client_secret not statically recoverable |
| Account link completer | NOT RECOVERED | Native protocol not statically recoverable |

## Testing

Without valid Microsoft credentials, the full OAuth flow cannot be tested.
However, the following can be verified:

1. **Authorize URL construction** - Verify the URL is correctly formed
2. **Redirect interception** - Verify the code parameter is extracted from the redirect URL
3. **OAuth surface API** - Verify the `microsoftOAuth`, `newMicrosoftOAuth`, `cancelMicrosoftOAuth` methods have the correct signatures
4. **Error handling** - Verify error codes are correctly mapped

## Blockers

| Blocker | Impact |
| --- | --- |
| Microsoft token endpoint | Cannot complete token exchange without endpoint URL |
| client_secret | Required for token exchange, not statically recoverable |
| Valid Microsoft credentials | Required for end-to-end testing |
| Token endpoint request format | May include additional parameters not statically recoverable |

## Files

- `reconstructed/native-core/src/oauth.ts` - OAuth surface driver
- `reconstructed/launcher/src/oauth-window.ts` - OAuth window management
- `reconnaissance/NETWORK.md` - Network endpoints
- `reconnaissance/PHASE13_AUTH_RECOVERY.md` - This document