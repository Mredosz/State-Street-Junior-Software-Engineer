import { NavLink } from "react-router";

const navLinkClass = ({ isActive }: { isActive: boolean }) =>
  `rounded-lg px-4 py-2 text-sm font-medium transition-colors ${
    isActive
      ? "bg-white/10 text-white"
      : "text-gray-300 hover:bg-white/10 hover:text-white"
  }`;

export default function Header() {
  return (
    <header className="w-full border-b border-gray-800 bg-gray-950">
      <nav className="mx-auto flex max-w-7xl items-center justify-between px-6 py-4">
        <NavLink to="/" className="flex items-center gap-2">
          <span className="text-2xl">🚗</span>
          <span className="text-xl font-bold tracking-tight text-white">
            CarRental
          </span>
        </NavLink>

        <div className="flex items-center gap-2">
          <NavLink to="/cars" className={navLinkClass}>
            Cars
          </NavLink>

          <NavLink to="/reservations" className={navLinkClass}>
            Reservations
          </NavLink>

          <NavLink
            to="/reservations/new"
            className="ml-3 rounded-lg bg-blue-500 px-5 py-2.5 text-sm font-semibold text-white transition hover:bg-blue-400"
          >
            Make Reservation
          </NavLink>
        </div>
      </nav>
    </header>
  );
}
