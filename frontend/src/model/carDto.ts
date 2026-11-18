import type {CarType} from "./carType.ts";

export interface CarDto {
    id: number;
    make: string;
    model: string;
    carType: CarType;
    dailyRate: number;
}