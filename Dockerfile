# Stage 1: Build the application using Maven
FROM maven:3.9.9-eclipse-temurin-21-alpine AS builder

# Set the working directory inside the container
WORKDIR /workspace

# Copy the Maven project file and download dependencies (cache-friendly)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy the source code
COPY src ./src

ENV SPRING_PROFILES_ACTIVE=prod

# Package the application; skip tests for faster builds (remove -DskipTests if you want to run tests)
RUN mvn clean package

RUN mv ./target/*.jar app.jar



# Stage 2: Create the final image using a lightweight OpenJDK runtime
FROM eclipse-temurin:21-jre-alpine

# Set working directory in the runtime container
WORKDIR /app

RUN adduser -D backend
USER backend

# Copy the executable JAR file from the builder stage
# Adjust the wildcard if your JAR file name is different
COPY --from=builder /workspace/app.jar .

# Expose port 8080 so that it can be mapped by Docker Compose
EXPOSE 8080

ENV SPRING_PROFILES_ACTIVE=prod
ENV JAVA_OPTS="-Xmx256m -Xms128m"
# Define the command to run the Spring Boot application
CMD java -Djava.security.egd=file:/dev/./urandom $JAVA_OPTS -jar /app/app.jar
