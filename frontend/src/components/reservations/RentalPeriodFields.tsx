import DateRangeFields from "./DateRangeFields.tsx";

interface RentalPeriodFieldsProps {
  startDate: string;
  endDate: string;
  onStartDateChange: (value: string) => void;
  onEndDateChange: (value: string) => void;
  minDate: string;
}

export default function RentalPeriodFields({
  startDate,
  endDate,
  onStartDateChange,
  onEndDateChange,
  minDate,
}: RentalPeriodFieldsProps) {
  const invalidDateRange = startDate && endDate && endDate <= startDate;

  return (
    <section>
      <h2 className="mb-4 text-lg font-semibold text-gray-900">
        Rental period
      </h2>

      <DateRangeFields
        startDate={startDate}
        endDate={endDate}
        onStartDateChange={onStartDateChange}
        onEndDateChange={onEndDateChange}
        minDate={minDate}
      />

      {invalidDateRange && (
        <p className="mt-2 text-sm text-red-600">
          End date must be later than start date.
        </p>
      )}
    </section>
  );
}
