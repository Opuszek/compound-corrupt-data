FROM eclipse-temurin@sha256:1ebe50132ef974b48c850acf45f15be971b28d7a4d2c85849ceb26d782e74983

ARG JAR=jars/faulty-data-consumer.jar
ARG CONFIGURATION=configuration/faulty-data-consumer/application.properties

WORKDIR /opt/app
COPY ${JAR} .
COPY ${CONFIGURATION} .

CMD ["java", "-jar", "faulty-data-consumer.jar"]
