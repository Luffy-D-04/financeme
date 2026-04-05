# ─────────────────────────────────────────────────────────────────────────────
# FinanceMe Banking Microservice - Dockerfile
# Multi-stage build: keeps final image lean (~150MB vs ~500MB)
# ─────────────────────────────────────────────────────────────────────────────

# Stage 1: Build
FROM maven:3.8.6-openjdk-11-slim AS builder
WORKDIR /app

# Cache dependencies layer separately (only re-downloads if pom.xml changes)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source and build
COPY src ./src
RUN mvn clean package -DskipTests -B

# ─────────────────────────────────────────────────────────────────────────────
# Stage 2: Runtime
FROM openjdk:11-jre-slim
WORKDIR /app

# Create non-root user for security
RUN groupadd -r financeme && useradd -r -g financeme financeme

# Copy built JAR from Stage 1
COPY --from=builder /app/target/financeme-1.0.0.jar financeme.jar

# Create log directory
RUN mkdir -p /var/log/financeme && chown -R financeme:financeme /var/log/financeme

USER financeme

# Expose port
EXPOSE 8080

# Health check for Docker/ECS
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD curl -f http://localhost:8080/health || exit 1

# Run with AWS profile — RDS_ENDPOINT, RDS_USERNAME, RDS_PASSWORD injected as env vars
ENTRYPOINT ["java", \
    "-Dspring.profiles.active=aws", \
    "-Djava.security.egd=file:/dev/./urandom", \
    "-Xms256m", "-Xmx512m", \
    "-jar", "financeme.jar"]