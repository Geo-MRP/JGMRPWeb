FROM eclipse-temurin:27-jdk AS build

RUN apt-get update && \
    apt-get install -y --no-install-recommends maven && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /workspace

COPY pom.xml .
COPY config ./config
COPY src ./src

RUN mvn -B package dependency:copy-dependencies \
    -DincludeScope=runtime \
    -DoutputDirectory=target/dependency

FROM eclipse-temurin:27-jre

WORKDIR /app

COPY --from=build --chown=10001:10001 /workspace/target/jgmrp-web-1.0-SNAPSHOT.jar ./app.jar
COPY --from=build --chown=10001:10001 /workspace/target/dependency ./dependency

USER 10001:10001

EXPOSE 8080

ENTRYPOINT ["java", "-cp", "/app/app.jar:/app/dependency/*", "com.geomrp.web.Main"]
