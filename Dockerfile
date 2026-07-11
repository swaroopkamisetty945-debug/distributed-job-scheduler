FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/distributed-job-scheduler-1.0.0.jar app.ja
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
