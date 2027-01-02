# Project staffing and workload

Our team built a React and Java app to match workers to projects by skill and
remaining capacity. One staffing change can affect both sides: remove the only
Java developer from an active project and the project goes on hold, even as the
developer gains room for other work.

**Try the offline replay:** download [demo/index.html](demo/index.html) and
open it in a browser. Select **Release** to see why Atlas pauses. This
standalone portfolio addition replays test results, not the original React UI.

![Five steps from the local HTTP test: Ari reaches 12/12 when Atlas starts, drops to 9/12 during suspension, returns to 12/12 on restart, and finishes at 9/12.](docs/staffing-trace.svg)

## My contribution

I’m Brent Jackson. For Colorado State’s CS 415 team project (spring 2025), I wrote
HTTP tests for [listing workers](https://github.com/brentjColoS/CS415-SP25/commit/6b4e1e884df9163b0c9dce2823284a6392da9beb),
[assigning](https://github.com/brentjColoS/CS415-SP25/commit/215c8a6e73c6976b2a515c3ea9ae3b3c5c3600eb)
and [removing workers](https://github.com/brentjColoS/CS415-SP25/commit/cbc578da4c939735e43db2e2151cd8d5e636ab88),
and [finishing projects](https://github.com/brentjColoS/CS415-SP25/commit/6b4ccdfac8263e0aae32d16d0a98242653730d78).
I also [allowed removals from active projects](https://github.com/brentjColoS/CS415-SP25/commit/7f5a52a72485fb272f73d9c7c3065e0fc808b4ca)
and [connected the React finish action to the API’s PUT route](https://github.com/brentjColoS/CS415-SP25/commit/2591f0db3cf737480ee4409bd1b62c2184d47beb).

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
prints the five checkpoints above, then shuts down. It uses synthetic data in
memory. No database, frontend setup or credentials are needed.

[How the test works](docs/staffing.md) · [Original course instructions](docs/coursework/README.md)
