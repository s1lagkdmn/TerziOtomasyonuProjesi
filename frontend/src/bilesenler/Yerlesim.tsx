import { NavLink, Outlet } from 'react-router-dom'

const menu = [
  { yol: '/', ad: 'Ana sayfa' },
  { yol: '/siparisler', ad: 'Siparişler' },
  { yol: '/isler', ad: 'İşler' },
  { yol: '/finans', ad: 'Finans' },
]

export default function Yerlesim() {
  return (
    <div className="yerlesim">
      <header className="ust-bar">
        <span className="logo">Perdeci</span>
      </header>
      <main className="icerik">
        <Outlet />
      </main>
      {/* Telefonda altta, geniş ekranda solda duran menü */}
      <nav className="menu">
        {menu.map((m) => (
          <NavLink key={m.yol} to={m.yol} end={m.yol === '/'}>
            {m.ad}
          </NavLink>
        ))}
      </nav>
    </div>
  )
}
