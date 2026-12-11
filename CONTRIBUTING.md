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

## Releasing (maintainer)
1. Set the final version in `pom.xml` (no `-SNAPSHOT`), update `CHANGELOG.md`, merge to `main`.
2. Push a tag that equals the version: `git tag vX.Y.Z && git push origin vX.Y.Z`.
3. The `release` workflow builds, signs and uploads the bundle to the Central Portal. It does not publish by itself.
4. Review the deployment at https://central.sonatype.com/publishing/deployments and press **Publish**. A published version cannot be removed.

Required secrets (environment `release`): `CENTRAL_USERNAME`, `CENTRAL_PASSWORD` (Central Portal user token), `GPG_PRIVATE_KEY`, `GPG_PASSPHRASE`.
