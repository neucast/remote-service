Remote Service (Tomcat + Docker)

This project provides a minimal Java Servlet application packaged as a WAR and deployed to Apache Tomcat in a Docker container. It exposes a single endpoint:

GET /say-hello/{name}

Response:
{
  "message": "Hello {name}!"
}

Because the WAR is deployed as ROOT.war inside Tomcat, the context path is "/" (no app prefix).

Prerequisites
- Docker
- Internet access to pull base images

Build and run with Docker
1) Build the image:
   docker build -t remote-service:latest .

2) Run the container (maps host port 8080 to container port 8080):
   docker run --rm -p 8080:8080 --name remote-service remote-service:latest

3) Test the endpoint from your host:
   curl http://localhost:8080/say-hello/Alice
   -> {"message":"Hello Alice!"}

Notes
- The app is built with Maven in a multi-stage Docker build; no local Maven/Java is required.
- Java 17 and Servlet API 4 are used. The container runs Tomcat 9 on JDK 17.
- If you prefer an app context like "/remote-service", change the copy line in Dockerfile to copy the WAR as /usr/local/tomcat/webapps/remote-service.war instead of ROOT.war.

Deploying to the Internet
- Expose port 8080 of your server to the Internet (e.g., via security groups/firewall rules) and map a public port to container port 8080.
- Optionally place a reverse proxy (e.g., Nginx) or a cloud load balancer in front and configure TLS.
