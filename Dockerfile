# Etapa 1: build
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .

COPY src ./src
RUN mvn -B clean package -DskipTests

# Etapa: run (compatible con ARM/Mac M1/M2/M3/M4)
# Etapa única: solo runtime, usamos el JAR ya compilado

FROM eclipse-temurin:21-jre

WORKDIR /app

# Copiamos el JAR que construiste con Maven local
COPY target/edutech-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]

