
# ==========================================
# STAGE 1: BUILD APPLICATION
# ==========================================

FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy Maven configuration first
COPY pom.xml .

# Download dependencies
RUN mvn dependency:go-offline

# Copy source code
COPY src ./src

# Build application
RUN mvn clean package -DskipTests


# ==========================================
# STAGE 2: RUN APPLICATION
# ==========================================

FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy compiled JAR from builder
COPY --from=builder /app/target/*.jar app.jar

# Application port
EXPOSE 8080

# Start Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
