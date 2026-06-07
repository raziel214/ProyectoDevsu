# ============================================================
# ms-cuentas — Dockerfile multi-stage
# Etapa 1 (build):   compila el jar con el Maven Wrapper.
# Etapa 2 (runtime): imagen JRE slim, sin Maven ni código fuente.
# ============================================================

# ---------- Etapa 1: build ----------
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
# Normaliza CRLF->LF en mvnw (por si se generó en Windows) y lo hace ejecutable.
RUN sed -i 's/\r$//' mvnw && chmod +x mvnw && ./mvnw dependency:go-offline -B

COPY src/ src/
RUN ./mvnw clean package -DskipTests -B

# ---------- Etapa 2: runtime ----------
FROM eclipse-temurin:17-jre-alpine AS runtime
WORKDIR /app

# Usuario no-root (buena práctica de seguridad).
RUN addgroup -S devsu && adduser -S devsu -G devsu

COPY --from=build /app/target/*.jar app.jar
RUN chown devsu:devsu app.jar
USER devsu

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
