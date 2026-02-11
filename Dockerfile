ARG DOCKER_REGISTRY_PREFIX
# FROM eclipse-temurin:21-jre-noble
# for local build
FROM ${DOCKER_REGISTRY_PREFIX}eclipse-temurin:21-jre-noble

LABEL maintainer = "chris<chris@kpcard.co.kr>"
LABEL app="ktree-v2"

# add user and switch
# RUN useradd -ms /bin/bash appadmin
USER ubuntu

WORKDIR /home/ubuntu

COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT java $JAVA_OPTS -XX:+UnlockExperimentalVMOptions -XshowSettings:vm -Djava.security.egd=file:/dev/./urandom -jar app.jar

# build image
# docker build -t registry.kpcard.co.kr/kr.co.kpcard/ktree-v2:local .
# docker build -t registry.kpcard.co.kr/kr.co.kpcard/ktree-v2:local --build-arg DOCKER_REGISTRY_PREFIX=docker.kpcard.co.kr/ .
#
# run container
# docker run -it --rm --name ktree-v2 --publish 8080:8080 -e TZ=Asia/Seoul -e SPRING_PROFILES_ACTIVE=development -e VAULT_ADDR= -e VAULT_TOKEN= registry.kpcard.co.kr/kr.co.kpcard/ktree-v2:local
