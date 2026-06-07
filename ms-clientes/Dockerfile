# ============================================================
# ms-clientes — Dockerfile multi-stage
# Etapa 1 (build):   compila el jar con el Maven Wrapper.
# Etapa 2 (runtime): imagen JRE slim, sin Maven ni código fuente.
# Resultado: imagen final pequeña y segura (usuario no-root).
# ============================================================

# ---------- Etapa 1: build ----------
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

# Copiamos primero lo necesario para resolver dependencias (capa cacheable):
# si el pom no cambia, Docker reutiliza la descarga de dependencias.
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
# Normaliza CRLF->LF en mvnw (por si se generó en Windows) y lo hace ejecutable.
RUN sed -i 's/\r$//' mvnw && chmod +x mvnw && ./mvnw dependency:go-offline -B

# Ahora el código fuente y el empaquetado (sin tests; se corren en CI).
COPY src/ src/
RUN ./mvnw clean package -DskipTests -B

# ---------- Etapa 2: runtime ----------
FROM eclipse-temurin:17-jre-alpine AS runtime
WORKDIR /app

# Usuario no-root (buena práctica de seguridad: no correr como root).
RUN addgroup -S devsu && adduser -S devsu -G devsu

# Copiamos solo el jar resultante de la etapa de build.
COPY --from=build /app/target/*.jar app.jar
RUN chown devsu:devsu app.jar
USER devsu

EXPOSE 8080

# Arranque de la aplicación.
ENTRYPOINT ["java", "-jar", "app.jar"]
