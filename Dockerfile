FROM eclipse-temurin:17-jre

ARG JAR_FILE=target/*.jar

WORKDIR /app

COPY ${JAR_FILE} /app/spring.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/app/spring.jar"]


