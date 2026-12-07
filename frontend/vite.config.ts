import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
import { VitePWA } from 'vite-plugin-pwa'

export default defineConfig({
  plugins: [
    react(),
    VitePWA({
      registerType: 'autoUpdate',
      includeAssets: ['favicon.svg', 'apple-touch-icon.png'],
      manifest: {
        name: 'Perdeci Otomasyonu',
        short_name: 'Perdeci',
        description: 'Perde dükkanı için sipariş, ölçü, üretim, ödeme ve finans takibi',
        lang: 'tr',
        start_url: '/',
        display: 'standalone',
        background_color: '#fdf6ec',
        theme_color: '#7a3e2b',
        icons: [
          { src: 'ikon-192.png', sizes: '192x192', type: 'image/png' },
          { src: 'ikon-512.png', sizes: '512x512', type: 'image/png' },
          { src: 'ikon-maskable-512.png', sizes: '512x512', type: 'image/png', purpose: 'maskable' },
        ],
      },
      workbox: {
        // API yanıtları önbelleğe alınmaz; uygulama her zaman güncel veriyi görür.
        navigateFallbackDenylist: [/^\/api\//],
      },
    }),
  ],
  server: {
    // Geliştirmede /api istekleri Spring Boot'a (8080) yönlendirilir.
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})
