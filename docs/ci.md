# Continuous integration

[Workflow source](../.github/workflows/verify.yml) · [Verified hosted run](https://github.com/itzkjha/java-programming-fundamentals/actions/runs/49538276690)

The initial hosted Verify run passed on December 15, 2026 for commit `ced5b1a68e3328ea84d2b6242f01e3c0c30d21b9`. Warning-free compilation passed. Hosted logs report 31 assertions, the supertype/three-null-contract checks and five console scenarios; the script also completed all four focused modes.

## Configured job

`./test.sh` with Temurin Java 25 and Python 3.12.

The workflow uses ubuntu-24.04, a 20-minute timeout, contents: read, push/pull_request/workflow_dispatch triggers and checkout with persist-credentials: false. It does not deploy or distribute release binaries and needs no repository secrets. Documentation updates can produce later runs; use the live Actions page for current status.

## Immutable action references

- actions/checkout v7.0.1: `3d3c42e5aac5ba805825da76410c181273ba90b1` ([official release](https://github.com/actions/checkout/releases/tag/v7.0.1)).
- actions/setup-java v6.3.0: `d1374f8ac74474200d16ef8ecee22c7ae7a51880` ([official release](https://github.com/actions/setup-java/releases/tag/v6.3.0)).
- actions/setup-python v7.1.0: `6d4fd22b20465ccc0f7354476588e8df7c9ca0e0` ([official release](https://github.com/actions/setup-python/releases/tag/v7.1.0)).


The immutable references were verified against the official action repositories before publication. The actual hosted run established runner and tool compatibility for this execution; self-hosted runners require their own review.
