import { useState } from "react";
import { useQuery } from "@tanstack/react-query";

import {
  getAllReservations,
  getReservationsByCustomer,
  getReservationsByDateRange,
} from "../http/reservation";

import SearchModeButton from "../components/reservations/SearchModeButton.tsx";
import DateRangeSearchForm from "../components/reservations/DateRangeSearchForm.tsx";
import CustomerSearchForm from "../components/reservations/CustomerSearchForm.tsx";
import ReservationCard from "../components/reservations/ReservationCard.tsx";
import QueryState from "../components/common/QueryState.tsx";

type SearchMode = "all" | "date" | "customer";

export default function ReservationPage() {
  const [mode, setMode] = useState<SearchMode>("all");

  const [search, setSearch] = useState({
    startDate: "",
    endDate: "",
    phone: "",
  });

  const { isLoading, isError, data } = useQuery({
    queryKey: ["reservations", mode, search],
    queryFn: () => {
      if (mode === "date") {
        return getReservationsByDateRange(search.startDate, search.endDate);
      }

      if (mode === "customer") {
        return getReservationsByCustomer(search.phone);
      }

      return getAllReservations();
    },
    enabled:
      mode === "all" ||
      (mode === "date" && !!search.startDate && !!search.endDate) ||
      (mode === "customer" && !!search.phone),
  });

  const changeMode = (newMode: SearchMode) => {
    setMode(newMode);
    setSearch({
      startDate: "",
      endDate: "",
      phone: "",
    });
  };

  const reservations = data ?? [];

  return (
    <main className="mx-auto w-full max-w-7xl px-4 py-10">
      <div className="mb-8">
        <h1 className="text-3xl font-bold tracking-tight text-gray-900">
          Reservations
        </h1>
        <p className="mt-2 text-gray-500">
          Browse and search through customer reservations.
        </p>
      </div>

      <div className="mb-6 flex flex-wrap gap-2">
        <SearchModeButton
          onClick={() => changeMode("all")}
          isActive={mode === "all"}
          text="All reservations"
        />
        <SearchModeButton
          onClick={() => changeMode("date")}
          isActive={mode === "date"}
          text="Search by date"
        />
        <SearchModeButton
          onClick={() => changeMode("customer")}
          isActive={mode === "customer"}
          text="Search by customer"
        />
      </div>

      {mode === "date" && (
        <DateRangeSearchForm
          onSearch={(startDate, endDate) => {
            setSearch({
              startDate,
              endDate,
              phone: "",
            });
          }}
        />
      )}

      {mode === "customer" && (
        <CustomerSearchForm
          onSearch={(phone) => {
            setSearch({
              startDate: "",
              endDate: "",
              phone,
            });
          }}
        />
      )}

      <div className="mb-4 flex items-center justify-between">
        <h2 className="text-lg font-semibold text-gray-900">
          Reservation list
        </h2>

        {!isLoading && (
          <span className="text-sm text-gray-500">
            {reservations.length} results
          </span>
        )}
      </div>

      <QueryState
        isLoading={isLoading}
        isError={isError}
        loadingMessage="Loading reservations..."
        errorMessage="Failed to load reservations."
      />

      {!isLoading && !isError && reservations.length === 0 && (
        <div className="flex min-h-48 items-center justify-center rounded-xl border border-dashed border-gray-300 bg-white">
          <p className="text-gray-500">No reservations found.</p>
        </div>
      )}

      {!isLoading && !isError && reservations.length > 0 && (
        <div className="grid gap-4">
          {reservations.map((reservation) => (
            <ReservationCard key={reservation.id} reservation={reservation} />
          ))}
        </div>
      )}
    </main>
  );
}
