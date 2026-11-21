interface QueryStateProps {
  isLoading: boolean;
  isError: boolean;
  loadingMessage: string;
  errorMessage: string;
}

export default function QueryState({
  isLoading,
  isError,
  loadingMessage,
  errorMessage,
}: QueryStateProps) {
  if (isLoading) {
    return (
      <div className="flex min-h-64 items-center justify-center">
        <p className="text-gray-500">{loadingMessage}</p>
      </div>
    );
  }

  if (isError) {
    return (
      <div className="flex min-h-64 items-center justify-center">
        <p className="text-red-600">{errorMessage}</p>
      </div>
    );
  }

  return null;
}
