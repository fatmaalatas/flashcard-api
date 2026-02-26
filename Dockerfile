# Java 17 çalışma ortamı
FROM eclipse-temurin:17-jdk-alpine

# Uygulama klasörü
WORKDIR /app

# Maven ile oluşturduğumuz paketi içeri kopyalıyoruz
COPY target/*.jar app.jar

# Uygulamayı başlat
ENTRYPOINT ["java", "-jar", "app.jar"]