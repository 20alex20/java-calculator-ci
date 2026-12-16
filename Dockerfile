FROM --platform=$BUILDPLATFORM eclipse-temurin:17-jdk AS build
WORKDIR /workspace

COPY gradle/ gradle/
COPY gradlew ./
COPY build.gradle settings.gradle ./
COPY src/ src/
RUN ./gradlew --no-daemon --console=plain build

FROM eclipse-temurin:17-jre
WORKDIR /app

COPY --from=build /workspace/build/libs/calculator.jar ./
USER 10001:10001
ENTRYPOINT ["java", "-jar", "/app/calculator.jar"]
