FROM eclipse-temurin:21-jre-alpine

RUN adduser -D tca
USER tca

VOLUME /tmp
COPY app.jar app.jar
COPY applicationinsights/*.jar applicationinsights-agent.jar
COPY applicationinsights/*.json ./

ENTRYPOINT ["java", "-javaagent:applicationinsights-agent.jar", "-Djava.security.egd=file:/dev/./urandom","-jar","/app.jar"]
