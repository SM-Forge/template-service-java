# service (Java template)

Created from `SM-Forge/template-service-java`. Follow
[add-a-service](https://github.com/SM-Forge/platform/blob/main/plugins/platform-ops/skills/platform-ops/references/rulebook/add-a-service.md)
for the rest (the `-cd` repo, secrets, registration).

- Java 21, JDK `HttpServer`, no framework: `GET /health`, `GET /metrics`, port `PORT` (8080).
  Swap in your framework of choice; keep the endpoints and the JaCoCo `check`.
- `./mvnw verify` runs tests and the JaCoCo line-coverage gate (`-Djacoco.line.coverage.minimum`, default 0.70).
- Image: distroless Java 21, non-root, `JAVA_TOOL_OPTIONS=-XX:MaxRAMPercentage=75`.
- CI: `pr.yml`, `main.yml`, `release.yml` call `SM-Forge/deployment-workflows@v1`.
