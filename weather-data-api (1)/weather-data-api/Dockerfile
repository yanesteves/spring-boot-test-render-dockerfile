# syntax=docker/dockerfile:1

# ---- Build stage ----
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Leverage Maven Wrapper for reproducible builds
COPY .mvn .mvn
COPY mvnw mvnw
COPY pom.xml pom.xml
RUN chmod +x mvnw

# Copy sources and build (skip tests for faster image builds)
COPY src src
RUN ./mvnw -q -DskipTests package

# ---- Runtime stage ----
FROM eclipse-temurin:21-jre
WORKDIR /app

# Porta padrão do Spring Boot
EXPOSE 8080

# Copia o artefato gerado pelo build
COPY --from=build /app/target/*.jar /app/app.jar

# Permite customizar opções da JVM em runtime
ENV JAVA_OPTS=""

# Inicia a aplicação
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]

