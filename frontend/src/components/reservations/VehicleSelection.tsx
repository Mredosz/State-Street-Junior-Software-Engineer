interface VehicleSelectionProps {
  carType: string;
  onCarTypeChange: (value: string) => void;
}

export default function VehicleSelection({
  carType,
  onCarTypeChange,
}: VehicleSelectionProps) {
  return (
    <section>
      <h2 className="mb-4 text-lg font-semibold text-gray-900">
        Vehicle selection
      </h2>

      <label
        htmlFor="carType"
        className="mb-2 block text-sm font-medium text-gray-700"
      >
        Car type
      </label>

      <select
        id="carType"
        value={carType}
        onChange={(event) => onCarTypeChange(event.target.value)}
        className="w-full rounded-lg border border-gray-300 bg-white px-4 py-3 text-sm outline-none transition focus:ring-2 focus:ring-blue-100"
      >
        <option value="SEDAN">Sedan</option>
        <option value="SUV">SUV</option>
        <option value="VAN">Van</option>
      </select>
    </section>
  );
}
