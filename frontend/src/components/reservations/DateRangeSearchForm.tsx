import { type SubmitEvent, useState } from "react";
import DateRangeFields from "./DateRangeFields.tsx";

interface DateRangeSearchFormProps {
  onSearch: (startDate: string, endDate: string) => void;
}

export default function DateRangeSearchForm({
  onSearch,
}: DateRangeSearchFormProps) {
  const [dateRange, setDateRange] = useState({
    startDate: "",
    endDate: "",
  });

  const handleSubmit = (event: SubmitEvent<HTMLFormElement>) => {
    event.preventDefault();

    const { startDate, endDate } = dateRange;

    if (!startDate || !endDate || endDate <= startDate) return;

    onSearch(startDate, endDate);
  };

  const updateDate = (field: keyof typeof dateRange, value: string) => {
    setDateRange((previous) => ({
      ...previous,
      [field]: value,
    }));
  };

  return (
    <form
      onSubmit={handleSubmit}
      className="mb-8 flex flex-col gap-4 rounded-xl border border-gray-200 bg-white p-5 shadow-sm"
    >
      <DateRangeFields
        startDate={dateRange.startDate}
        endDate={dateRange.endDate}
        onStartDateChange={(value) => updateDate("startDate", value)}
        onEndDateChange={(value) => updateDate("endDate", value)}
      />

      <button
        type="submit"
        disabled={
          !dateRange.startDate ||
          !dateRange.endDate ||
          dateRange.endDate <= dateRange.startDate
        }
        className="rounded-lg bg-blue-600 px-6 py-3 text-sm font-semibold text-white transition hover:bg-blue-500 disabled:cursor-not-allowed disabled:opacity-50"
      >
        Search
      </button>
    </form>
  );
}
