# NJAY — FINAL YEAR PROJECT PLAN
# OOU Computer Science | Nelson Asagwara
# Target: 400 Level Defense

---

## PROJECT IDENTITY

**Name:** NJAY — "Your Money, Your Power"
**Type:** Peer-to-peer digital banking system
**Stack:** Spring Boot + Flutter + PostgreSQL + Redis + RabbitMQ + Docker + AWS EC2
**Live API:** https://api.njay.com.ng (EC2: 13.51.28.90, Stockholm)
**Domain:** njay.com.ng (Whogohost)
**SSL:** Let's Encrypt via Certbot (auto-renews, expires 2026-10-19)
**Mobile:** Flutter 3.44.7, target Android (Redmi 14C, API 35)
**Flutter project:** C:\dev\app\
**Release APK:** C:\dev\app\build\app\outputs\flutter-apk\app-release.apk

---

## CURRENT STATUS (End of 200 Level SIWES)

### What is DONE and WORKING ✅

#### Backend (bankapi)
- [x] Spring Boot REST API — fully structured with DTOs, custom exceptions, GlobalExceptionHandler
- [x] PostgreSQL — 3 tables: users, bank_accounts, transactions
- [x] JWT authentication — register, login, stateless auth via JwtFilter
- [x] BCrypt password hashing
- [x] SecurityConfig — public routes (/auth/**, /paystack/webhook), protected routes (/accounts/**)
- [x] CORS — restricted to njay.com.ng domains and localhost
- [x] Redis caching — balance cached, evicted on deposit/send
- [x] RabbitMQ — async transaction messages on every operation
- [x] P2P send money — POST /accounts/send by @username
- [x] Transaction history — separate table, counterparty field, ordered by createdAt DESC
- [x] Paystack webhook endpoint — HMAC-SHA512 signature verification
- [x] Auto account creation on register (AuthService)
- [x] Self-transfer prevention
- [x] Input validation — @NotBlank, @Positive on all DTOs
- [x] Docker — 4 containers: postgres, redis, rabbitmq, app
- [x] CI/CD — GitHub Actions, auto-deploys on push to main
- [x] AWS EC2 — live, Elastic IP, Nginx reverse proxy, HTTPS

#### Flutter App
- [x] Splash screen — animated fade-in, NJ logo, auto-navigates
- [x] Auth screen — pill toggle Login/Register, date picker, age validation (16+), AnimatedSwitcher
- [x] Dashboard — virtual metallic card, masked balance, pull-to-refresh, activity feed with counterparty
- [x] Send screen — @username field, preset chips, confirmation modal, error banner
- [x] ApiService — all endpoints covered, JWT storage via SharedPreferences, 15s timeout on all calls
- [x] Theme — metallic black (kBg #050505, kCard #121212, kMint #00FF87, kRed #FF3B30, kChrome gradient)
- [x] INTERNET permission in AndroidManifest.xml (release APK fix)
- [x] Timeout handling — TimeoutException caught, 'timeout' sentinel returned to UI

---

## KNOWN GAPS TO FIX (Before Defense)

### Critical — Must Fix
- [ ] **@Transactional on send()** — BankAccountService.send() does two saves (deduct sender, credit recipient). If the app crashes between them, money disappears. Adding @Transactional makes both saves atomic — either both succeed or both roll back. This is a real production bug.
- [ ] **transfer_screen.dart calls ApiService.withdraw()** — withdraw() was removed from ApiService. This file is unused but will cause a compile error if touched. Either delete the file or update it.

### Important — Should Fix
- [ ] **Paystack secret key on EC2** — SSH into EC2 and add `paystack.secret.key=<real_key>` to application.properties. Without this, the webhook endpoint will reject all Paystack payments.
- [ ] **Paystack public key in Flutter** — Replace `pk_test_YOUR_PAYSTACK_PUBLIC_KEY` in paystack_screen.dart with real key from dashboard.paystack.com
- [ ] **Register webhook URL in Paystack dashboard** — Add `https://api.njay.com.ng/paystack/webhook` in Paystack dashboard settings. Without this, Paystack never calls the backend after payment.
- [ ] **App icon** — Convert assets/icon/app_icon.svg to app_icon.png (1024x1024), then run `flutter pub run flutter_launcher_icons` to generate native Android icons.

### Nice to Have
- [ ] **Refresh token pattern** — Current JWT never expires (or has a long expiry). Add short-lived access token (15 min) + long-lived refresh token (7 days). Prevents stolen tokens from being valid forever.
- [ ] **Rate limiting on /auth/login** — Prevent brute force attacks. Spring Boot has libraries for this (Bucket4j).
- [ ] **Deposit screen** — Currently deposit is only via Paystack. Add a simple internal deposit for testing/demo purposes during defense.

---

## 300 LEVEL PLAN — FINISH THE APP

### Semester 1 (First half of 300 level)

#### Fix Critical Gaps
1. Add `@Transactional` to `send()` in BankAccountService.java
2. Fix or delete transfer_screen.dart (remove withdraw() call)
3. SSH into EC2 — add paystack.secret.key to application.properties
4. Replace Paystack public key in Flutter
5. Register webhook URL in Paystack dashboard
6. Test end-to-end Paystack flow with test card: 4084 0840 8408 4081, CVV 408, expiry 01/99

#### Complete the App Icon
1. Convert assets/icon/app_icon.svg to 1024x1024 PNG
2. Run `flutter pub run flutter_launcher_icons`
3. Rebuild release APK

#### Add Unit Tests (Critical for defense)
- Write tests for AuthService — register duplicate username, register success, login wrong password, login success
- Write tests for BankAccountService — deposit, send insufficient funds, send to nonexistent user, self-transfer
- Framework: JUnit 5 + Mockito (already in Spring Boot test starter)
- Target: minimum 10 meaningful tests
- Why: supervisors look for tests. It shows you understand software quality.

### Semester 2 (Second half of 300 level)

#### New Features to Add
1. **Analytics screen** — show total sent, total received, monthly spending chart. Use Flutter's built-in charts or fl_chart package.
2. **Notifications** — use RabbitMQ consumer to trigger push notifications when money is received. Firebase Cloud Messaging (FCM) integrates with Spring Boot.
3. **Account statement** — export transaction history as PDF. Flutter has pdf package.
4. **Password change** — POST /auth/change-password endpoint + Flutter screen.
5. **Profile screen** — show firstName, surname, username, account number. Allow profile photo upload (AWS S3).

#### Security Hardening
1. Add refresh token pattern — short-lived access token + refresh token endpoint
2. Add rate limiting on /auth/login (Bucket4j)
3. Add HTTPS enforcement in SecurityConfig (redirect HTTP to HTTPS)

---

## 400 LEVEL PLAN — DOCUMENTATION & DEFENSE

### First Semester — Write the Project

#### Chapter 1: Introduction
- Background — Nigeria's cash-heavy economy, financial inclusion problem
- Problem statement — existing apps (Opay, Kuda) are closed systems, NJAY is a learning implementation of the same concepts
- Objectives — build a secure, scalable P2P digital banking system
- Scope — mobile app + REST API + cloud deployment
- Significance — demonstrates enterprise-grade software engineering at undergraduate level

#### Chapter 2: Literature Review
- Review existing fintech apps — Opay, Kuda, Flutterwave, Paystack
- Review relevant technologies — REST APIs, JWT, microservices, cloud computing
- Identify gaps your project addresses
- Reference academic papers on mobile banking security, API design

#### Chapter 3: Methodology
- Software Development Life Cycle used (Agile — iterative builds)
- Tools and technologies chosen and WHY
  - Spring Boot — industry standard Java framework
  - Flutter — cross-platform, single codebase
  - PostgreSQL — ACID-compliant relational database
  - Redis — in-memory cache for performance
  - RabbitMQ — async messaging for scalability
  - Docker — containerization for consistent deployment
  - AWS EC2 — cloud hosting
  - GitHub Actions — CI/CD automation
- System requirements (functional and non-functional)

#### Chapter 4: System Design
- Architecture diagram — show all layers (Flutter → Nginx → Spring Boot → PostgreSQL/Redis/RabbitMQ)
- ER diagram — users, bank_accounts, transactions tables with relationships
- API endpoint table — method, URL, auth required, request body, response
- Security design — JWT flow diagram, BCrypt explanation
- Sequence diagrams — login flow, send money flow, Paystack webhook flow
- Use case diagram — register, login, send money, fund via Paystack, view history

#### Chapter 5: Implementation
- Backend implementation — key code snippets with explanation
  - JwtFilter, SecurityConfig, BankAccountService.send(), PaystackController
- Frontend implementation — key Flutter code with explanation
  - ApiService, DashboardScreen, SendScreen
- Database schema — actual SQL CREATE TABLE statements
- Deployment setup — Dockerfile, docker-compose.yml, GitHub Actions workflow
- Screenshots of the running app

#### Chapter 6: Testing
- Unit test results — AuthService tests, BankAccountService tests
- Integration testing — Postman collection screenshots
- API test table — endpoint, input, expected output, actual output, pass/fail
- Security testing — confirm 403 on protected routes without token, confirm 401 on wrong password
- Performance note — Redis cache hit vs miss response time comparison

#### Chapter 7: Conclusion
- Summary of what was built
- Objectives achieved
- Known limitations (Paystack test mode only, no iOS build, refresh token not implemented)
- Future work — iOS app, admin dashboard, loan feature, savings goals, bill payments
- Personal reflection — what you learned

### Second Semester — Defense Preparation

#### Before Defense
- [ ] Final APK built and tested on physical device
- [ ] Live demo working — register, login, send money, view history
- [ ] Paystack test payment working end-to-end
- [ ] All documentation printed and bound
- [ ] Presentation slides (10-15 slides max)
- [ ] Practice demo at least 5 times — know every screen by heart

#### Defense Day Talking Points
- "This is a live system — not a localhost demo. It's deployed on AWS EC2 in Stockholm."
- "The API handles authentication via JWT — the same standard used by Google, Netflix, and every major tech company."
- "Redis caching reduces database load — the same pattern used by Twitter and Instagram."
- "CI/CD means every code change I push automatically deploys to production — this is how real software teams work."
- "I built this from scratch — starting from basic Java variables in 200 level."

---

## ARCHITECTURE SUMMARY (For Documentation)

```
[Flutter App]
     |
     | HTTPS (TLS 1.3)
     v
[Nginx — SSL Termination]
     |
     | HTTP (port 8080)
     v
[Spring Boot — Filter Chain]
     |
     |-- JwtFilter (validates Bearer token)
     |-- SecurityConfig (route permissions)
     |-- Controller (receives request)
     |-- Service (business logic)
     |-- Repository (database queries)
     |
     |-- PostgreSQL (permanent storage)
     |-- Redis (balance cache)
     |-- RabbitMQ (async transaction messages)
```

---

## DATABASE SCHEMA (For Documentation)

```sql
-- Users table
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR UNIQUE NOT NULL,
    password VARCHAR NOT NULL,  -- BCrypt hash
    first_name VARCHAR,
    surname VARCHAR,
    date_of_birth DATE
);

-- Bank accounts table
CREATE TABLE bank_accounts (
    id UUID PRIMARY KEY,
    owner_name VARCHAR,
    username VARCHAR,           -- links to users.username
    balance DECIMAL(19,2)
);

-- Transactions table
CREATE TABLE transactions (
    id UUID PRIMARY KEY,
    account_id UUID,            -- foreign key to bank_accounts.id
    type VARCHAR,               -- DEPOSIT, WITHDRAWAL, SEND, RECEIVE
    amount DECIMAL(19,2),
    counterparty VARCHAR,       -- @username or "Paystack" or null
    created_at TIMESTAMP
);
```

---

## API ENDPOINTS (For Documentation)

| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | /auth/register | None | Register new user, auto-creates bank account |
| POST | /auth/login | None | Returns JWT token + username |
| GET | /accounts | JWT | Get all accounts for logged-in user |
| GET | /accounts/{id} | JWT | Get account details + transaction history |
| POST | /accounts/{id}/deposit | JWT | Deposit money (internal) |
| POST | /accounts/send | JWT | Send money to @username |
| POST | /paystack/webhook | None* | Paystack payment confirmation (*verified via HMAC-SHA512) |

---

## FLUTTER PATH (Set Each PowerShell Session)

```powershell
$env:PATH += ";C:\Users\PC\Downloads\flutter\flutter\bin"
```

---

## EC2 SSH (When Needed)

```bash
ssh -i <key.pem> ubuntu@13.51.28.90
```

---

## DEFENSE ABSTRACT (Ready to Use)

"NJAY is a secure, scalable peer-to-peer digital banking system built on a microservice-inspired architecture and deployed on AWS cloud infrastructure. The system implements industry-standard security protocols including JWT authentication, BCrypt password hashing, and Redis caching for performance optimization. The backend is built with Spring Boot and exposes a RESTful API consumed by a Flutter mobile application. Asynchronous transaction processing is handled via RabbitMQ, and the entire stack is containerized with Docker and deployed via an automated CI/CD pipeline using GitHub Actions. The system supports user registration, authentication, peer-to-peer transfers by username, and payment processing via Paystack integration."

---

*This plan was created at the end of 200 level SIWES. Update it as you complete each item.*
*Every checkbox you tick is a step closer to global relevance.*
