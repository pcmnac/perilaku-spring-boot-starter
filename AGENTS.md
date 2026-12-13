# AGENTS.md

Spring Boot auto-configuration for `io.github.pcmnac:perilaku`: scans `@BehaviorOf` classes in the application packages and builds
behaviors with Spring autowiring. Java 17+ library, Maven, MIT, Spring Boot 4.2. Published on Maven Central (`io.github.pcmnac:perilaku-spring-boot-starter`), released by tag (see CONTRIBUTING.md).

## Layout
- `src/main/java/.../spring/PerilakuAutoConfiguration.java` the `BehaviorRegistry` bean and the package scan.
- `SpringInstanceProvider.java` builds behaviors (domain-object constructor, else Spring's constructor; domain via `@Domain`).
- `PerilakuProperties.java` `perilaku.enabled`, `perilaku.base-packages`.
- `src/main/resources/META-INF/spring/...AutoConfiguration.imports` registers the auto-configuration.
- `src/test/java` uses `ApplicationContextRunner`; fixtures are scanned by package.
- `.github/workflows` CI (17 and 21) and CodeQL. `docs/adr` decisions.

## Commands
- `./mvnw -B -ntp verify` enforcer, tests, JaCoCo coverage gate, Spotless check (needs JDK 21 for google-java-format 2.x), SpotBugs.
- `./mvnw spotless:apply` format.
- Depends on `perilaku` 1.0.0 from Maven Central.

## Conventions
- Exact versions everywhere; Spring Boot only through `spring-boot-dependencies` at `spring-boot.version`.
- GitHub Actions pinned by SHA with a `# vX.Y.Z` comment; Dependabot commits start with `⬆️`.
- Behaviors are not Spring beans: do not register them in the context.

## CI matrix
- Java 17 and 21 on the Boot version in the POM, plus Boot 4.1.3 and 4.0.10 on Java 21 (`-Dspring-boot.version=`). Dependabot moves the POM property, not the matrix: update the workflow when a new Boot line appears.

## Do not
- Loosen pins, skip the enforcer, Spotless or SpotBugs, publish without the manual Publish step in the Central Portal, or commit secrets.

## Commit messages and PR titles

Squash merges use the PR title. Style of the dsplay repositories: `<gitmoji> <type>(<scope>): <short imperative message>`, lowercase after
the colon, no trailing period; the scope is optional. Keep the `Co-Authored-By` line when an agent wrote the commit. Dependabot keeps `⬆️`.

| Gitmoji | Type            | Use for                                                            |
| ------- | --------------- | ------------------------------------------------------------------ |
| ✨      | `feat`          | new capability (`feat!` and a `BREAKING CHANGE:` line for a major) |
| 🐛      | `fix`           | bug fix                                                            |
| 📝      | `docs`          | documentation, ADRs, examples text                                 |
| ✅      | `test`          | tests only                                                         |
| ♻️      | `refactor`      | no behavior change                                                 |
| 👷      | `ci`            | workflows                                                          |
| ⬆️      | `chore(deps)`   | dependency updates                                                 |
| 🔧      | `chore`         | config, tooling, housekeeping                                      |
| 🔖      | `chore`         | release preparation                                                |
| 🔥      | `chore`         | removing code or files                                             |
| 🔒      | `fix(security)` | security fixes                                                     |
