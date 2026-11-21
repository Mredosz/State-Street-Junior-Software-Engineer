import { type SubmitEvent, useState } from "react";

interface DateRangeSearchFormProps {
  onSearch: (startDate: string, endDate: string) => void;
}

export default function DateRangeSearchForm({
  onSearch,
}: DateRangeSearchFormProps) {
  const [startDate, setStartDate] = useState("");
  const [endDate, setEndDate] = useState("");

  const handleSubmit = (event: SubmitEvent<HTMLFormElement>) => {
    event.preventDefault();

    if (!startDate || !endDate || endDate <= startDate) return;

    onSearch(startDate, endDate);
  };

  return (
    <form
      onSubmit={handleSubmit}
      className="mb-8 flex flex-col gap-4 rounded-xl border border-gray-200 bg-white p-5 shadow-sm"
    >
      <div className="flex-1">
        <label
          htmlFor="startDate"
          className="mb-2 block text-sm font-medium text-gray-700"
        >
          Start date
        </label>

        <input
          id="startDate"
          type="date"
          required
          value={startDate}
          onChange={(event) => setStartDate(event.target.value)}
          className="w-full rounded-lg border border-gray-300 px-4 py-3 text-sm outline-none focus:ring-2 focus:ring-blue-100"
        />
      </div>

      <div className="flex-1">
        <label
          htmlFor="endDate"
          className="mb-2 block text-sm font-medium text-gray-700"
        >
          End date
        </label>

        <input
          id="endDate"
          type="date"
          min={startDate}
          required
          value={endDate}
          onChange={(event) => setEndDate(event.target.value)}
          className="w-full rounded-lg border border-gray-300 px-4 py-3 text-sm outline-none focus:ring-2 focus:ring-blue-100"
        />
      </div>

      <button
        type="submit"
        disabled={!startDate || !endDate || endDate <= startDate}
        className="rounded-lg bg-blue-600 hover:cursor-pointer px-6 py-3 text-sm font-semibold text-white transition hover:bg-blue-500 disabled:cursor-not-allowed disabled:opacity-50"
      >
        Search
      </button>
    </form>
  );
}
