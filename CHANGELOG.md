# Changelog

Format: [Keep a Changelog](https://keepachangelog.com/). 1.0.0 is the first stable release; 0.2.0 was the first on Maven Central.

## [Unreleased]

### Added
- JaCoCo coverage gate in `verify` (line 80%, branch 90%), so coverage cannot drop unnoticed.

## [1.0.0] - 2026-12-12

First stable release; depends on `perilaku` 1.0.0 and follows Semantic Versioning.

### Added
- Test against a real servlet application; CI also builds on Spring Boot 4.1 and 4.0.
- Weekly `boot-latest` workflow builds and tests against the newest released Spring Boot, so a breaking new line is noticed early.

## [0.2.0] - development
### Added
- Auto-configuration: `BehaviorRegistry` bean, package scan for `@BehaviorOf`, `SpringInstanceProvider`, `perilaku.*` properties.
