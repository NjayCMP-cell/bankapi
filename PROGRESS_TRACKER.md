# PROGRESS TRACKER — PATH TO GLOBAL RELEVANCE

**Student:** Nelson Asagwara
**Course:** Zero-to-Hero Java (Phase 1 — The Accidental Programmer)

---

## PHASE 1: THE ACCIDENTAL PROGRAMMER ✅ COMPLETE

### Variables & Primitive Data Types
- [x] Declared `String`, `int`, `boolean` variables
- [x] Printed variables using `System.out.println()`
- [x] Used string concatenation with `+`
- **File:** `AboutMe.java` ✅

### Conditional Logic (if / else if / else)
- [x] Write `AgeChecker.java` using if/else block ✅
- [x] Tested with multiple age values ✅
- [x] Rewrote with correct minor/adult/senior conditions ✅
- **File:** `Agechecker.java` ✅

### Loops (while, for)
- [x] `for` loop — count 1 to 10 ✅
- [x] `while` loop — countdown 5 to 1 ✅
- **File:** `LoopPratice.java` ✅

### Hands-on Projects
- [x] Console-based Calculator — `calculator.java` ✅
- [x] Number Guessing Game — `GuessingGame.java` ✅

---

## PHASE 2: STRUCTURING CODE WITH METHODS & ARRAYS ✅ COMPLETE

### Writing Custom Methods
- [x] Write methods with parameters and return types ✅
- [x] Understand variable scope ✅
- **File:** `MethodPratice.java` ✅

### Arrays
- [x] Single-dimensional array ✅
- [x] Loop through array and calculate total ✅
- **File:** `ArrayPratice.java` ✅

### Hands-on Project
- [x] Student Grading System — `GradingSystem.java` ✅

---

## PHASE 3: THINKING IN OBJECTS (OOP) ✅ COMPLETE

### Classes & Objects
- [x] Built `BankAccount.java` class with constructor, fields and methods ✅
- [x] Created `Main.java` to instantiate and use objects ✅
- [x] Encapsulation (private fields, getters/setters) ✅
- [x] Inheritance — `SavingsAccount.java` extends `BankAccount` ✅

### Hands-on Project
- [x] Full Bank Account Management System ✅

---

## PHASE 4: COLLECTIONS FRAMEWORK ✅ COMPLETE

### ArrayLists
- [x] Create and manipulate an ArrayList ✅
- [x] Add, remove, loop through elements ✅
- **File:** `ArrayListPratice.java` ✅

### HashMaps
- [x] Create and manipulate a HashMap ✅
- [x] Put, get, loop through key-value pairs ✅
- **File:** `HashMapPratice.java` ✅

### String Manipulation
- [x] trim, toUpperCase, length, contains, replace ✅

### Hands-on Project
- [x] Inventory Management System — `InventorySystem.java` ✅

---

## PHASE 5: ERROR HANDLING & FILE I/O ✅ COMPLETE

### Exception Handling
- [x] try-catch blocks ✅
- [x] ArithmeticException, ArrayIndexOutOfBoundsException, NullPointerException ✅
- [x] finally block ✅
- **File:** `ExceptionPratice.java` ✅

### File I/O
- [x] Write data to a .txt file ✅
- [x] Read data from a .txt file ✅
- **File:** `FilePratice.java` ✅

### Hands-on Project
- [x] Bank Account System logs transactions to `transaction.txt` ✅
- **File:** `BankAccount.java` updated ✅

---

## PHASE 5: ERROR HANDLING & FILE I/O ✅ COMPLETE

### Exception Handling
- [x] try-catch blocks ✅
- [x] ArithmeticException, ArrayIndexOutOfBoundsException, NullPointerException ✅
- [x] finally block ✅
- **File:** `ExceptionPratice.java` ✅

### File I/O
- [x] Write data to a .txt file ✅
- [x] Read data from a .txt file ✅
- **File:** `FilePratice.java` ✅

### Hands-on Project
- [x] Bank Account System logs transactions to `transaction.txt` ✅
- **File:** `BankAccount.java` updated ✅

---

## 🏆 ZERO-TO-HERO JAVA CURRICULUM: COMPLETE

All 5 phases done. Ready to move into Spring Boot & Backend Development.

---

## SPRING BOOT PHASE ✅ COMPLETE

### Setup
- [x] Maven installed ✅
- [x] Spring Initializr project generated ✅ (`bankapi`)
- [x] Project extracted to PATH_TO_GLOBAL_RELEVANCE folder ✅
- [x] Ran `mvn spring-boot:run` — app started successfully ✅
- [x] Confirmed Spring Boot running on `http://localhost:8080` ✅

### First REST API Endpoint
- [x] Created `controller` package inside `com.nelson.bankapi` ✅
- [x] Created `HelloController.java` with `@RestController` and `@GetMapping("/hello")` ✅
- [x] Hit `http://localhost:8080/hello` and got response ✅

### Bank API Endpoints
- [x] Created `model/BankAccount.java` ✅
- [x] Created `service/BankAccountService.java` ✅
- [x] Created `controller/BankAccountController.java` ✅
- [x] `POST /accounts` — create account ✅
- [x] `GET /accounts/{id}` — get account ✅
- [x] `GET /accounts/{id}/balance` — check balance ✅
- [x] `POST /accounts/{id}/deposit` — deposit money ✅
- [x] `POST /accounts/{id}/withdraw` — withdraw money ✅
- [x] Tested all endpoints via Postman ✅

---

## NEXT PHASE: DATABASE INTEGRATION ✅ COMPLETE

- [x] PostgreSQL installed ✅
- [x] `bankapi` database created in pgAdmin ✅
- [x] Added PostgreSQL and JPA dependencies to `pom.xml` ✅
- [x] Configured `application.properties` to connect to database ✅
- [x] Created JPA entity from `BankAccount` model (`@Entity`, `@Id`) ✅
- [x] Created `BankAccountRepository` extending `JpaRepository` ✅
- [x] Updated `BankAccountService` to use repository instead of HashMap ✅
- [x] Tested `POST /accounts` — data saved to PostgreSQL ✅
- [x] Verified data in pgAdmin with `SELECT * FROM bank_accounts` ✅

---

## JAVA MASTERY ROADMAP — IN PROGRESS

### PROJECT 1: Student Report System
- [x] Stage 1 — Plain class with grade logic ✅
- [x] Stage 2 — Replaced String grade with Enum ✅
- [x] Stage 3 — Extracted Reportable interface, Student implements it ✅
- [x] Stage 4 — Generics (`ReportGenerator<T>`) ✅
- [x] Checkpoint passed: explained `T extends Reportable` in own words ✅
- **File:** `StudentReportSystem.java` ✅

### PROJECT 2: Library Management System ✅ COMPLETE
- [x] Stage 1 — Plain `Book` class ✅
- [x] Stage 2 — Abstract `LibraryItem` parent class ✅
- [x] Stage 3 — `Magazine` and `DVD` polymorphic children ✅
- [x] Stage 4 — `List<LibraryItem>` collection with for-each loop ✅
- [x] All stage quizzes passed ✅
- **File:** `LibrarySystem.java` ✅

### PROJECT 3: E-Commerce Cart System ✅ COMPLETE
- [x] Stage 1 — Plain for loop filter by price ✅
- [x] Stage 2 — Replaced for loop with lambda + stream ✅
- [x] Stage 3 — Method references with `System.out::println` ✅
- [x] Stage 4 — `.map()` and `.sorted()` with `Double.compare()` ✅
- [x] All stage quizzes passed ✅
- **File:** `EcommerceCart.java` ✅

### PROJECT 4: Clean Architecture System ✅ COMPLETE
- [x] Stage 1 — Custom exceptions (`NotFoundException`, `InvalidDataException`) ✅
- [x] Stage 2 — Generic `Repository<T>` with save, findById, findAll ✅
- [x] Stage 3 — Wired repository with real objects, exception handling in main ✅
- [x] Stage 4 — Validation with null/empty checks and short-circuit evaluation ✅
- [x] All stage quizzes passed ✅
- **File:** `CleanArchSystem.java` ✅

---

## 🏆 JAVA MASTERY ROADMAP: COMPLETE

All 4 projects done. Ready to move into Docker & Containerization.

---

## BANKAPI PRODUCTION REFACTOR — IN PROGRESS

**Goal:** Elevate BankAPI to production-grade quality before Docker phase.

### Phase 1 — DTOs (Data Transfer Objects)
- [x] Create `AccountRequestDTO` — handles incoming account creation payload ✅
- [x] Create `AccountResponseDTO` — controls what data is exposed to the client ✅
- [x] Map `BankAccount` entity to `AccountResponseDTO` via `fromEntity()` static method ✅

### Phase 2 — Custom Exception Handling
- [x] Create `AccountNotFoundException` (extends RuntimeException) ✅
- [x] Create `InsufficientFundsException` (extends RuntimeException) ✅
- [x] Create `GlobalExceptionHandler` with `@RestControllerAdvice` ✅
- [x] Return clean structured error responses from handler ✅

### Phase 3 — Refactor Service & Controller
- [x] Update `BankAccountService` to use DTOs and throw custom exceptions ✅
- [x] Update `BankAccountController` to use DTOs in request/response ✅
- [x] Tested all endpoints via Postman — confirmed clean responses ✅

---

## 🏆 BANKAPI PRODUCTION REFACTOR: COMPLETE

BankAPI is now production-grade. DTOs, custom exceptions, global error handling all in place.
Ready to move into Docker & Containerization.

---

## DOCKER & CONTAINERIZATION ✅ COMPLETE

- [x] Dockerfile created — builds Spring Boot JAR into a container ✅
- [x] `docker-compose.yml` created with `postgres` and `app` services ✅
- [x] Postgres container configured with correct credentials ✅
- [x] App container connects to Postgres via Docker networking ✅
- [x] `docker-compose up --build` — both containers started successfully ✅
- [x] Tested all endpoints via Postman inside Docker environment ✅
  - `POST /accounts` — create account ✅
  - `POST /accounts/{id}/deposit` — deposit ✅
  - `POST /accounts/{id}/withdraw` — withdraw ✅

---

## 🏆 DOCKER & CONTAINERIZATION: COMPLETE

BankAPI is fully containerized. Postgres + Spring Boot running together via Docker Compose.

---

## JWT AUTHENTICATION — ✅ COMPLETE

### Setup
- [x] Added Spring Security and JJWT dependencies to `pom.xml` ✅
- [x] Added `jwt.secret` and `jwt.expiration` to `application.properties` ✅

### Auth Layer
- [x] Created `AuthRequestDTO` — structures incoming username/password payload ✅
- [x] Created `User` entity — maps to `users` table in PostgreSQL ✅
- [x] Created `UserRepository` — `findByUsername` method ✅
- [x] Created `JwtUtil` — generates and validates JWT tokens ✅
- [x] Created `AuthService` — register (BCrypt hashing) and login logic ✅
- [x] Created `AuthController` — `POST /auth/register` and `POST /auth/login` ✅

### Security Layer
- [x] Created `SecurityConfig` — public routes (`/auth/**`) and protected routes (`/accounts/**`) ✅
- [x] Created `JwtFilter` — intercepts every request and validates token ✅
- [x] Added `UserDetailsService` bean — Spring loads users from database ✅

### Testing
- [x] `POST /auth/register` — creates user with hashed password ✅
- [x] `POST /auth/login` — returns JWT token ✅
- [x] `POST /accounts` without token — 403 Forbidden ✅
- [x] `POST /accounts` with valid token — request goes through ✅

---

## 🏆 JWT AUTHENTICATION: COMPLETE

BankAPI is now secured. Only authenticated users can access account endpoints.

---

## BANKAPI FINAL POLISH — IN PROGRESS

**Goal:** Take BankAPI to maximum production quality before AWS deployment.

### Step 1 — Input Validation ✅ COMPLETE
- [x] Reject empty usernames and passwords on register ✅
- [x] Reject negative amounts on deposit and withdraw ✅
- [x] Return clean 400 Bad Request responses for invalid input ✅

### Step 2 — Proper HTTP Status Codes ✅ COMPLETE
- [x] `POST /auth/register` returns 201 Created ✅
- [x] `POST /auth/login` returns 200 OK with JSON token response ✅
- [x] Errors return correct codes (400, 401, 403, 404) ✅

### Step 3 — Structured Token Response ✅ COMPLETE
- [x] Login returns `{"token": "eyJ..."}` instead of a plain string ✅
- [x] Created `AuthResponseDTO` to wrap the token ✅

### Step 4 — Duplicate Username Prevention ✅ COMPLETE
- [x] Check if username already exists before saving ✅
- [x] Return clean error if username is taken ✅

### Step 5 — AWS Deployment ✅ COMPLETE
- [x] Pushed code to GitHub ✅
- [x] Launched AWS EC2 instance (Ubuntu, t3.micro) ✅
- [x] Installed Docker and Java 21 on EC2 ✅
- [x] Cloned repo and ran Docker containers on EC2 ✅
- [x] Opened port 8080 in EC2 security group ✅
- [x] Tested live public URL — API responding from AWS ✅

---

## 🏆 BANKAPI FINAL POLISH: COMPLETE

BankAPI is production-grade and live on AWS. Public URL: http://54.147.220.26:8080

---

*Updated as you complete each task. Every checkbox you tick is a step closer to global relevance.*
