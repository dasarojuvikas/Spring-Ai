# ---------- Build Stage ----------
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy pom.xml first (for dependency caching)
COPY pom.xml .
RUN mvn -B dependency:go-offline

# Copy source code
COPY src ./src

# Build the application (skip tests)
RUN mvn -B clean package -DskipTests


# ---------- Runtime Stage ----------
FROM eclipse-temurin:17-jre

WORKDIR /app

# Create non-root user (security best practice)
RUN useradd -ms /bin/bash springuser
USER springuser

# Copy only the built JAR
COPY --from=build /app/target/*.jar app.jar

# Expose your application port
EXPOSE 8081

# Run Spring Boot app
ENTRYPOINT ["java", "-jar", "app.jar"]
