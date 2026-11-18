import { QueryClientProvider, QueryClient } from "@tanstack/react-query";
import CarsPage from "./pages/CarsPage.tsx";

const queryClient = new QueryClient();

function App() {
  return (
    <QueryClientProvider client={queryClient}>
      <CarsPage />
    </QueryClientProvider>
  );
}

export default App;
