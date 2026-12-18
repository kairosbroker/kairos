FROM openjdk:25-ea-slim-bookworm AS base

RUN mkdir app

WORKDIR app/

COPY entrypoint entrypoint
COPY gradle/ gradle/
COPY .gradle/ .gradle/
COPY gradlew gradlew
COPY build.gradle build.gradle
COPY src/ src/

FROM base AS copied_files

RUN --network=host ./gradlew build

FROM copied_files AS compiled

ENTRYPOINT [ "/app/entrypoint" ]