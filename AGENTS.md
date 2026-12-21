# AGENTS.md

Guidance for AI agents (and humans) working on this repository.

## Project

`market-pulse` is a market data aggregator: background scheduled collection from public market data APIs, served over a REST API, later wrapped by a lightweight read-only UI. It is project 1 of a 3-project portfolio roadmap (2: GitOps/Argo CD deployment, 3: multiagent consumers of this API).

## Stack and conventions

- Java 21, Quarkus (BOM `io.quarkus.platform:3.15.1`), Maven with wrapper (`./mvnw`). Do not add plain `mvn` instructions.
- Everything user-facing (README, docs, commits, code identifiers) in **English**.
- Conventional Commits style: `feat:`, `fix:`, `chore:`, `docs:`, `test:`, `ci:`.
- Package root: `com.machinecampos.marketpulse`. One concern per class; prefer constructor injection over field injection.
- Records for immutable data transfer types; CDI beans `@ApplicationScoped` unless statefulness says otherwise.
- Do not add dependencies without a strong reason; Quarkus BOM versions only (no explicit versions on Quarkus artifacts).

## Data honesty

The service must never present sample/seeded data as real. `Rate.sample` exists for that: any seeded or placeholder entry must be flagged `sample=true`, and real providers must set `sample=false`. Keep this contract when adding providers.

## Commands

- Dev mode: `./mvnw quarkus:dev`
- Full build + tests: `./mvnw verify`
- Tests only: `./mvnw test`
- Container image: `docker build -f Dockerfile.jvm -t market-pulse .`

## Testing

Every REST endpoint gets a `@QuarkusTest` using REST Assured. Keep tests fast and JVM-mode only; no native-image tests in CI.

## CI

`.github/workflows/ci.yml` runs `./mvnw verify` on every push to `main` and every PR. A PR must be green before merging.
