# Project staffing and workload

**[Release Atlas’s only Java developer →](https://brentjcolos.github.io/CS415-SP25/)** Choose **Release Ari**.
The API returns `OK`. Why does Atlas stop while Ari stays assigned to three projects?

**Software Testing - Team Project | My Contributions:**

I updated our Java staffing model to support worker removal from active
projects while protecting finished rosters. My HTTP integration tests checked
that the worker’s assignments, project roster and availability stayed in sync
after a single `PUT /api/unassign` request.

[![Five steps from the local HTTP test: Ari is at 12/12 with Atlas active, drops to 9/12 during suspension, returns to 12/12 on restart, and finishes at 9/12.](docs/staffing-trace.svg)](https://brentjcolos.github.io/CS415-SP25/)

I built the offline replay after the course. It shows all seven checkpoints
from an HTTP test against our Java API. The diagram above summarizes five.
Try **Reassign** before **Restart**: the assignment consumes capacity immediately,
but Atlas stays suspended until a separate start request.

## Implementation and tests

For Colorado State’s CS 415 team project (spring 2025), I wrote
HTTP tests for [listing workers](https://github.com/brentjColoS/CS415-SP25/commit/6b4e1e884df9163b0c9dce2823284a6392da9beb),
[assigning](https://github.com/brentjColoS/CS415-SP25/commit/215c8a6e73c6976b2a515c3ea9ae3b3c5c3600eb)
and [removing workers](https://github.com/brentjColoS/CS415-SP25/commit/cbc578da4c939735e43db2e2151cd8d5e636ab88),
and [finishing projects](https://github.com/brentjColoS/CS415-SP25/commit/6b4ccdfac8263e0aae32d16d0a98242653730d78).
I also [allowed removals from active projects](https://github.com/brentjColoS/CS415-SP25/commit/7f5a52a72485fb272f73d9c7c3065e0fc808b4ca)
and [connected the React finish action to the API’s PUT route](https://github.com/brentjColoS/CS415-SP25/commit/2591f0db3cf737480ee4409bd1b62c2184d47beb).
I changed the model to [return copies of roster sets](https://github.com/brentjColoS/CS415-SP25/commit/a686127c39bda72057a214e5fa30dfce8d29bed4)
so callers couldn’t bypass staffing rules by editing a returned set.

The lesson I took from testing this: **assigned and available are different
questions.** Ari still has three projects after leaving Atlas. Checking the
response for `OK` alone would miss a stale roster or a lost availability update.

## Run the HTTP walkthrough

The [walkthrough](server/src/test/java/edu/colostate/cs415/server/StaffingTourTest.java)
and diagram are later portfolio additions. Run from the repository root with
JDK 11 and Maven 3.9:

```sh
mvn -q -f server/pom.xml -Dtest=StaffingTourTest test
```

The test starts the original Spark Java API on a temporary loopback port,
prints all seven checkpoints, then shuts down. It uses synthetic data in
memory. No database, frontend setup or credentials are needed.

[How the test works](docs/staffing.md) · [Original course instructions](docs/coursework/README.md)
