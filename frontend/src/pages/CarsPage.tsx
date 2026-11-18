import { getAllCars } from "../http/car.ts";
import { useQuery } from "@tanstack/react-query";

export default function CarsPage() {
  const { data } = useQuery({
    queryKey: ["cars"],
    queryFn: getAllCars,
  });

  console.log(data);

  return;
}
