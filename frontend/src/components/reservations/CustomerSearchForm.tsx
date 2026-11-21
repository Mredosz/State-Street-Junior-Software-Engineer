import { useState, type SubmitEvent } from "react";

interface CustomerSearchFormProps {
  onSearch: (phone: string) => void;
}

export default function CustomerSearchForm({
  onSearch,
}: CustomerSearchFormProps) {
  const [phone, setPhone] = useState("");

  const handleSubmit = (event: SubmitEvent<HTMLFormElement>) => {
    event.preventDefault();

    if (!phone.trim()) return;

    onSearch(phone.trim());
  };

  return (
    <form
      onSubmit={handleSubmit}
      className="mb-8 flex flex-col gap-4 rounded-xl border border-gray-200 bg-white p-5 shadow-sm"
    >
      <div className="flex-1">
        <label
          htmlFor="phoneNumber"
          className="mb-2 block text-sm font-medium text-gray-700"
        >
          Customer phone number
        </label>

        <input
          id="phoneNumber"
          type="tel"
          required
          value={phone}
          onChange={(event) => setPhone(event.target.value)}
          className="w-full rounded-lg border border-gray-300 px-4 py-3 text-sm outline-none focus:ring-2 focus:ring-blue-100"
        />
      </div>

      <button
        type="submit"
        disabled={!phone.trim()}
        className="rounded-lg bg-blue-600 px-6 py-3 hover:cursor-pointer text-sm font-semibold text-white transition hover:bg-blue-500 disabled:cursor-not-allowed disabled:opacity-50"
      >
        Search
      </button>
    </form>
  );
}
