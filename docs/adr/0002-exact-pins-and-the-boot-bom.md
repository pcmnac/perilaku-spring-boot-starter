# 0002: Exact pins, with Spring Boot through its BOM

- Status: Accepted
- Date: 2026-12-10

## Context
The sibling projects pin every dependency and plugin exactly and enforce it with `maven-enforcer-plugin`. Spring Boot manages hundreds of
versions through its BOM.

## Decision
Import `spring-boot-dependencies` at one exact version (`spring-boot.version`) and let it manage Spring artifacts; every other
dependency and plugin has its own exact version. The enforcer bans dynamic versions and checks dependency convergence. The build uses
the same Maven wrapper checksums, Spotless, SpotBugs, CodeQL and SHA-pinned actions as the sibling projects.

## Consequences
- One property moves the whole Spring stack; Dependabot proposes it like any other bump.
- `spring-boot-configuration-processor` is an annotation processor at the same version, producing the property metadata.
