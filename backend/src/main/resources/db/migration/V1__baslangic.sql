-- İlk migration. Tablolar ER diyagramı çizildikten sonra V2, V3... olarak eklenecek.
-- Kural: para alanları NUMERIC(12,2), tarih-saat alanları TIMESTAMPTZ,
-- dükkana ait her tabloda dukkan_id (kiracı izolasyonu).
SELECT 1;
