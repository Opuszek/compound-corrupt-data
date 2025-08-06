FROM eclipse-temurin@sha256:1ebe50132ef974b48c850acf45f15be971b28d7a4d2c85849ceb26d782e74983

ARG DATA_PROVIDER_JAR=jars/data-provider.jar
ARG DATA_PROVIDER_CONFIGURATION=configuration/data-provider/application.properties

WORKDIR /opt/app
COPY ${DATA_PROVIDER_JAR} .
COPY ${DATA_PROVIDER_CONFIGURATION} .

CMD ["java", "-jar", "data-provider.jar", "/opt/app/application.properties"]
