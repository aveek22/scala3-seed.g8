FROM sbtscala/scala-sbt:eclipse-temurin-alpine-24.0.1_9_1.12.2_3.8.1 AS builder
COPY target/scala-$scala_version$/$name$-assembly.jar /app/app.jar
# Note that the Xmx1536M is lower than the requested memory because the JVM heap memory doesn't account for the used RocksDB memory
ENTRYPOINT ["java", "-Xms512M", "-Xmx1536M", "-jar", "/app/app.jar"]