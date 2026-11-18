import { apiRequest } from "./api.ts";
import type { CarDto } from "../model/carDto.ts";

export function getAllCars(): Promise<CarDto[]> {
  return apiRequest("GET", "/cars");
}
