# Spring AOP Demo – Interview Process

A minimal Spring Boot project demonstrating all five core Spring AOP advice
types (`@Before`, `@After`, `@AfterReturning`, `@AfterThrowing`, `@Around`)
around a single business method, `attendInterview()`.

## Project Structure
```
com.example.demo
 ├── AopApplication.java
 ├── aspect
 │     └── InterviewAspect.java
 ├── service
 │     └── InterviewService.java
 └── controller
       └── InterviewController.java
```

## Run

```bash
mvn spring-boot:run
```

Then visit (or curl):

```
GET http://localhost:8080/interview
```

## Expected Console Output

Every time `GET /interview` is called, `attendInterview()` runs and Spring AOP
weaves in all advice around it. The order below reflects how Spring AOP
actually chains multiple advice types on a single join point:

1. `@Around` code *before* `proceed()`
2. `@Before` advice
3. The target method body itself
4. `@AfterReturning` advice (only on success)
5. `@After` advice (always runs, like a `finally` block)
6. `@Around` code *after* `proceed()` returns

```
=== Around Before ===
Wake up.
Get ready.
Prepare for interview.
Preparing for Interview...
Attending Interview...
Interview Completed.
Congratulations! Interview completed successfully.
Go home.
Sleep.
=== Around After ===
```

### Note on `@AfterThrowing`
Since `attendInterview()` never throws an exception in this demo, the
`@AfterThrowing` advice ("Interview failed because of an exception.") never
prints. If you modify `attendInterview()` to throw a `RuntimeException`, the
order would instead be:

```
=== Around Before ===
Wake up.
Get ready.
Prepare for interview.
Preparing for Interview...
Interview failed because of an exception.
Go home.
Sleep.
```
(Note: `@Around`'s "After execution" line would NOT print in this case,
because the exception propagates up through `proceed()` before
`aroundInterview()` reaches its `System.out.println("=== Around After ===")`
line — unless that code is wrapped in a try/finally.)
