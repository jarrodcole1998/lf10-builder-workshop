FROM maven:3.9-eclipse-temurin-25-alpine

WORKDIR /workspace

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY .. .

CMD ["mvn", "test"]