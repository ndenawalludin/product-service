# 🚀 Quarkus Microservices Demo (Kafka + PostgreSQL)

Proyek ini mendemokan arsitektur **microservices reaktif** dengan **Quarkus**, **Apache Kafka**, dan **PostgreSQL**. Terdiri dari dua layanan:
- `product-producer`: menerima data via HTTP dan kirim ke Kafka
- `product-consumer`: mendengarkan topik Kafka dan simpan data ke database

---

## ⚙️ Teknologi

- **Quarkus 3.x**
- **Java 17**
- **Apache Kafka**
- **PostgreSQL**
- **Gradle**
- **Docker & Docker Compose**

---

## 🔁 Alur Sistem

1. HTTP client (`curl`, Postman) kirim `POST` data produk
2. `product-producer` kirim data ke Kafka topic `products-in`
3. `product-consumer` dengarkan topic, proses data
4. Simpan ke tabel `product` di PostgreSQL

---

## ✅ Prasyarat

Pastikan sudah install:

- JDK 17+
- Docker & Docker Compose

---

## ▶️ Cara Menjalankan

### 1. Jalankan Infrastruktur

```bash
docker-compose up -d
