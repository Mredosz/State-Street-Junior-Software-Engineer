import type { CarType } from "./carType.ts";

export interface CarDto {
  id: number;
  make: string;
  img: string;
  model: string;
  carType: CarType;
  dailyRate: number;
}
