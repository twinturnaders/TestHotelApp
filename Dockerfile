
FROM node:22 AS frontend-build
WORKDIR /app/frontend
COPY src/main/UI/ .
RUN npm install --legacy-peer-deps && npm run build -- --configuration production

FROM maven:3.9.5-eclipse-temurin-21 AS backend-build
WORKDIR /app/backend
COPY .. .
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jdk
VOLUME /tmp
WORKDIR /app

COPY --from=backend-build /app/backend/target/*.jar app.jar



COPY --from=frontend-build /app/resources/static /app/public

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
