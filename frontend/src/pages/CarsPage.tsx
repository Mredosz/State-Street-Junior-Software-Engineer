import { getAllCars } from "../http/car.ts";
import { useQuery } from "@tanstack/react-query";
import type { CarDto } from "../model/carDto.ts";

const BASE_URL = import.meta.env.VITE_BACKEND_BASE_URL;

export default function CarsPage() {
  const { data, isLoading, isError } = useQuery({
    queryKey: ["cars"],
    queryFn: getAllCars,
  });

  if (isLoading) {
    return (
      <div className="flex min-h-64 items-center justify-center">
        <p className="text-gray-500">Loading cars...</p>
      </div>
    );
  }

  if (isError) {
    return (
      <div className="flex min-h-64 items-center justify-center">
        <p className="text-red-600">Failed to load cars.</p>
      </div>
    );
  }

  return (
    <main className="mx-auto w-full max-w-7xl px-4 py-8">
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-gray-900">Our Cars</h1>
        <p className="mt-2 text-gray-500">
          Browse our available vehicles and find the perfect car for your trip.
        </p>
      </div>

      {!data || data.length === 0 ? (
        <div className="flex min-h-64 items-center justify-center rounded-xl border border-dashed border-gray-300">
          <p className="text-gray-500">No cars found.</p>
        </div>
      ) : (
        <div className="flex flex-wrap gap-6">
          {data.map((car) => (
            <div key={car.id}>
              <CarCard car={car} />
            </div>
          ))}
        </div>
      )}
    </main>
  );
}

function CarCard({ car }: { car: CarDto }) {
  return (
    <article className="flex flex-col overflow-hidden w-96 rounded-xl border border-gray-200 bg-white shadow-sm transition hover:-translate-y-1 hover:shadow-lg">
      <div className="aspect-16/10 w-full overflow-hidden bg-gray-100">
        {car.img ? (
          <img
            src={BASE_URL + car.img}
            alt={`${car.make} ${car.model}`}
            className="h-full w-full object-cover"
          />
        ) : (
          <div className="flex h-full items-center justify-center text-gray-400">
            <span className="text-sm">No image available</span>
          </div>
        )}
      </div>

      <div className="flex flex-1 flex-col p-5">
        <div className="mb-3 flex items-start justify-between gap-3">
          <div>
            <h2 className="text-lg font-semibold text-gray-900">
              {car.make} {car.model}
            </h2>
            <p className="mt-1 text-sm text-gray-500">{car.carType}</p>
          </div>

          <span className="rounded-full bg-blue-50 px-3 py-1 text-xs font-medium text-blue-700">
            Available
          </span>
        </div>

        <div className="mt-auto flex items-end justify-between border-t border-gray-100 pt-4">
          <div>
            <p className="text-xs text-gray-500">Daily rate</p>
            <p className="text-xl font-bold text-gray-900">
              {car.dailyRate.toFixed(2)} zł
              <span className="ml-1 text-sm font-normal text-gray-500">
                / day
              </span>
            </p>
          </div>
        </div>
      </div>
    </article>
  );
}
