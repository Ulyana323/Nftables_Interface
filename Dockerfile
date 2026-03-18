FROM maven:3.8.4-openjdk-17-slim AS builder

WORKDIR /build

COPY application/pom.xml .
COPY application/src ./src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jdk

WORKDIR /app

RUN apt-get update && apt-get install -y \
    libxrender1 \
    libxtst6 \
    libxi6 \
    libxext6 \
    libxrandr2 \
    libgtk-3-0 \
    && rm -rf /var/lib/apt/lists/*

COPY --from=builder /build/target/iptables_GUI-1.0-SNAPSHOT-jar-with-dependencies.jar app.jar

RUN echo '#!/bin/bash\n\
echo "Starting Swing app..."\n\
export DISPLAY=172.31.96.1:0 \n\
java -jar app.jar' > /app/run.sh && \
    chmod +x /app/run.sh

CMD ["./run.sh"]