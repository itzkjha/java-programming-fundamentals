# Current verification

Fresh ./test.sh execution passed warning-free -Xlint:all -Werror compilation, 31 normal assertions, four focused modes, five console scenarios, one generic-supertype scenario and three null-position contracts. The four main examples were also executed and their actual output is included. No unsupported aggregate distinct-test total is claimed.

All 13 technical diagrams across the portfolio were rendered and inspected in light/dark variants with Mermaid CLI 12.2.0 and a local headless browser. Hosted CI subsequently passed; GitHub-native Mermaid rendering remains a separate rendering check.

## Earlier recorded baseline


Fresh local execution on December 15, 2026 with Temurin JDK 25.0.5.1+2 and Python 3.9.6: `./test.sh` compiled with `-Xlint:all -Werror` and produced no warnings. Passed 31 normal assertions; four focused modes for null, 100,000-character input, supplementary Unicode and cycles; one supertype Comparable check; three null-contract checks; and five console scenarios (punctuation, Unicode, blank, EOF and Turkish default locale).

Node was moved to src/Node.java without changing its fields, constructor or algorithm behavior. The complete suite passed after that change. The second-middle demo output was also rerun. CI is prepared for JDK 25 and Python 3.12; no hosted execution is claimed.

## Reproduction boundaries

Commands match the included scripts and configuration. The results above describe recorded executions, not a new test run whenever this document changes. A fresh manual setup on a second computer remains unverified; hosted CI subsequently passed. Mermaid definitions were checked against implementation relationships; local light/dark rendering has been inspected; GitHub-native rendering remains unverified.

## Hosted publication verification

[Verify run](https://github.com/itzkjha/java-programming-fundamentals/actions/runs/49538276690) passed for `ced5b1a68e3328ea84d2b6242f01e3c0c30d21b9`. Warning-free compilation passed. Hosted logs report 31 assertions, the supertype/three-null-contract checks and five console scenarios; the script also completed all four focused modes.
