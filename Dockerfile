FROM openjdk:21-slim
WORKDIR /app
COPY build/libs/*.jar app.jar
EXPOSE 8030
ENTRYPOINT ["java", "-jar", "app.jar"]