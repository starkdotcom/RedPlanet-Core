FROM  eclipse-temurin:17-jdk-alpine
LABEL authors="Kitchu"
RUN apk --no-cache add curl

COPY target/*.jar discovery-server-0.0.1-SNAPSHOT.jar

ENTRYPOINT ["java", "-jar", "/discovery-server-0.0.1-SNAPSHOT.jar"]