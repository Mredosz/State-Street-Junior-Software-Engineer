import { createBrowserRouter, Navigate } from "react-router";
import CarsPage from "../pages/CarsPage.tsx";
import ReservationPage from "../pages/ReservationPage.tsx";
import ReservationFormPage from "../pages/ReservationFormPage.tsx";
import Layout from "../layout/Layout.tsx";

export const router = createBrowserRouter([
  {
    path: "/",
    element: <Layout />,
    children: [
      {
        index: true,
        element: <Navigate to="/cars" replace />,
      },
      {
        path: "/cars",
        element: <CarsPage />,
      },
      {
        path: "/reservations",
        element: <ReservationPage />,
      },
      {
        path: "/reservations/new",
        element: <ReservationFormPage />,
      },
    ],
  },
]);
