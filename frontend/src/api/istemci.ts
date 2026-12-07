// Tüm arka uç çağrıları bu dosyadaki yardımcıdan geçer.
// Giriş eklendiğinde token burada isteklere eklenecek.

export class ApiHatasi extends Error {
  readonly durumKodu: number

  constructor(durumKodu: number, mesaj: string) {
    super(mesaj)
    this.durumKodu = durumKodu
  }
}

export async function apiGet<T>(yol: string): Promise<T> {
  const yanit = await fetch(`/api${yol}`, { headers: { Accept: 'application/json' } })
  if (!yanit.ok) {
    throw new ApiHatasi(yanit.status, `İstek başarısız: ${yanit.status}`)
  }
  return (await yanit.json()) as T
}

export type DurumYaniti = { durum: string; zaman: string }
