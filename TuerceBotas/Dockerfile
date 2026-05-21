# Imagen oficial de java
FROM eclipse-temurin:21-jdk-alpine

#Carpeta de trabajo dentro del contenedor
WORKDIR /app

#Copiamos el archivo .jar que genera Spring al contenedor
COPY target/*.jar app.jar

#Configoramos el puerto
EXPOSE 8080

#Comando que ejecutara docker al encenderse
ENTRYPOINT["java","-jar","app.jar"]