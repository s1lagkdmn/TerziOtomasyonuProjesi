# Veritabanı tasarımı (ER) — v1

53 tablo, 4 diyagram. Kaynak: formdaki sınıf diyagramları (Şekil 4.1–4.7) ve "Perdeci İş Kuralları (v1)".
Diyagramlar `.dbml` dosyalarından üretildi; [dbdiagram.io](https://dbdiagram.io)'ya yapıştırıp düzenlenebilir.

| Diyagram | Modüller | Tablo |
| --- | --- | --- |
| [uyelik.png](uyelik.png) | uyelik | 11 |
| [katalog_siparis.png](katalog_siparis.png) | katalog, siparis | 19 |
| [uretim_odeme.png](uretim_odeme.png) | uretim, odeme | 15 |
| [finans_bildirim.png](finans_bildirim.png) | finans, bildirim | 8 |

Her diyagramda başka modülden gelen tablolar (ör. `dukkan`, `calisan`) yalnızca `id` ile gösterilir.

## Tasarım kararları

1. **Kiracı izolasyonu:** Dükkana ait her ana tabloda `dukkan_id` var; alt tablolar (oda, kalem, taksit...) dükkanı üst tablodan alır.
2. **Çalışanlar tek tabloda:** Patron, eleman ve terzi `calisan` tablosunda, `tur` sütunuyla ayrılır (JPA `SINGLE_TABLE`). Eleman tek dükkana bağlıdır (`calisan.dukkan_id`); patron `ortaklik`, terzi `terzi_dukkan` üzerinden birden çok dükkana bağlanabilir.
3. **Müşteri ayrı tabloda:** Müşteri giriş yapmadığı ve dükkana ait olduğu için `calisan` ile aynı tabloda değil. Formdaki soyut `Kullanici` sınıfı kodda `@MappedSuperclass` olarak kalır.
4. **Sipariş kalemi kalıtımı:** `siparis_kalemi` ortak alanları tutar; `kumasli_kalem`, `mekanizmali_kalem`, `metrelik_kalem`, `tadilat_kalemi` aynı `id` ile ona bağlanır (JPA `JOINED`).
5. **Enumlar `varchar`:** Durumlar ve türler metin olarak tutulur (JPA `EnumType.STRING`) ve `CHECK` kısıtıyla sınırlanır. State deseninde enum değeri durum nesnesine çevrilir.
6. **Para ve zaman:** Para `numeric(12,2)`, oranlar `numeric(5,2)`, ölçüler metre cinsinden `numeric(6,2)`, zaman `timestamptz`.
7. **İyimser kilit:** `siparis`, `siparis_kalemi`, `dikis_talebi`, `is_kaydi` tablolarında `surum` (@Version) sütunu var.
8. **Dondurulmuş maliyet (K6):** `siparis_kalemi.malzeme_maliyeti` ve `iscilik_maliyeti` onay anındaki değerleri tutar.
9. **Türetilen değerler saklanmaz:** Kalan borç, finans raporu ve ortak payları sorguyla hesaplanır.
10. **Silme yok, pasifleştirme var:** `calisan.aktif`, `dukkan.aktif`, `musteri.anonimlestirildi` (K27, K30).
11. **Ad çakışmaları:** `is` ve `not` SQL'de ayrılmış kelime olduğu için tablolar `is_kaydi`, sütunlar `notlar` adını aldı.

## Formdaki sınıflardan farklar

- `DahiliFiyatListesi` ayrı tablo değil; `dahili_fiyat` satırları doğrudan dükkana bağlı.
- `TerziFiyatListesi`'nde `dukkan_id` boş olan liste terzinin ana listesidir (Prototype'ın kopyalandığı kaynak).
- `FabrikaSiparisi` → `tedarik_siparisi`, `Fabrika` → `tedarikci` (iş kuralları bölüm 7).
- Yeni: `musteri_mesaji` (Telegram yeniden deneme, K31), `onay_talebi_dagilim` ve `onay_talebi_oy` (K26).

## Gözden geçirirken bakılacaklar

- Eleman gerçekten tek dükkanda mı çalışır? Birden çok dükkan gerekiyorsa `eleman_dukkan` tablosu eklenir.
- Bir siparişin tek adresi mi var (şu an `siparis.adres_id`), yoksa odalar farklı adreslerde olabilir mi?
- Dikiş talebi tek siparişe mi bağlı (şu an öyle), yoksa farklı siparişlerin kalemleri tek talepte toplanabilir mi?

Tabloları oluşturan SQL dosyaları: kökteki `database/` klasörü (`01_uyelik.sql` ... `04_finans_bildirim.sql`).
