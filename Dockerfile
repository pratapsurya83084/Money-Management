FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/moneyManager-0.0.1-SNAPSHOT.jar moneyManager-v1.0.jar
EXPOSE 9090 
ENTRYPOINT ["java","-jar","moneyManager-v1.0.jar"]

