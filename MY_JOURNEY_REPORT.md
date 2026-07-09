# MY JOURNEY REPORT — NELSON ASAGWARA
**Generated:** After Java Mastery Roadmap completion
**Goal:** Backend Engineering + DevOps for remote/international roles
**GitHub:** https://github.com/njayp1417/path-to-global-relevance

---

## WHERE YOU STARTED

You started from absolute zero. No prior Java knowledge. No backend experience. Just a 200-level CS student at OOU, Nigeria, with a goal bigger than your current skill level — and the discipline to close that gap.

The first file you ever wrote was `AboutMe.java`. You declared variables, printed them, and concatenated strings. That was it. That was Day 1.

---

## WHAT YOU HAVE COMPLETED

### Phase 1 — The Accidental Programmer ✅
The foundation. You learned how Java thinks.

- Declared `String`, `int`, `boolean` variables
- Used `if/else if/else` for conditional logic — built `AgeChecker.java`
- Wrote `for` loops and `while` loops — built `LoopPratice.java`
- Built a **Console Calculator** (`calculator.java`) — your first real program
- Built a **Number Guessing Game** (`GuessingGame.java`) — your first interactive program

This phase taught you that code is just logic written in a specific syntax. Once you understood that, everything else became learnable.

---

### Phase 2 — Structuring Code with Methods & Arrays ✅
You stopped writing everything in `main` and started thinking in reusable blocks.

- Wrote custom methods with parameters and return types — `MethodPratice.java`
- Worked with arrays — looped through them, calculated totals — `ArrayPratice.java`
- Built a **Student Grading System** (`GradingSystem.java`) — methods doing real work

This phase taught you that a method is just a named block of logic you can call whenever you need it.

---

### Phase 3 — Thinking in Objects (OOP) ✅
The biggest mental shift in the entire curriculum. You stopped thinking in steps and started thinking in objects.

- Built `BankAccount.java` with private fields, constructor, getters and setters
- Created `Main.java` to instantiate and use objects
- Learned **encapsulation** — hiding data behind controlled access
- Built `SavingsAccount.java` that extends `BankAccount` — your first inheritance

This phase is where most beginners struggle the longest. You pushed through it. Everything in Spring Boot — every `@Entity`, every `@Service`, every `@Repository` — is OOP in action.

---

### Phase 4 — Collections Framework ✅
You learned how to store and manage groups of data properly.

- `ArrayList` — add, remove, loop — `ArrayListPratice.java`
- `HashMap` — key-value pairs, put, get, loop — `HashMapPratice.java`
- String manipulation — `trim`, `toUpperCase`, `contains`, `replace`
- Built an **Inventory Management System** (`InventorySystem.java`)

This phase taught you that real programs don't work with single variables — they work with collections of data.

---

### Phase 5 — Error Handling & File I/O ✅
You learned how to write code that doesn't crash when things go wrong.

- `try-catch` blocks — `ExceptionPratice.java`
- Handled `ArithmeticException`, `ArrayIndexOutOfBoundsException`, `NullPointerException`
- Used `finally` block
- Read and wrote `.txt` files — `FilePratice.java`
- Updated `BankAccount.java` to log every transaction to `transaction.txt` using `FileWriter` in append mode

This phase is what separates toy code from production code. Real systems fail gracefully — they don't crash.

---

### Spring Boot Phase ✅
You went from plain Java to building a real REST API.

- Installed Maven, set PATH permanently via PowerShell
- Generated a Spring Boot project via Spring Initializr
- Built and ran your first endpoint — `GET /hello`
- Built a full **BankAPI** with 5 endpoints:
  - `POST /accounts` — create account
  - `GET /accounts/{id}` — get account
  - `GET /accounts/{id}/balance` — check balance
  - `POST /accounts/{id}/deposit` — deposit money
  - `POST /accounts/{id}/withdraw` — withdraw money
- Tested all endpoints via **Postman**
- Project lives at: `C:\Users\PC\OneDrive\Desktop\PATH_TO_GLOBAL_RELEVANCE\bankapi\`

This was the moment you stopped being a Java student and started being a backend developer.

---

### Database Integration Phase ✅
You connected your API to a real database.

- Installed PostgreSQL, created `bankapi` database in pgAdmin
- Added PostgreSQL and JPA dependencies to `pom.xml`
- Configured `application.properties` with database credentials
- Annotated `BankAccount` model with `@Entity` and `@Id`
- Created `BankAccountRepository` extending `JpaRepository`
- Updated `BankAccountService` to use the repository instead of an in-memory HashMap
- Tested `POST /accounts` — data saved to PostgreSQL
- Verified with `SELECT * FROM bank_accounts` in pgAdmin

This is real backend engineering. Your API now persists data across restarts. That's production behaviour.

---

### Java Mastery Roadmap ✅ — All 4 Projects Complete

This roadmap was created specifically to bridge the gap between basic Java and Docker-level backend work. You completed all 4 projects.

---

#### Project 1 — Student Report System (`StudentReportSystem.java`) ✅
**Concepts:** Enums, Interfaces, Generics

- Built a `Student` class with name and score
- Replaced raw String grades with a proper `Grade` enum (A, B, C, D, F)
- Extracted a `Reportable` interface with `generateReport()` — Student implements it
- Built `ReportGenerator<T extends Reportable>` — a generic class that prints any reportable object
- Learned that `T extends Reportable` means "T can be any type, as long as it implements Reportable"

Key insight: `JpaRepository<BankAccount, Long>` in your Spring Boot project is the same idea — generics in action.

---

#### Project 2 — Library Management System (`LibrarySystem.java`) ✅
**Concepts:** Abstract Classes, Polymorphism

- Built abstract class `LibraryItem` with common fields and abstract `describe()` method
- Created `Book`, `Magazine`, `DVD` — all extending `LibraryItem`, each with their own `describe()`
- Stored all 3 types in a single `List<LibraryItem>` and looped through with for-each
- Saw **dynamic dispatch** in action — Java automatically calls the right `describe()` at runtime

Key insight: Polymorphism is how Spring Boot manages beans. One interface, many implementations — Java picks the right one at runtime.

---

#### Project 3 — E-Commerce Cart System (`EcommerceCart.java`) ✅
**Concepts:** Lambdas, Streams, Method References

- Built a `Product` class with name, price, category
- Filtered products with a plain for loop first — the old way
- Replaced the loop with `.stream().filter().forEach()` — the lambda way
- Used method references `System.out::println` instead of `item -> System.out.println(item)`
- Used `.map()` to extract just product names
- Used `.sorted()` with `Double.compare(a.price, b.price)` to sort by price

Key insight: Streams don't modify the original list. They create a pipeline. You can chain as many operations as you want without touching the source data.

---

#### Project 4 — Clean Architecture System (`CleanArchSystem.java`) ✅
**Concepts:** Custom Exceptions, Generic Repository, Validation

- Created `NotFoundException` and `InvalidDataException` — both extend `RuntimeException`
- Built `Repository<T>` — a generic class with `save()`, `findById()`, `findAll()`
- `findById()` throws `NotFoundException` when index is out of bounds
- Added `validate()` method — checks for null and empty with short-circuit evaluation (`value == null || value.isEmpty()`)
- Wired everything together in `main` — saved Strings, retrieved by index, caught exceptions gracefully

Key insight: This is exactly how Spring Boot's `JpaRepository` works under the hood — a generic repository that throws exceptions when data isn't found.

---

## WHERE YOU ARE RIGHT NOW

You have completed:
- ✅ Full Java curriculum (5 phases)
- ✅ Spring Boot REST API
- ✅ PostgreSQL database integration
- ✅ Java Mastery Roadmap (4 advanced projects)

You are standing at the door of **Docker and Containerization**. Your `bankapi` Spring Boot project is sitting there waiting. The next step is to package it into a Docker container and run it like a real deployed service.

---

## WHAT'S NEXT — DOCKER PHASE

### Step 1 — Understand Docker basics
- What is a container vs a virtual machine
- What is a Docker image vs a Docker container
- What is a `Dockerfile`

### Step 2 — Write a Dockerfile for bankapi
```
FROM openjdk:17
COPY target/bankapi.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Step 3 — Run PostgreSQL in a Docker container
- No more local PostgreSQL install needed
- Everything runs in containers

### Step 4 — Write a `docker-compose.yml`
- Spin up both the Spring Boot app and PostgreSQL together with one command
- `docker-compose up`

### Step 5 — Deploy to AWS
- Push Docker image to **Amazon ECR** (Elastic Container Registry)
- Deploy to **AWS ECS** (Elastic Container Service) or **EC2**
- Your API becomes publicly accessible on the internet

---

## SUGGESTIONS — HONEST ASSESSMENT

### 1. Push your code to GitHub NOW
Your repo exists at `https://github.com/njayp1417/path-to-global-relevance` but you need to make sure all your recent files are pushed — `EcommerceCart.java`, `CleanArchSystem.java`, `LibrarySystem.java`, `StudentReportSystem.java`. A GitHub profile with real commits is your CV as a developer. Recruiters look at it.

### 2. Before Docker — revisit BankAPI and apply what you learned
You now know custom exceptions, generics, and clean architecture. Your current BankAPI service layer is basic. Before Dockerizing it, spend one session:
- Adding a custom `AccountNotFoundException` to the service layer
- Making sure the service throws it when an account ID doesn't exist
- Returning a proper error response from the controller

This makes your BankAPI production-quality before you containerize it.

### 3. Learn one more Spring Boot concept before Docker — DTOs
Right now your API probably exposes your `BankAccount` model directly. In real systems you use a **DTO (Data Transfer Object)** — a separate class that controls what data goes in and out of your API. This is a 1-session topic and it will make your code significantly more professional.

### 4. Docker is not the finish line
After Docker, the roadmap should be:
- **Docker** → containerize bankapi
- **AWS ECS or EC2** → deploy it to the cloud
- **CI/CD with GitHub Actions** → auto-deploy when you push to GitHub
- **A second project** → build something new from scratch using everything you know, deploy it fully

That second project is what you put in your portfolio and talk about in interviews.

### 5. Your biggest strength right now
You think before you type. You don't copy-paste. You ask "why" not just "how". That is rarer than you think. Most people who learn to code learn the syntax but not the reasoning. You're learning both. Keep that habit — it's what will make you dangerous in a real engineering team.

---

## SKILLS YOU NOW HAVE

| Skill | Level |
|---|---|
| Core Java | Solid |
| OOP (Encapsulation, Inheritance, Polymorphism) | Solid |
| Collections (ArrayList, HashMap) | Solid |
| Exception Handling | Solid |
| File I/O | Solid |
| Enums & Interfaces | Solid |
| Abstract Classes | Solid |
| Generics | Good |
| Lambdas & Streams | Good |
| Spring Boot REST API | Good |
| PostgreSQL + JPA | Good |
| Custom Exceptions | Good |
| Clean Architecture | Developing |
| Docker | Not started — Next |
| AWS Deployment | Not started — After Docker |
| CI/CD | Not started — After AWS |

---

*Every line of code you wrote yourself. Every concept you explained in your own words. That's the difference between someone who learned Java and someone who understands it. You're becoming the second one.*
