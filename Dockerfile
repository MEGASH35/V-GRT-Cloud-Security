
# Stage 1: Build Java WAR
FROM maven:3.9.11-eclipse-temurin-17 AS build

WORKDIR /app
COPY . .

RUN mvn -f backend/pom.xml clean package -DskipTests

# Stage 2: Run Tomcat
FROM tomcat:10.1-jdk17-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

COPY --from=build /app/backend/target/backend-1.0.0.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 10000

CMD ["sh", "-c", "sed -i 's/port=\"8080\"/port=\"${PORT:-10000}\"/' /usr/local/tomcat/conf/server.xml && sed -i 's/port=\"8005\"/port=\"-1\"/' /usr/local/tomcat/conf/server.xml && catalina.sh run"]
