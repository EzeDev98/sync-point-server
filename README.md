<div align="center">

# SyncPoint Server

**The Spring Boot backend for SyncPoint, an offline-first wallet. Users pay each other with no network connection, and the server later verifies, de-duplicates and records every transfer when the device syncs.**

[![Java](https://img.shields.io/badge/Java-21-3498db)](#technology-stack)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-3498db)](#technology-stack)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Flyway-3498db)](#technology-stack)
[![Redis](https://img.shields.io/badge/Redis-Redisson-3498db)](#technology-stack)
[![API](https://img.shields.io/badge/API-REST%20v1-2c3e50)](#api-overview)

</div>

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [The Problem](#the-problem)
3. [The Solution](#the-solution)
4. [Features](#features)
5. [Technology Stack](#technology-stack)
6. [System Architecture](#system-architecture)
7. [Module Architecture](#module-architecture)
8. [Folder Structure](#folder-structure)
9. [Authentication](#authentication)
10. [Offline Transfer Sync](#offline-transfer-sync)
11. [Wallet Security](#wallet-security)
12. [API Overview](#api-overview)
13. [Error Handling](#error-handling)
14. [Configuration](#configuration)
15. [Running Locally](#running-locally)
16. [Testing](#testing)
17. [Deployment](#deployment)
18. [Author](#author)

---

## Project Overview

SyncPoint lets two people pay each other when neither has a working internet connection. The client app moves money from the user's online balance into an offline wallet, signs each offline transfer on the device, and queues it. When the device is back online it pushes the queue here.

This server owns the ledger. It checks every synced transfer's signature, rejects anything it has already seen, locks both wallets, and writes a matching debit and credit. Identity, sign-in and password reset are delegated to [internal-auth-server](https://github.com/EzeDev98/internal-auth-server). The client app is [sync-point-client](https://github.com/EzeDev98/sync-point-client). The client app is [sync-point-client](https://github.com/EzeDev98/sync-point-client).

## The Problem

- **Payments stop when the network does.** In many places connectivity drops often, and most wallets simply refuse to work offline.
- **Offline payments are easy to fake.** A transfer created on a phone with no connection cannot be checked by a server at the moment it happens.
- **Syncing is messy.** Devices retry, reconnect mid-request and send the same batch twice, so a naive server records payments more than once.
- **Concurrent syncs race.** Two devices syncing transfers that touch the same wallet at the same moment can corrupt balances.

## The Solution

- **Signed transfers.** Each wallet registers an ECDSA P-256 public key. Every offline transfer is signed on the device, and the server rejects any transfer whose signature does not verify.
- **Idempotent sync.** Every transfer carries a unique reference. Already-processed references are skipped and returned as they were, so retries are always safe.
- **Ordered, locked processing.** A batch is sorted by creation time, and each transfer takes Redis locks on both wallets in a fixed order to avoid deadlocks.
- **Optimistic locking with retry.** A batch that loses a race on a wallet row is retried automatically.

## Features

- Registration through internal-auth, with automatic wallet creation funded from a system wallet
- Phone number verification by SMS OTP
- Wallet login with lockout after repeated failures
- Transaction PIN: set, change, verify, and reset by SMS OTP
- Registration of the device's signing public key
- Moving funds from the online balance into the offline wallet, and back
- Batch sync of offline transfers with signature checks and idempotency
- Transaction history, single transaction lookup and latest transactions
- Password reset by SMS OTP through internal-auth
- Session tracking: requests from users whose session was ended are rejected
- Session invalidation pushed from internal-auth when an admin signs a user out
- Redis-backed rate limits on sensitive endpoints
- Danger-zone wipe of all data, including the internal-auth tenant
- OpenAPI documentation with Swagger UI
- Errors as RFC 9457 Problem Details

## Technology Stack

| Area | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.2, Spring MVC |
| Security | Spring Security, OAuth2 Resource Server (JWTs from internal-auth) |
| Database | PostgreSQL (production), MySQL (local development) |
| Migrations | Flyway |
| Locks and rate limits | Redis via Redisson |
| Resilience | Spring Retry |
| Signatures | ECDSA P-256 (`SHA256withECDSAinP1363Format`) |
| SMS | Contiguity |
| API docs | springdoc-openapi 2.5 |
| Testing | JUnit 5, Mockito, AssertJ |
| Build | Maven, Docker |

## System Architecture

```mermaid
flowchart LR
    Client["sync-point-client<br/>React PWA"]

    subgraph Server["sync-point-server · Spring Boot"]
        API["REST API<br/>/api/v1"]
        Filters["JWT validation,<br/>active-session check,<br/>rate limits"]
        Modules["Feature modules<br/>wallet, transaction, user,<br/>auth, reset, session, admin"]
    end

    Auth["internal-auth-server<br/>accounts and tokens"]

    Client -- "HTTPS + Bearer token" --> API
    API --> Filters --> Modules
    Filters -. "verify JWT via JWKS" .-> Auth
    Modules -- "register, login,<br/>refresh, password reset" --> Auth
    Auth -- "session invalidation" --> API

    Modules --> PG[("PostgreSQL")]
    Modules --> Redis[("Redis<br/>wallet locks")]
    Filters --> Redis
    Modules -- "PIN reset OTP" --> Contiguity["Contiguity SMS"]
```

Solid arrows are direct calls; the dotted arrow is local JWT verification against internal-auth's public keys.

## Module Architecture

Each feature is a module with the same layers: `web` (controllers), `service`, `repository`, `model`, `dto`, and where needed `mapper`, `enums` and `security`. Cross-cutting code lives in `common`, and every call to internal-auth goes through a single `client` package.

```mermaid
flowchart TB
    user["user<br/>registration"]
    wallet["wallet<br/>login, PIN, signing key,<br/>funding, phone verification"]
    transaction["transaction<br/>sync, history"]
    auth["auth<br/>token refresh"]
    passwordreset["passwordreset"]
    pinreset["pinreset"]
    session["session<br/>logout, invalidation"]
    admin["admin<br/>data wipe"]
    client["client<br/>internal-auth HTTP client"]
    common["common<br/>security, OTP engine,<br/>money, rate limits, errors"]

    user --> wallet
    user --> client
    wallet --> client
    wallet --> session
    auth --> client
    passwordreset --> client
    session --> client
    admin --> client
    transaction --> wallet
    pinreset --> wallet
```

Every module can use `common`.

## Folder Structure

```
sync-point-server/
├── src/main/java/com/sp/syncPoint/
│   ├── client/              # HTTP client and DTOs for internal-auth-server
│   ├── common/              # Security, OTP engine, money, rate limits, errors
│   ├── config/              # Redis, OpenAPI and shared beans
│   └── feature/
│       ├── admin/           # Danger-zone data wipe
│       ├── auth/            # Token refresh
│       ├── passwordreset/   # Password reset through internal-auth
│       ├── pinreset/        # Wallet PIN reset by SMS OTP
│       ├── session/         # Sessions, logout, pushed invalidation
│       ├── transaction/     # Offline transfer sync and history
│       ├── user/            # Users and registration
│       └── wallet/          # Wallets, PINs, signing keys, funding
├── src/main/resources/
│   ├── application.properties
│   ├── application-dev.properties
│   ├── application-prod.properties
│   └── db/migration/        # Flyway migrations
├── src/test/java/           # Unit tests
├── compose.yaml             # Local MySQL
├── Dockerfile
└── pom.xml
```

## Authentication

SyncPoint stores no passwords. Registration, login, token refresh, phone verification and password reset are forwarded to **internal-auth-server**, which returns signed JWTs.

- Every request carries an internal-auth access token, which is verified locally against internal-auth's JWKS.
- Each user has a local session row. `ActiveSessionFilter` rejects requests from a user whose session has ended, returning `SESSION_REVOKED`.
- When an admin signs a user out in internal-auth, it calls `POST /admin/sessions/invalidate-by-username` here straight away, protected by a shared secret.
- Wallet-level actions add a second factor: the transaction PIN.

## Offline Transfer Sync

```mermaid
sequenceDiagram
    participant Device as Client device
    participant API as sync-point-server
    participant Redis
    participant DB as PostgreSQL

    Device->>Device: Sign transfer with wallet's private key
    Device->>Device: Queue while offline
    Device->>API: POST /wallet/sync-transaction (batch)
    API->>API: Validate every transfer
    API->>DB: Find references already processed
    API->>API: Skip duplicates, sort the rest by createdAt
    loop Each new transfer
        API->>API: Verify ECDSA signature with sender's public key
        API->>Redis: Lock sender and receiver wallets (fixed order)
        API->>DB: Write debit and credit entries
        API->>Redis: Release locks
    end
    API-->>Device: Completed, failed and skipped transfers
```

The signed message is a canonical string of the transfer's references, wallet ids, amount in kobo, currency and timestamp, so changing any field invalidates the signature.

## Wallet Security

- PINs are hashed, never stored in plain text
- A wallet locks for 30 minutes after 5 failed logins
- PIN changes lock for 15 minutes after 3 failed attempts
- A new PIN cannot be the same as the current one
- Offline funding is capped by each wallet's offline limit
- Funding and withdrawal requests carry a request reference, so a retried request returns the original result instead of moving money twice
- Users can only read and change their own wallet and transactions
- All amounts use fixed-precision `BigDecimal` with consistent rounding

## API Overview

All endpoints sit under `/api/v1`. Full request and response schemas are in Swagger UI at `/swagger-ui.html`.

| Area | Endpoints |
|---|---|
| Registration | `POST /register-user` |
| Phone verification | `POST /phone-number/verify`, `POST /phone-number/resend-verification` |
| Wallet | `POST /wallet/login`, `POST /wallet/set-pin`, `PUT /wallet/change-pin`, `POST /wallet/verify/pin`, `POST /wallet/signing-key`, `GET /wallet/has-pin`, `GET /wallet/verify/account` |
| Funding | `POST /wallet/funding/offline`, `POST /wallet/transfer/online`, `POST /save/mirror-balance` |
| Transactions | `POST /wallet/sync-transaction`, `GET /transactions`, `GET /transactions/all`, `GET /transactions/{spId}`, `GET /transactions/latest/{spId}` |
| Tokens and logout | `POST /auth/refresh-token`, `POST /logout/user` |
| Password reset | `POST /password-reset/request`, `/verify-otp`, `/complete` |
| PIN reset | `POST /pin-reset/request`, `/verify-otp`, `/complete` |
| Internal | `POST /admin/sessions/invalidate-by-username`, `POST /admin/reset/wipe` |

## Error Handling

Errors are returned as RFC 9457 Problem Details:

```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "You don't have enough funds in your wallet"
}
```

A single `GlobalExceptionHandler` maps each exception type to its HTTP status. Errors from internal-auth keep their original status and message.

## Configuration

Configuration lives in `application.properties`, with `dev`, `prod` and `test` profiles. Secrets come from environment variables.

| Variable | Purpose |
|---|---|
| `PORT`, `BASE_URL` | Server port (default `2000`) and public URL |
| `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD` | Production database |
| `INTERNAL_AUTH_BASE_URL` | internal-auth API URL |
| `INTERNAL_AUTH_ISSUER_URL` | Token issuer used to verify JWTs |
| `INTERNAL_AUTH_CLIENT_ID`, `INTERNAL_AUTH_CLIENT_SECRET` | SyncPoint's client credentials in internal-auth |
| `CONTIGUITY_API_KEY` | SMS delivery for PIN reset OTPs |
| `APP_SESSION_INVALIDATE_SECRET` | Shared secret for pushed session invalidation |
| `APP_RESET_SECRET` | Secret required by the data wipe |
| `INTERNAL_AUTH_RESET_SECRET` | Secret for asking internal-auth to wipe SyncPoint's tenant |
| `REDIS_HOST`, `REDIS_PORT`, `REDIS_PASSWORD` | Locks and rate limits |

OTPs fall back to logging when no SMS provider is configured.

## Running Locally

Requirements: Java 21, MySQL, Redis and a running internal-auth-server.

```bash
git clone https://github.com/EzeDev98/sync-point-server.git
cd sync-point-server
./mvnw spring-boot:run
```

The `dev` profile uses MySQL with Hibernate managing the schema. Swagger UI is at `/swagger-ui.html`.

## Testing

```bash
./mvnw test
```

Unit tests cover transfer sync and idempotency, transaction validation, wallet funding, PIN rules and PIN changes, wallet provisioning, the OTP reset engine, registration validation and the exception handler.

## Deployment

The service ships as a Docker image built by the multi-stage `Dockerfile` and listens on port `2000`. In production it runs with the `prod` profile against PostgreSQL and Redis, with Flyway applying migrations on startup.

## Author

**Eze Moses John**
Built by Building with Eze.
