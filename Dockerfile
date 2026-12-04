# Build with the Gradle wrapper so the container uses this project's Gradle 8.14.6.
FROM eclipse-temurin:17-jdk-jammy AS builder
WORKDIR /app

COPY . .
RUN chmod +x ./gradlew && ./gradlew clean bootJar --no-daemon

# Keep the runtime image smaller than the builder image.
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
RUN mkdir -p /app/data

COPY --from=builder /app/build/libs/app.jar /app/app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
