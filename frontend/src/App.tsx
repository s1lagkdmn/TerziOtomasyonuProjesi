import { BrowserRouter, Route, Routes } from 'react-router-dom'
import Yerlesim from './bilesenler/Yerlesim'
import AnaSayfa from './sayfalar/AnaSayfa'
import YakindaSayfa from './sayfalar/YakindaSayfa'

export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route element={<Yerlesim />}>
          <Route index element={<AnaSayfa />} />
          <Route path="siparisler" element={<YakindaSayfa baslik="Siparişler" />} />
          <Route path="isler" element={<YakindaSayfa baslik="İşler" />} />
          <Route path="finans" element={<YakindaSayfa baslik="Finans" />} />
        </Route>
      </Routes>
    </BrowserRouter>
  )
}
