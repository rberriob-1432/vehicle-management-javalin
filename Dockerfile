# ETAPA 1: Compilación
FROM maven:3.9.12-eclipse-temurin-21 AS build

WORKDIR /build

COPY pom.xml .
COPY src ./src

RUN mvn -B clean package dependency:copy-dependencies \
    -DincludeScope=runtime \
    -DoutputDirectory=target/dependency

# ETAPA 2: Ejecución
FROM eclipse-temurin:21-jre

WORKDIR /app

RUN useradd --system --create-home appuser

COPY --from=build /build/target/vehicle-management-javalin-1.0.0.jar app.jar
COPY --from=build /build/target/dependency ./dependency

RUN chown -R appuser:appuser /app

USER appuser

EXPOSE 8000

ENTRYPOINT ["java", "-cp", "app.jar:dependency/*", "com.rabb.vehicles.Main"]
