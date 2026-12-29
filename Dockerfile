
# Stage 1: Build Java backend
FROM maven:3.9.11-eclipse-temurin-17 AS build

WORKDIR /app

COPY . .

RUN mvn -f backend/pom.xml clean package -DskipTests


# Stage 2: Run frontend and backend using Tomcat
FROM tomcat:10.1-jdk17-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

# Copy backend WAR
COPY --from=build /app/backend/target/backend-1.0.0.war /tmp/backend.war

# Extract backend into ROOT application
RUN mkdir -p /usr/local/tomcat/webapps/ROOT \
    && cd /usr/local/tomcat/webapps/ROOT \
    && jar -xf /tmp/backend.war \
    && rm /tmp/backend.war

# Copy frontend HTML, CSS, JavaScript and images
COPY frontend/ /usr/local/tomcat/webapps/ROOT/

EXPOSE 10000

# Configure Render port and disable unused shutdown port
CMD ["sh", "-c", "sed -i 's/port=\"8080\"/port=\"${PORT:-10000}\"/' /usr/local/tomcat/conf/server.xml && sed -i 's/port=\"8005\"/port=\"-1\"/' /usr/local/tomcat/conf/server.xml && catalina.sh run"]
