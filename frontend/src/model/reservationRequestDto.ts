import type { CustomerDto } from "./customerDto.ts";
import type { CarType } from "./carType.ts";

export interface ReservationRequestDto {
  carType: CarType;
  customer: CustomerDto;
  startDate: string;
  endDate: string;
  totalCost: number;
}
