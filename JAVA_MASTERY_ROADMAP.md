# JAVA MASTERY ROADMAP
**Student:** Nelson Asagwara
**Linked to:** [PATH_TO_GLOBAL_RELEVANCE.md](./PATH_TO_GLOBAL_RELEVANCE.md) | [PROGRESS_TRACKER.md](./PROGRESS_TRACKER.md)
**Status:** 🔄 IN PROGRESS

---

## WHY THIS FILE EXISTS

You have completed the Zero-to-Hero Java curriculum and built a working Spring Boot API connected to PostgreSQL.
But the manifesto demands more — Phase 1 says *"Master Advanced Java Logic"* before moving to Docker.

This roadmap bridges that gap. Four projects. Each one teaches you concepts you are currently missing.
After all four are done, you return to BankAPI and proceed to Docker with a real engineer's Java foundation.

> **BankAPI is on hold. Docker is waiting. This is the work that earns the right to go back.**

---

## THE TEACHING METHOD

- Amazon Q gives you a **simple skeleton** with gaps
- You **fill in the gaps**
- Amazon Q reviews what you wrote
- Amazon Q gives you the **next level skeleton** with gaps
- You fill that in too
- At each level, Amazon Q explains **what changed and why** the new version is better
- No free code. No copy-pasting. Every line you write, you must be able to explain

This is the AI Tutor Rule from your manifesto:
> *"I will never use AI to generate code that I cannot explain line-by-line."*

---

## ⚠️ REMINDER TO AMAZON Q

**Always update PROGRESS_TRACKER.md when:**
- A project stage is completed
- A new concept is introduced and understood
- A project is fully complete

Never let progress go untracked. Every checkbox matters.

---

## THE 4 PROJECTS

---

## PROJECT 1: Student Report System
**Concepts:** Enums, Interfaces, Basic Generics
**Manifesto link:** Advanced Java Logic — modeling real data cleanly
**Project file:** `StudentReportSystem.java`

### Why these concepts?
- **Enums** stop you from using raw strings like `"PASS"` or `"FAIL"` — real systems use controlled values
- **Interfaces** are the backbone of Spring Boot — you've been using them without knowing it (`JpaRepository` is an interface)
- **Generics** let you write code that works for any type — you've used `List<String>` but do you know how it works?

### Scheme — 4 Stages:

**Stage 1 — Plain Class (simple)**
- A Student class with name, score, grade as plain Strings
- A method that prints the report
- Gap to fill: the grade logic
- **Stage 1 Quiz:**
  1. What is a `static` method? Why did we use `static` on `calculateGrade`?
  2. Why did we use `double` for scores instead of `int`?
  3. What would happen if you removed the `else` at the end of `calculateGrade`?

**Stage 2 — Add Enum**
- Replace String grade with a proper `Grade` enum (A, B, C, D, F)
- Gap to fill: the enum definition and how to assign it based on score
- **Stage 2 Quiz:**
  1. What is the difference between `String grade = "A"` and `Grade grade = Grade.A`?
  2. Can you add a value like `Grade.Z` without changing the enum definition? Why?
  3. Where else in your previous projects could you have used an Enum instead of a String?

**Stage 3 — Extract Interface**
- Create a `Reportable` interface with a `generateReport()` method
- Student implements it
- Gap to fill: the interface and the implementation
- **Stage 3 Quiz:**
  1. What is the difference between an interface and a regular class?
  2. What does `implements` mean in Java?
  3. Can an interface have a method with a body? What happens if it does?

**Stage 4 — Add Generics**
- Create a `ReportPrinter<T extends Reportable>` class that can print any reportable object
- Gap to fill: the generic class definition and its print method
- **Stage 4 Quiz:**
  1. What does `T` represent in `ReportGenerator<T>`?
  2. What does `extends Reportable` add to the constraint?
  3. If you have `ReportGenerator<T extends Reportable>`, can you pass a `BankAccount` object into it? Why or why not?

**Checkpoint before moving to Project 2:** You must explain what `T extends Reportable` means in your own words.

**Quiz — 3 questions before Project 2 unlocks:**
1. What is the difference between an Enum and a String?
2. What is the difference between an Interface and a regular class?
3. If you have `ReportGenerator<T extends Reportable>`, can you pass a `BankAccount` object into it? Why or why not?

---

## PROJECT 2: Library Management System
**Concepts:** Abstract Classes, Polymorphism, Collections Deep Dive
**Manifesto link:** Advanced Java Logic — modeling hierarchies
**Project file:** `LibrarySystem.java`

### Why these concepts?
- **Abstract classes** sit between a regular class and an interface — they give you partial implementation
- **Polymorphism** means one variable can hold many types — this is how Spring Boot manages beans
- **Collections deep dive** — you know ArrayList and HashMap, but do you know when to use which?

### Scheme — 4 Stages:

**Stage 1 — Single Class**
- A `Book` class with title, author, type as String
- A method that describes the book
- Gap to fill: the describe method
- **Stage 1 Quiz:**
  1. What is the difference between a field and a method?
  2. Why do we use `this.title = title` in a constructor?
  3. What would happen if you forgot to write the constructor?

**Stage 2 — Abstract Parent**
- Create abstract class `LibraryItem` with common fields and an abstract `describe()` method
- `Book` extends it and implements `describe()`
- Gap to fill: the abstract class and the Book implementation
- **Stage 2 Quiz:**
  1. What is the difference between an abstract class and an interface?
  2. Can you create an object directly from an abstract class? Why or why not?
  3. What does `extends` mean vs `implements`?

**Stage 3 — Polymorphic Children**
- Add `Magazine` and `DVD` classes that also extend `LibraryItem`
- Each has its own `describe()` implementation
- Gap to fill: both child classes
- **Stage 3 Quiz:**
  1. What is polymorphism in one sentence?
  2. If `Book`, `Magazine` and `DVD` all extend `LibraryItem`, what do they all have in common?
  3. Can a `Magazine` object call a method defined only in `Book`? Why?

**Stage 4 — Collection of Mixed Types**
- Create a `Library` class that holds a `List<LibraryItem>`
- Loop through and call `describe()` on each — polymorphism in action
- Gap to fill: the Library class and the loop
- **Stage 4 Quiz:**
  1. Why can we put `Book`, `Magazine` and `DVD` all in one `List<LibraryItem>`?
  2. When we call `item.describe()` in the loop, how does Java know which `describe()` to run?
  3. What is this behaviour called in OOP?

**Checkpoint before moving to Project 3:** You must explain why we can put Book, Magazine and DVD all in one `List<LibraryItem>`.

**Quiz — 3 questions before Project 3 unlocks:**
1. What is the difference between an abstract class and an interface?
2. Can you create an object directly from an abstract class? Why or why not?
3. What is polymorphism in one sentence?

---

## PROJECT 3: E-Commerce Cart System
**Concepts:** Lambdas, Streams, Method References
**Manifesto link:** Advanced Java Logic — writing modern, readable Java
**Project file:** `ECommerceCart.java`

### Why these concepts?
- **Lambdas** replace anonymous classes — shorter, cleaner code
- **Streams** replace for loops for data processing — filter, map, sort, collect in one pipeline
- **Method references** are the cleanest form of lambdas — you'll see them everywhere in production code

### Scheme — 4 Stages:

**Stage 1 — Old Style (for loops)**
- A `Product` class with name and price
- A list of products
- Use a for loop to print all products over a certain price
- Gap to fill: the for loop filter logic
- **Stage 1 Quiz:**
  1. What is the problem with using for loops for data processing in large systems?
  2. What does it mean to "filter" a list?
  3. Why do we use `double` for price instead of `int`?

**Stage 2 — forEach with Lambda**
- Replace the for loop with `forEach` and a lambda
- Gap to fill: the lambda syntax
- **Stage 2 Quiz:**
  1. What is a Lambda in one sentence?
  2. What does `->` mean in a lambda expression?
  3. Rewrite this lambda as a regular for loop: `products.forEach(p -> System.out.println(p.name))`

**Stage 3 — Stream with filter and map**
- Use `.stream().filter().map().collect()` to get names of products over a price
- Gap to fill: the full stream pipeline
- **Stage 3 Quiz:**
  1. What is the difference between `.filter()` and `.map()`?
  2. What does `.collect(Collectors.toList())` do?
  3. Can you call `.filter()` without calling `.stream()` first? Why?

**Stage 4 — Method References**
- Replace lambdas with method references where possible
- Add sorting with `Comparator`
- Gap to fill: method reference syntax and comparator
- **Stage 4 Quiz:**
  1. What is the difference between a lambda and a method reference?
  2. What does `Comparator.comparingDouble(p -> p.price)` do?
  3. Write a stream pipeline that filters products over $50, sorts by price, and prints names.

**Checkpoint before moving to Project 4:** Write a single stream pipeline that filters, sorts, and prints products — no for loops allowed.

**Quiz — 3 questions before Project 4 unlocks:**
1. What is a Lambda? Write one example.
2. What is the difference between `.map()` and `.filter()` in a stream?
3. What does `.collect(Collectors.toList())` do at the end of a stream?

---

## PROJECT 4: Hospital Appointment System ⭐ CAPSTONE
**Concepts:** Full Generics, Custom Exceptions, Clean Architecture (layered design)
**Manifesto link:** Advanced Java Logic — production-ready structure
**Project file:** `HospitalSystem.java`

### Why these concepts?
- **Full Generics** — write a `Repository<T>` that can store anything, just like Spring Data JPA does
- **Custom Exceptions** — stop using generic exceptions, create meaningful ones like `AppointmentNotFoundException`
- **Clean Architecture** — separate your code into model, service, repository layers — exactly like BankAPI

### Scheme — 5 Stages:

**Stage 1 — Everything in one class**
- Patient, Doctor, Appointment all in one messy file
- Gap to fill: basic fields and a booking method
- **Stage 1 Quiz:**
  1. What is wrong with putting everything in one class?
  2. What does "separation of concerns" mean?
  3. Name the 3 layers of clean architecture.

**Stage 2 — Split into separate classes**
- Separate files for Patient, Doctor, Appointment
- Gap to fill: proper constructors and relationships between them
- **Stage 2 Quiz:**
  1. Why does `Appointment` need to hold a reference to both `Patient` and `Doctor`?
  2. What is the difference between composition and inheritance?
  3. When should you use composition over inheritance?

**Stage 3 — Add Custom Exceptions**
- Create `AppointmentNotFoundException` and `DoctorNotAvailableException`
- Use them in booking logic
- Gap to fill: the exception classes and where to throw them
- **Stage 3 Quiz:**
  1. What is the difference between a checked and unchecked exception?
  2. Why is `AppointmentNotFoundException` better than just throwing `Exception`?
  3. What keyword do you use to throw an exception manually?

**Stage 4 — Generic Repository**
- Create `Repository<T>` interface with `save`, `findById`, `findAll`
- Implement it for Appointments
- Gap to fill: the generic interface and implementation
- **Stage 4 Quiz:**
  1. Why is `Repository<T>` more powerful than `AppointmentRepository`?
  2. How is this similar to Spring Boot's `JpaRepository<T, ID>`?
  3. What does `findById` return if the item doesn't exist?

**Stage 5 — Clean Layered Architecture**
- Model layer, Repository layer, Service layer — same structure as BankAPI
- Gap to fill: wire everything together in a Main class
- **Stage 5 Quiz:**
  1. What does the Model layer contain?
  2. What does the Repository layer do?
  3. What does the Service layer do?
  4. Why doesn't `main` talk directly to the Repository?

**Checkpoint before returning to BankAPI:** You must be able to draw the 3-layer architecture on paper and explain what each layer does.

**Final Quiz — 4 questions before Docker unlocks:**
1. What is a Custom Exception and why is it better than using `Exception` directly?
2. What does a generic `Repository<T>` interface give you that a normal class doesn't?
3. What does the Service layer do? What does the Repository layer do?
4. In Spring Boot's `JpaRepository<BankAccount, Long>`, what are the two generic types and what do they represent?

---

## AFTER ALL 4 PROJECTS ARE COMPLETE

You return to:
> `bankapi/` — Spring Boot Bank API with PostgreSQL

Next step there: **Docker**
- Write a `Dockerfile` for bankapi
- Run PostgreSQL in a container
- Connect with `docker-compose.yml`
- Deploy locally, then to AWS (Phase 4 of manifesto)

---

*Every project you complete here makes the Docker phase easier. You are not going backwards. You are building the foundation that makes everything else stand up.*
