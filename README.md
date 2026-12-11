# perilaku-spring-boot-starter

Spring Boot auto-configuration for [perilaku](https://github.com/pcmnac/perilaku). Add the dependency, annotate your behaviors with
`@BehaviorOf`, and inject a `BehaviorRegistry`: behaviors are found in your application's packages and built with Spring, so they can
use `@Autowired` beans.

> **Status: experiment.** Companion of an experimental library; not published to Maven Central, no plans to be. Spring Boot 4.2,
> Java 17+.

[![CI](https://github.com/pcmnac/perilaku-spring-boot-starter/actions/workflows/ci.yml/badge.svg)](https://github.com/pcmnac/perilaku-spring-boot-starter/actions/workflows/ci.yml)

## Use

```java
@BehaviorOf(Order.class)
public class TaxedPricing implements Pricing {
  private final Order order;              // the domain object, through the constructor
  @Autowired private TaxTable taxes;      // a Spring bean

  public TaxedPricing(Order order) {
    this.order = order;
  }

  @Override
  public long totalCents() {
    return taxes.apply(order.cents);
  }
}
```

```java
@Service
class Checkout {
  private final BehaviorRegistry registry;

  Checkout(BehaviorRegistry registry) {
    this.registry = registry;
  }

  long total(Order order) {
    return registry.get(order, Pricing.class).totalCents();
  }
}
```

The interface `Pricing` is a plain perilaku `@Behavior`; see the [perilaku documentation](https://pcmnac.github.io/perilaku/).

## How behaviors are built

A behavior is created per `registry.get(...)` call and is **not a Spring bean** (no registration, no destroy callbacks, no scope).
`SpringInstanceProvider` builds it like this:

- If the class has a public constructor taking only the domain object, it is used, and `@Autowired`/`@Value` fields are then injected.
- Otherwise Spring picks the constructor (other beans as arguments), and the domain object goes into the `@Domain` field.

## Configuration

| Property | Default | Meaning |
|---|---|---|
| `perilaku.enabled` | `true` | Turn the auto-configuration off |
| `perilaku.base-packages` | the application packages | Packages scanned for `@BehaviorOf` classes |

Behaviors listed by a `BehaviorModule` (`ServiceLoader`) are registered too. Define your own `BehaviorRegistry` or `InstanceProvider`
bean and the auto-configuration backs off.

## Install

Not published. Install the library and this starter locally:

```sh
git clone https://github.com/pcmnac/perilaku.git && (cd perilaku && ./mvnw -B -ntp install)
git clone https://github.com/pcmnac/perilaku-spring-boot-starter.git && cd perilaku-spring-boot-starter && ./mvnw -B -ntp install
```

```xml
<dependency>
  <groupId>io.github.pcmnac</groupId>
  <artifactId>perilaku-spring-boot-starter</artifactId>
  <version>0.2.0</version>
</dependency>
```

## Tested on

Spring Boot 4.2.0 (the version the project builds on), 4.1.3 and 4.0.10 (CI legs), Java 17 and 21, with `ApplicationContextRunner`, a real
`SpringApplication` and a servlet web application answering HTTP requests. Spring Boot 3.x is not supported (the starter targets 4.x).

## Build

```sh
./mvnw -B -ntp verify
```

Runs the enforcer rules (exact versions, dependency convergence), the tests, Spotless and SpotBugs. Needs `perilaku` 0.2.0 in the
local Maven repository.

## Supply chain

Every dependency and plugin is pinned (Spring Boot through its BOM at one exact version), the Maven wrapper is checksum-verified,
and CI uses read-only permissions with actions pinned by SHA, CodeQL and dependency review. See [SECURITY.md](SECURITY.md) and
[docs/adr](docs/adr/README.md).

## License

[MIT License](LICENSE). See also the [Code of Conduct](CODE_OF_CONDUCT.md).
