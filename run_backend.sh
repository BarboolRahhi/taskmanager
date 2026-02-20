#!/bin/bash
# Explicitly use Java 21
export JAVA_HOME="/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home"
echo "Using Java: $JAVA_HOME"
./mvnw spring-boot:run
