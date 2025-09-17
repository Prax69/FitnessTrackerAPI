# ---- STAGE 1: Build the fat JAR with JDK 24 ----
# Use an official Gradle image with JDK 24 as the builder image
FROM gradle:8.9-jdk24 AS builder

# Set the working directory inside the container
WORKDIR /app

# Copy the Gradle wrapper files and project source
COPY gradlew .
COPY gradle/ gradle/
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY src/ src/

# Make the Gradle wrapper executable
RUN chmod +x ./gradlew

# Build the project using the Gradle wrapper
# Use --no-daemon for CI/CD builds
RUN ./gradlew clean build --no-daemon

# ---- STAGE 2: Create the final, lightweight runtime image ----
# Use a lightweight JRE 24 image for the production environment
FROM openjdk:24-jre-slim

# Set the working directory
WORKDIR /app

# Copy the built JAR from the builder stage into this new stage
COPY --from=builder /app/build/libs/*.jar ./app.jar

# Define the command to run the application
CMD ["java", "-jar", "app.jar"]
