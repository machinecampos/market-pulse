# market-pulse

Market data aggregator: collects exchange rates and market indices from public APIs in the background and serves them through a simple REST API with a lightweight read-only UI.

> Work in progress — the first skeleton is being built in a pull request.

## Planned stack

- Java 21 / Quarkus / Maven
- Scheduled background collection
- REST + lightweight web UI
- Kubernetes-ready (GitOps in a follow-up project)
