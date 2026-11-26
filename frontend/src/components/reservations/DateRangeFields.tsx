interface DateRangeFieldsProps {
  startDate: string;
  endDate: string;
  onStartDateChange: (value: string) => void;
  onEndDateChange: (value: string) => void;
  minDate?: string;
}

export default function DateRangeFields({
  startDate,
  endDate,
  onStartDateChange,
  onEndDateChange,
  minDate,
}: DateRangeFieldsProps) {
  return (
    <div className="grid gap-5 grid-cols-2">
      <div>
        <label
          htmlFor="startDate"
          className="mb-2 block text-sm font-medium text-gray-700"
        >
          Start date
        </label>

        <input
          id="startDate"
          type="date"
          min={minDate}
          required
          value={startDate}
          onChange={(event) => onStartDateChange(event.target.value)}
          className="w-full rounded-lg border border-gray-300 px-4 py-3 text-sm outline-none focus:ring-2 focus:ring-blue-100"
        />
      </div>

      <div>
        <label
          htmlFor="endDate"
          className="mb-2 block text-sm font-medium text-gray-700"
        >
          End date
        </label>

        <input
          id="endDate"
          type="date"
          min={startDate || minDate}
          required
          value={endDate}
          onChange={(event) => onEndDateChange(event.target.value)}
          className="w-full rounded-lg border border-gray-300 px-4 py-3 text-sm outline-none focus:ring-2 focus:ring-blue-100"
        />
      </div>
    </div>
  );
}
