import { getAllCars } from "../http/car.ts";
import { useQuery } from "@tanstack/react-query";
import CarCard from "../components/cars/CarCard.tsx";
import QueryState from "../components/common/QueryState.tsx";

export default function CarsPage() {
  const { data, isLoading, isError } = useQuery({
    queryKey: ["cars"],
    queryFn: getAllCars,
  });

  if (isLoading || isError) {
    return (
      <QueryState
        isLoading={isLoading}
        isError={isError}
        loadingMessage="Loading cars..."
        errorMessage="Failed to load cars."
      />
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
