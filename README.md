# Perdeci Otomasyonu

Tek dükkanlı bir perdecinin sipariş, ölçü, üretim (tedarikçi ve terzi), ödeme/taksit ve aylık finans takibini
tek yerde toplayan web uygulaması. Dükkandaki bilgisayarda tarayıcıdan, eleman ve terzilerin telefonunda
PWA olarak (ana ekrana ekle) çalışır. Yazılım Tasarımı ve Mimarisi dersi projesi.

## Yapı

```
backend/    Spring Boot 4.2 (Java 21) REST API, PostgreSQL, Flyway
frontend/   React 19 + Vite 8 + TypeScript, PWA (vite-plugin-pwa)
docker-compose.yml   Geliştirme için PostgreSQL
```

Arka uç modüler monolittir. `com.perdeci` altındaki her modül
(`uyelik`, `katalog`, `siparis`, `uretim`, `odeme`, `finans`, `bildirim`, `ortak`)
kendi içinde `controller`, `service`, `repository`, `entity`, `dto`, `mapper` paketlerine ayrılır.

## Gerekenler

- JDK 21
- Node.js 22.12 veya üzeri (Vite 8 için)
- PostgreSQL 17 (Docker ile ya da bilgisayara kurulu)

## Çalıştırma

1. Veritabanı (Docker varsa): `docker compose up -d`
   Docker yoksa yerel PostgreSQL'de `perdeci` adında veritabanı ve aynı adla kullanıcı/şifre oluşturun
   ya da `DB_URL`, `DB_KULLANICI`, `DB_SIFRE` ortam değişkenlerini verin.
2. Arka uç: `cd backend` ve `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).
   IntelliJ'de `backend/pom.xml` açılıp `PerdeciApplication` çalıştırılabilir. Adres: http://localhost:8080
3. Ön yüz: `cd frontend`, `npm install`, `npm run dev`. Adres: http://localhost:5173
   Ana sayfada "Sunucu bağlantısı çalışıyor" yazıyorsa iki taraf da ayakta demektir.

Testler: `cd backend && ./mvnw test`. Ön yüz derlemesi: `cd frontend && npm run build`.

## Kurallar

- Veritabanı değişiklikleri yalnızca Flyway ile: `backend/src/main/resources/db/migration/V2__...sql`.
  Hibernate şema oluşturmaz (`ddl-auto: validate`).
- Para alanları `NUMERIC(12,2)` / `BigDecimal`, tarih-saat alanları `TIMESTAMPTZ`.
- Dükkana ait her tabloda `dukkan_id` bulunur; her sorgu dükkana göre filtrelenir.
- İş kuralı ihlalinde `IsKuraliIhlali("K9", "...")` fırlatılır; kural numaraları
  "Perdeci İş Kuralları (v1)" belgesindekilerle aynıdır.
