# Perdeci Otomasyonu

Tek dükkanlı bir perdecinin sipariş, ölçü, üretim (tedarikçi ve terzi), ödeme/taksit ve aylık finans takibini
tek yerde toplayan web uygulaması. Dükkandaki bilgisayarda tarayıcıdan, eleman ve terzilerin telefonunda
PWA olarak (ana ekrana ekle) çalışır. Yazılım Tasarımı ve Mimarisi dersi projesi.

## Yapı

```
backend/    Spring Boot 4.2 (Java 21) REST API, PostgreSQL
database/   Tabloları oluşturan SQL dosyaları (sırayla elle çalıştırılır)
docs/       ER diyagramları ve tasarım notları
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

1. Veritabanı: `database/` klasöründeki dosyaları DataGrip ya da psql ile sırayla çalıştırın.
   `00_veritabani_olustur.sql` postgres kullanıcısıyla, `01`–`04` ise `perdeci` veritabanına bağlıyken.
   (Docker ile: `docker compose up -d` veritabanını ve kullanıcıyı oluşturur; ardından `01`–`04`'ü çalıştırın.)
   Farklı bağlantı bilgisi için `DB_URL`, `DB_KULLANICI`, `DB_SIFRE` ortam değişkenleri kullanılabilir.
2. Arka uç: `cd backend` ve `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).
   IntelliJ'de `backend/pom.xml` açılıp `PerdeciApplication` çalıştırılabilir. Adres: http://localhost:8080
3. Ön yüz: `cd frontend`, `npm install`, `npm run dev`. Adres: http://localhost:5173
   Ana sayfada "Sunucu bağlantısı çalışıyor" yazıyorsa iki taraf da ayakta demektir.

Testler: `cd backend && ./mvnw test`. Ön yüz derlemesi: `cd frontend && npm run build`.

## Kurallar

- Veritabanı değişiklikleri yalnızca `database/` klasörüne yeni numaralı SQL dosyası eklenerek yapılır
  (`05_...sql`); çalıştırılmış dosyalar değiştirilmez. Hibernate şema oluşturmaz (`ddl-auto: validate`).
- Para alanları `NUMERIC(12,2)` / `BigDecimal`, tarih-saat alanları `TIMESTAMPTZ`.
- Dükkana ait her tabloda `dukkan_id` bulunur; her sorgu dükkana göre filtrelenir.
- İş kuralı ihlalinde `IsKuraliIhlali("K9", "...")` fırlatılır; kural numaraları
  "Perdeci İş Kuralları (v1)" belgesindekilerle aynıdır.
