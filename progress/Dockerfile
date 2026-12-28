FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /src
COPY pom.xml .
COPY src src
RUN --mount=type=cache,target=/root/.m2,sharing=locked mvn -B -ntp compile dependency:copy-dependencies

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /src/target/classes/ classes/
COPY --from=build /src/target/dependency/ lib/
USER 10001
EXPOSE 8080
ENTRYPOINT ["java", "-cp", "classes:lib/*", "tracker.Main"]
