# Multi-stage build: build WAR with Maven, then run on Tomcat

# 1) Build stage
FROM maven:3.9.8-eclipse-temurin-17 AS build
WORKDIR /app

# Copy only pom first to leverage Docker layer caching
COPY pom.xml ./
RUN mvn -q -e -B -DskipTests dependency:go-offline

# Now copy sources and build
COPY src ./src
RUN mvn -q -e -B -DskipTests package

# 2) Runtime stage with Tomcat 9 on JDK 17
FROM tomcat:9.0-jdk17-temurin

# Clean default webapps
RUN rm -rf /usr/local/tomcat/webapps/*

# Deploy our WAR as ROOT.war to serve at context "/"
COPY --from=build /app/target/remote-service.war /usr/local/tomcat/webapps/ROOT.war

# Expose HTTP port
EXPOSE 8080

# Default command starts Tomcat
CMD ["catalina.sh", "run"]
