# Multi-arch bases pinned by digest (Renovate bumps them).
FROM maven:3.9-eclipse-temurin-21@sha256:99e61abcff91a9b1333463bd8451fb18495d6eba9250ac66a338b518f8278320 AS build
WORKDIR /app
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN ./mvnw -q --batch-mode dependency:go-offline
COPY src ./src
RUN ./mvnw -q --batch-mode package -DskipTests

FROM gcr.io/distroless/java21-debian12:nonroot@sha256:7e37784d94dccbf5ccb195c73b295f5ad00cd266512dfbac12eb9c3c28f8077d
WORKDIR /app
ENV PORT=8080 JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75"
COPY --from=build /app/target/app.jar ./app.jar
EXPOSE 8080
# distroless "nonroot"; numeric so Kubernetes runAsNonRoot can verify it
USER 65532:65532
CMD ["app.jar"]
