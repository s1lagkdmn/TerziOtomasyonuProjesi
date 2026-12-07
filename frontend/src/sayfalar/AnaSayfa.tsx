import { useEffect, useState } from 'react'
import { apiGet, type DurumYaniti } from '../api/istemci'

export default function AnaSayfa() {
  const [durum, setDurum] = useState<'yukleniyor' | 'bagli' | 'baglanamadi'>('yukleniyor')

  useEffect(() => {
    apiGet<DurumYaniti>('/durum')
      .then(() => setDurum('bagli'))
      .catch(() => setDurum('baglanamadi'))
  }, [])

  return (
    <section>
      <h1>Hoş geldiniz</h1>
      <p>Sipariş, ölçü, üretim, ödeme ve finans takibi tek yerde.</p>
      <p className={`rozet rozet-${durum}`}>
        {durum === 'yukleniyor' && 'Sunucuya bağlanılıyor…'}
        {durum === 'bagli' && 'Sunucu bağlantısı çalışıyor'}
        {durum === 'baglanamadi' && 'Sunucuya ulaşılamadı (backend çalışıyor mu?)'}
      </p>
    </section>
  )
}
