FROM eclipse-temurin:21-jdk-jammy

LABEL maintainer="shekinah.com"

COPY target/elevatormanagement-0.0.1-SNAPSHOT.jar elevatormanagement-0.0.1-SNAPSHOT.jar

ENTRYPOINT ["java", "-jar", "elevatormanagement-0.0.1-SNAPSHOT.jar"]