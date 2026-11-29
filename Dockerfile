# syntax=docker/dockerfile:1
FROM maven:3.9-eclipse-temurin-21-alpine AS build
RUN --mount=type=bind,source=.,target=/source \
    cp -r /source /build && mvn -B -ntp -f /build/pom.xml package && rm -rf /root/.m2/repository

FROM eclipse-temurin:21-jre-alpine
COPY --from=build /build/target/absences-1.0.0.jar /app.jar
USER 10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
