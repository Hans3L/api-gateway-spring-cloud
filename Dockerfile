FROM eclipse-temurin:21-jre-alpine-3.22
LABEL maintainer="h4ns3l@gmail.com"
LABEL version="1.0"
WORKDIR /app
ARG artifact_id
ARG artifact_version
ARG APP_USER=appuser
ARG APP_UID=1000
ENV jar_file="${artifact_id}-${artifact_version}.jar"

RUN addgroup -g ${APP_UID} ${APP_USER} && \
    adduser -D -u ${APP_UID} -G ${APP_USER} -h /home/${APP_USER} -s /sbin/nologin ${APP_USER}


COPY  --chown=${APP_USER}:${APP_USER} target/*.jar /app/app.jar
USER ${APP_USER}
EXPOSE 50412

ENTRYPOINT ["java"]
CMD ["-jar", "/app/app.jar", "-Duser.timezone=America/Lima", "${java_options}"]