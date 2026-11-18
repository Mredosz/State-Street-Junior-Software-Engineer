import { apiRequest } from "./api.ts";
import type { ReservationRequestDto } from "../model/reservationRequestDto.ts";
import type { ReservationResponseDto } from "../model/reservationResponseDto.ts";

export function makeReservation(
  reservationRequestDto: ReservationRequestDto,
): Promise<void> {
  return apiRequest("POST", "/reservations", reservationRequestDto);
}

export function getAllReservations(): Promise<ReservationResponseDto[]> {
  return apiRequest("GET", "/reservations");
}

export function getReservationsByCustomer(
  phone: string,
): Promise<ReservationResponseDto[]> {
  return apiRequest("GET", `/reservations/customer/${phone}`);
}

export function getReservationsByDateRange(
  startDate: string,
  endDate: string,
): Promise<ReservationResponseDto[]> {
  return apiRequest(
    "GET",
    `/reservations/date-range?start=${startDate}&end="${endDate}`,
  );
}
