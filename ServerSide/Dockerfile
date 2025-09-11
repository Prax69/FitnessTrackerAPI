# -------- Stage 1: Build the application --------
FROM gradle:8.5-jdk24 AS build
WORKDIR /app

# Copy only gradle wrapper and build files first for caching
COPY build.gradle settings.gradle gradlew ./
COPY gradle ./gradle

# Download dependencies
RUN ./gradlew build -x test --no-daemon || return 0

# Copy actual source code
COPY src ./src

# Build the jar
RUN ./gradlew clean bootJar --no-daemon

# -------- Stage 2: Run the application --------
FROM eclipse-temurin:17-jdk AS run
WORKDIR /app

# Copy jar from build stage
COPY --from=build /app/build/libs/*.jar app.jar

# Expose port (change if needed)
EXPOSE 8080

# Run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
