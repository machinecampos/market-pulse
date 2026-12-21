# market-pulse

Market data aggregator built with Quarkus. It collects exchange rates and market indices from public APIs on a schedule and serves them through a simple REST API, with a lightweight read-only UI on top.

This is the first project of a three-part portfolio roadmap:

1. **market-pulse** (this repository) — production-grade Quarkus service: scheduled background collection, REST API, tests, container image, CI.
2. **GitOps deployment** — Kubernetes manifests with Argo CD promoting this service across environments.
3. **Multiagent layer** — agents that consume this API to answer questions and act on market data.

## Stack

- Java 21, Quarkus, Maven
- REST API (`quarkus-rest`) with JSON (`quarkus-rest-jackson`)
- Scheduled background collection (`quarkus-scheduler`)
- Health probes (`quarkus-smallrye-health`)
- GitHub Actions CI

## Getting started

Prerequisites: JDK 21. Maven is not required — the Maven wrapper is included.

```bash
./mvnw quarkus:dev
```

Then open:

- `http://localhost:8080/api/rates` — current rates as JSON
- `http://localhost:8080/q/health` — liveness/readiness probes

Run the tests:

```bash
./mvnw verify
```

Build a container image:

```bash
docker build -f Dockerfile.jvm -t market-pulse .
```

## Status

The service currently serves **sample data** seeded in memory, refreshed by a scheduled collector. The next step is wiring real public market data providers behind the same `RateStore` contract.

## License

[MIT](LICENSE)
