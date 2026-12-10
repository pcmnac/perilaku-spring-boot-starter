# 0001: Behaviors are created per call and are not Spring beans

- Status: Accepted
- Date: 2026-12-10

## Context
perilaku creates a new behavior instance on every `get` and writes the domain object into it. A Spring bean (singleton or any normal
scope) would be shared, so the domain object would leak between callers.

## Decision
`SpringInstanceProvider` builds behaviors with `AutowireCapableBeanFactory.createBean` (or constructs with the domain object and calls
`autowireBean`). They get Spring's injection but are never registered in the context. Classes are found with Spring's own classpath
scanner over the application packages (or `perilaku.base-packages`), so the starter needs no extra scanning library.

## Consequences
- No scopes, no destroy callbacks, no AOP proxies on behaviors.
- A class with a single-argument constructor accepting the domain object is built by hand and then field-injected.
- Behaviors that need a shared, managed component should take it as an `@Autowired` bean instead.
