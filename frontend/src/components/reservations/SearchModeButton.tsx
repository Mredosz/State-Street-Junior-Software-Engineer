interface SearchModeButtonProps {
  onClick: () => void;
  isActive: boolean;
  text: string;
}

export default function SearchModeButton({
  onClick,
  isActive,
  text,
}: SearchModeButtonProps) {
  return (
    <button
      type="button"
      onClick={onClick}
      className={`rounded-lg px-4 py-2.5 text-sm font-medium cursor-pointer transition ${
        isActive
          ? "bg-blue-600 text-white"
          : "border border-gray-200 bg-white text-gray-600 hover:bg-gray-50"
      }`}
    >
      {text}
    </button>
  );
}
