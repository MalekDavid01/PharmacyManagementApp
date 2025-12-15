## Stage 1: Build the application artifact
#FROM openjdk:17-jdk-slim AS build
#WORKDIR /app
## Copy source code and build files
#COPY gradlew .
#COPY gradle gradle
#COPY build.gradle .
#COPY src src
## Run the Gradle build command inside the container
#RUN ./gradlew build --no-daemon -x test
#
## Stage 2: Create a lightweight runtime image
#FROM openjdk:17-jdk-slim
#WORKDIR /app
## Copy the built JAR file from the 'build' stage
#COPY --from=build /app/build/libs/*.jar app.jar
## Expose the port Spring Boot runs on (8080 by default)
#EXPOSE 8080
## Command to run the application when the container starts
#ENTRYPOINT ["java", "-jar", "app.jar"]

# ---- Build stage ----
FROM gradle:8.10-jdk17-alpine AS builder

WORKDIR /app

COPY . .

RUN chmod +x gradlew && ./gradlew bootJar --no-daemon

# ---- Run stage ----
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY --from=builder /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]

