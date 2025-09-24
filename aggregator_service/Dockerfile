FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/aggregator-service.jar /app/aggregator-service.jar
EXPOSE 8090
ENTRYPOINT ["java","-jar","aggregator-service.jar"]
