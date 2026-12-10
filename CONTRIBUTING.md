# Contributing

JDK 17 or newer (CI runs 17 and 21). Use the Maven wrapper (`./mvnw`). You need `perilaku` 0.2.0 in your local Maven repository.

```sh
./mvnw -B -ntp verify
./mvnw spotless:apply   # formats the sources
```

- Branch from `main`, open a pull request, keep commits focused. Dependabot commits use the `⬆️` prefix.
- Keep every dependency and plugin at an exact version; do not add ranges or `SNAPSHOT`.
- Add a test with each change (`ApplicationContextRunner`).
- Report vulnerabilities as described in [SECURITY.md](SECURITY.md).
