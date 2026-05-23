# Fase 1: Build (Compila el código dentro del contenedor)
FROM gradle:8.4-jdk21 AS build
WORKDIR /app

# Copia los archivos necesarios para resolver dependencias y compilar
COPY build.gradle settings.gradle? ./
# Copia el código fuente
COPY src ./src

# Ejecuta el build. Esto genera el .jar dentro del contenedor
RUN gradle clean build -x test

# Fase 2: Runtime (Solo el .jar para ejecutar)
FROM eclipse-temurin:21-jre-alpine
COPY --from=build /app/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
