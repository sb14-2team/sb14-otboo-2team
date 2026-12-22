FROM amazoncorretto:25

WORKDIR /app

COPY otboo-batch/build/libs/app.jar app.jar

USER 10001:10001

ENTRYPOINT ["java", "-jar", "app.jar"]