# Build stage
FROM maven:3.8.5-openjdk-8 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean install

# Package stage
FROM amazoncorretto:8
WORKDIR /app
COPY --from=build /app/target/resource-intensive-app-1.0-SNAPSHOT.jar .
CMD ["java", "-jar", "resource-intensive-app-1.0-SNAPSHOT.jar"]
