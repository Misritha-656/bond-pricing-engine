FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -B clean verify
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /app/target/classes ./classes

CMD ["java", "-cp", "classes", "com.bondengine.App"]

