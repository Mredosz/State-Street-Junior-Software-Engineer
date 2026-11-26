import { useState, type SubmitEvent } from "react";
import { useMutation } from "@tanstack/react-query";

import { makeReservation } from "../http/reservation";
import type { ReservationRequestDto } from "../model/reservationRequestDto";
import CustomerDetailsFields from "../components/reservations/CustomerDetailsFields.tsx";
import VehicleSelection from "../components/reservations/VehicleSelection.tsx";
import RentalPeriodFields from "../components/reservations/RentalPeriodFields.tsx";

const today = () => {
  const date = new Date();
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, "0");
  const day = String(date.getDate()).padStart(2, "0");

  return `${year}-${month}-${day}`;
};

const initialCustomer = {
  name: "",
  surname: "",
  email: "",
  phoneNumber: "",
  birthday: "",
};

export default function ReservationFormPage() {
  const [formData, setFormData] = useState({
    carType: "SEDAN",
    startDate: "",
    endDate: "",
    customer: initialCustomer,
  });

  const reservationMutation = useMutation({
    mutationFn: (request: ReservationRequestDto) => makeReservation(request),
    onSuccess: () => {
      setFormData({
        carType: "SEDAN",
        startDate: "",
        endDate: "",
        customer: initialCustomer,
      });
    },
  });

  const handleSubmit = (event: SubmitEvent<HTMLFormElement>) => {
    event.preventDefault();

    if (formData.endDate <= formData.startDate) {
      return;
    }

    const request: ReservationRequestDto = {
      carType: formData.carType as ReservationRequestDto["carType"],
      startDate: formData.startDate,
      endDate: formData.endDate,
      customer: formData.customer,
    };

    reservationMutation.mutate(request);
  };

  const updateField = (field: keyof typeof formData, value: string) => {
    setFormData((previous) => ({
      ...previous,
      [field]: value,
    }));
  };

  const updateCustomer = (
    field: keyof typeof initialCustomer,
    value: string,
  ) => {
    setFormData((previous) => ({
      ...previous,
      customer: {
        ...previous.customer,
        [field]: value,
      },
    }));
  };

  return (
    <main className="mx-auto w-full max-w-3xl px-4 py-10 sm:px-6">
      <div className="mb-8">
        <h1 className="text-3xl font-bold tracking-tight text-gray-900">
          Make a Reservation
        </h1>
        <p className="mt-2 text-gray-500">
          Fill in your details and choose your preferred rental dates.
        </p>
      </div>

      <form
        onSubmit={handleSubmit}
        className="space-y-8 rounded-2xl border border-gray-200 bg-white p-6 shadow-sm sm:p-8"
      >
        <VehicleSelection
          carType={formData.carType}
          onCarTypeChange={(value) => updateField("carType", value)}
        />

        <RentalPeriodFields
          startDate={formData.startDate}
          endDate={formData.endDate}
          onStartDateChange={(value) => updateField("startDate", value)}
          onEndDateChange={(value) => updateField("endDate", value)}
          minDate={today()}
        />

        <CustomerDetailsFields
          customer={formData.customer}
          onCustomerChange={updateCustomer}
        />

        {reservationMutation.isSuccess && (
          <div className="rounded-lg bg-green-50 p-4 text-sm text-green-700">
            Reservation created successfully!
          </div>
        )}

        {reservationMutation.isError && (
          <div className="rounded-lg bg-red-50 p-4 text-sm text-red-700">
            {reservationMutation.error
              ? reservationMutation.error.message
              : "Failed to create reservation."}
          </div>
        )}

        <button
          type="submit"
          disabled={
            reservationMutation.isPending ||
            !formData.startDate ||
            !formData.endDate ||
            formData.endDate <= formData.startDate
          }
          className="w-full rounded-lg hover:cursor-pointer bg-blue-600 px-6 py-3.5 text-sm font-semibold text-white transition hover:bg-blue-500 disabled:cursor-not-allowed disabled:opacity-50"
        >
          {reservationMutation.isPending
            ? "Creating reservation..."
            : "Create reservation"}
        </button>
      </form>
    </main>
  );
}
