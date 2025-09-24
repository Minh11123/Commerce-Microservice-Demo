FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/search_service.jar /app/search_service.jar
EXPOSE 8090
ENTRYPOINT ["java","-jar","search_service.jar"]
