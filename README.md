# Java Programming Fundamentals

[![Verify](https://github.com/itzkjha/java-programming-fundamentals/actions/workflows/verify.yml/badge.svg)](https://github.com/itzkjha/java-programming-fundamentals/actions/workflows/verify.yml)

**Java · Unicode-aware input · Generic contracts · Boundary testing**

A curated collection by Krishna Jha showing four small algorithms with explicit contracts and meaningful edge cases, rather than separate repositories for individual exercises.

| Algorithm | What it demonstrates |
|---|---|
| Palindrome | Unicode code-point comparison with bounded recursion |
| Word frequency | NFC normalization, Locale.ROOT and sorted counts |
| Generic maximum | Comparable<? super T> and explicit null contracts |
| Linked-list middle | Fast/slow traversal, second-middle behavior and cycle rejection |

## Run

Requires JDK 25, Python 3 and a POSIX shell; no Maven/Gradle or third-party runtime library.

```sh
./test.sh
printf 'red,blue red\n' | java -cp build Exercise4_WordFrequency
java -cp build MiddleOfList
```

Word-count result: blue = 1, red = 2. The list demo prints:

```text
Middle node (odd length 5): 3
Middle node (even length 4): 3
```

[Purpose, inputs, exact output examples, contracts and complexity](docs/algorithms.md).

## Structure and design

`src/` contains the four implementations and Node; `tests/` contains Java contract checks and the Python console driver; `docs/` explains algorithms and verification. Node is separate so test access compiles without auxiliary-class warnings. Algorithms remain deliberately small and use the Java standard library.

## Recorded verification

Latest local verification compiled with **-Xlint:all -Werror and no warnings**. Passed: **31 normal assertions; four focused regression modes; five console scenarios; generic-supertype verification; three explicit null-contract checks**. These categories are not combined into an invented distinct-test total.

[Verification and commands](docs/verification.md) · [Hosted CI](docs/ci.md). [Hosted CI passed](https://github.com/itzkjha/java-programming-fundamentals/actions/runs/49538276690).

## Boundaries

Palindrome comparison is case-sensitive and does not promise grapheme equivalence. Word splitting is not full linguistic tokenization. Cyclic lists are rejected rather than searched indefinitely. Tests establish the documented contracts, not compatibility with every JDK.

Author of original contributions: [Krishna Jha](https://github.com/itzkjha). [Attribution](THIRD_PARTY_NOTICES.md) · [License status](docs/license-status.md). Original contributions are [MIT licensed](LICENSE); third-party terms remain separate.

## Demonstration assets

[Rendered diagrams in light and dark themes](docs/diagrams.md). [Actual test output](assets/demonstrations/tests.txt) · [Actual list-example output](assets/demonstrations/middle-example.txt) · [All four examples](assets/demonstrations/all-examples.txt).

## Technical preview

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="assets/diagrams/java-two-pointers-dark.svg">
  <img src="assets/diagrams/java-two-pointers-light.svg" alt="Original diagram tracing fast and slow linked-list pointers">
</picture>
