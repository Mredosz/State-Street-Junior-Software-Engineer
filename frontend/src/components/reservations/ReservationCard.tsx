import type { ReservationResponseDto } from "../../model/reservationResponseDto";

interface ReservationCardProps {
  reservation: ReservationResponseDto;
}

export default function ReservationCard({ reservation }: ReservationCardProps) {
  return (
    <div className="rounded-xl border border-gray-200 bg-white p-5 shadow-sm transition hover:shadow-md">
      <div className="flex justify-between gap-4">
        <div className="space-y-3">
          <div className="flex items-center gap-3">
            <span className="rounded-lg bg-blue-50 px-3 py-1 text-sm font-semibold text-blue-700">
              #{reservation.id}
            </span>
            <span className="text-sm text-gray-500">Reservation</span>
          </div>

          <div>
            <p className="font-semibold text-gray-900">
              {reservation.carDto.make} {reservation.carDto.model}
            </p>
            <p className="text-sm text-gray-500">
              {reservation.carDto.carType}
            </p>
          </div>

          <div>
            <p className="text-sm font-medium text-gray-900">
              {reservation.customer.name} {reservation.customer.surname}
            </p>
            <p className="text-sm text-gray-500">
              {reservation.customer.phoneNumber}
            </p>
          </div>
        </div>

        <div className="flex flex-col gap-3 border-l border-gray-100 pl-6">
          <div>
            <p className="text-xs font-medium uppercase tracking-wide text-gray-400">
              Rental period
            </p>
            <p className="mt-1 text-sm text-gray-700">
              {reservation.startDate} – {reservation.endDate}
            </p>
          </div>

          <div>
            <p className="text-xs font-medium uppercase tracking-wide text-gray-400">
              Total cost
            </p>
            <p className="mt-1 text-xl font-bold text-gray-900">
              {Number(reservation.totalCost).toFixed(2)} zł
            </p>
          </div>
        </div>
      </div>
    </div>
  );
}
