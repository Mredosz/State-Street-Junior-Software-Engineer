import Header from "./Header.tsx";
import { Outlet } from "react-router";

export default function Layout() {
  return (
    <main className="min-h-screen flex flex-col w-full">
      <Header />
      <Outlet />
    </main>
  );
}
