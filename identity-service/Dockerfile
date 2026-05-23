FROM  eclipse-temurin:17-jdk-alpine
LABEL authors="Kitchu"
COPY target/*.jar identity-service-0.0.1-SNAPSHOT.jar

ENTRYPOINT ["java", "-jar", "/identity-service-0.0.1-SNAPSHOT.jar"]