import type { CarDto } from "./carDto.ts";
import type { CustomerDto } from "./customerDto.ts";

export interface ReservationResponseDto {
  id: number;
  carDto: CarDto;
  customer: CustomerDto;
  startDate: string;
  endDate: string;
  totalCost: number;
}
