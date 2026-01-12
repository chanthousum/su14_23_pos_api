mvn clean package -DskipTests
docker build -t su14_23_api .
docker compose up -d --build