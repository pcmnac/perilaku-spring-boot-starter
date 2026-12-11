# Changelog

Format: [Keep a Changelog](https://keepachangelog.com/). Nothing has been published; versions are development builds.

## [Unreleased]

### Added
- Test against a real servlet application; CI also builds on Spring Boot 4.1 and 4.0.
- Weekly `boot-latest` workflow builds and tests against the newest released Spring Boot, so a breaking new line is noticed early.

## [0.2.0] - development
### Added
- Auto-configuration: `BehaviorRegistry` bean, package scan for `@BehaviorOf`, `SpringInstanceProvider`, `perilaku.*` properties.
