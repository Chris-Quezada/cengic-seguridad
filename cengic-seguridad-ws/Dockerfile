FROM maven:3.9-eclipse-temurin-11 AS build
WORKDIR /src

COPY cengic-seguridad-core-beans ./cengic-seguridad-core-beans
COPY cengic-seguridad-core ./cengic-seguridad-core
COPY cengic-seguridad-ws ./cengic-seguridad-ws

RUN mvn -q -DskipTests -f cengic-seguridad-core-beans/pom.xml clean install && \
    mvn -q -DskipTests -f cengic-seguridad-core/pom.xml clean install && \
    mvn -q -DskipTests -f cengic-seguridad-ws/pom.xml clean package

FROM tomcat:9.0-jdk11-temurin
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /src/cengic-seguridad-ws/target/seguridad-ws.war /usr/local/tomcat/webapps/seguridad-ws.war
EXPOSE 8080