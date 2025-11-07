# Use Eclipse Temurin 21 as base image (more reliable)
FROM eclipse-temurin:21-jdk-alpine

# Set working directory
WORKDIR /app

# Install Maven using apk (Alpine package manager)
RUN apk update && apk add --no-cache maven

# Copy pom.xml first for better caching
COPY pom.xml .

# Copy source code
COPY src src

# Build the application
RUN mvn clean package -DskipTests

# Create a non-root user for security
RUN addgroup --system spring && adduser --system spring --ingroup spring
USER spring:spring

# Expose port
EXPOSE 8081

# Set environment variables
ENV JAVA_OPTS="-Xmx512m -Xms256m"
ENV SPRING_PROFILES_ACTIVE=docker

# Run the application
CMD ["sh", "-c", "java $JAVA_OPTS -jar target/*.jar"]
