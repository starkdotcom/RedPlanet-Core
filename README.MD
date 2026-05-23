[//]: # (install the dependecies and skip tests)
mvn clean package -DskipTests

[//]: # (Tell Docker Compose to build and start all services in the compose)
docker-compose up --build

[//]: # (Tell Docker Compose to rebuild and restart only that specific service)
docker-compose up --build -d identity-service
