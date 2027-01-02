# What the staffing test checks

[Back to the project](../README.md) · [Offline replay](../demo/index.html) · [Walkthrough source](../server/src/test/java/edu/colostate/cs415/server/StaffingTourTest.java)

The original [controller tests](../server/src/test/java/edu/colostate/cs415/server/RestControllerTest.java)
exercise individual routes. The newer walkthrough keeps one company alive
across six writes so that a change made through one endpoint matters to the
next. Mockito supplies that company through the data connector. Spark handles
real HTTP requests, and the original Java model enforces the staffing rules.

## Why 9/12 does not mean idle

Each [large project](../server/src/main/java/edu/colostate/cs415/model/ProjectSize.java)
costs three workload points. Ari starts with Maps, Search and Billing.
[Worker](../server/src/main/java/edu/colostate/cs415/model/Worker.java) counts
unfinished assignments, including planned work. Assigning Atlas consumes the
last three points **before** the start request.

1. `PUT /api/assign` adds Ari to Atlas. `PUT /api/start` checks skill coverage.
2. `PUT /api/unassign` removes Ari from Atlas and Atlas from Ari’s projects.
   [Company](../server/src/main/java/edu/colostate/cs415/model/Company.java)
   finds Java missing and suspends the project. Ari returns to the available
   pool but remains in the assigned pool.
3. Assigning Ari again restores coverage. A separate start request resumes Atlas.
4. `PUT /api/finish` releases Ari and marks Atlas finished. The same 9/12
   workload now has a different cause.

At all seven checkpoints (initial state and after each write) the test reads `GET /api/workers/Ari` and
`GET /api/projects/Atlas`. It checks the worker’s project list, the project’s
roster, missing skills and both company pools. Pool membership comes from the in-memory
model, not a public availability endpoint.

## Verification

With JDK 11 and Maven 3.9, run the full server suite from the repository root:

```sh
mvn -f server/pom.xml -Dmaven.test.redirectTestOutputToFile=true test
```

The local verification run passed 203 tests: 187 model tests, 15 original
controller tests and the new walkthrough. The original tests use loopback
port 4568; the walkthrough requests a temporary port. This run did not
exercise the React client. The offline replay shows all seven checkpoints
without calling the API. The [five-step diagram](staffing-trace.svg) combines
each assignment with its following start request.
