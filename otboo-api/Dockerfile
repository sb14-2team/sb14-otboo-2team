FROM amazoncorretto:25

WORKDIR /app

COPY otboo-api/build/libs/app.jar app.jar

EXPOSE 8080

USER 10001:10001

ENTRYPOINT ["java", "-jar", "app.jar"]