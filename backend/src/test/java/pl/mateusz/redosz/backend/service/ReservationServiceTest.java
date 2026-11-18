package pl.mateusz.redosz.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.mateusz.redosz.backend.exception.CustomerUnderageException;
import pl.mateusz.redosz.backend.exception.InvalidReservationDateException;
import pl.mateusz.redosz.backend.exception.NoAvailableCarException;
import pl.mateusz.redosz.backend.model.dto.CustomerDto;
import pl.mateusz.redosz.backend.model.dto.ReservationRequestDto;
import pl.mateusz.redosz.backend.model.entity.Car;
import pl.mateusz.redosz.backend.model.entity.Customer;
import pl.mateusz.redosz.backend.model.entity.Reservation;
import pl.mateusz.redosz.backend.model.type.CarType;
import pl.mateusz.redosz.backend.repository.CarRepository;
import pl.mateusz.redosz.backend.repository.ReservationRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private CarRepository carRepository;

    @Mock
    private CustomerService customerService;

    @InjectMocks
    private ReservationService reservationService;

    private CustomerDto customerDto;
    private Customer customer;

    private Car car;
    private ReservationRequestDto reservationRequestDto;
    private final List<Reservation> reservations = new ArrayList<>();

    @BeforeEach
    void setUp() {
        // Customer
        customerDto = new CustomerDto(
                "Jan",
                "Kowalski",
                "jan@example.com",
                "500100200",
                LocalDate.of(2002, 10, 12)
        );

        customer = new Customer();
        customer.setId(1L);
        customer.setName("Jan");
        customer.setSurname("Kowalski");
        customer.setEmail("jan@example.com");
        customer.setPhoneNumber("500100200");
        customer.setBirthday(LocalDate.of(2002, 10, 12));

        // Car
        car = new Car();
        car.setId(1L);
        car.setMake("Toyota");
        car.setModel("Corolla");
        car.setType(CarType.SEDAN);
        car.setDailyRate(new BigDecimal("150.00"));
        car.setYear(2022);
        car.setMileage(30000);
        car.setPlate("GD12345");

        // Reservation request
        reservationRequestDto = new ReservationRequestDto(
                CarType.SEDAN,
                customerDto,
                LocalDate.now().plusDays(1),
                LocalDate.now().plusDays(4),
                car.getDailyRate().multiply(BigDecimal.valueOf(3))
        );

        Reservation reservation = new Reservation();
        reservation.setCar(car);
        reservation.setCustomer(customer);
        reservation.setStartDate(LocalDate.now().plusDays(1));
        reservation.setEndDate(LocalDate.now().plusDays(4));
        reservation.setTotalCost(car.getDailyRate().multiply(BigDecimal.valueOf(3)));

        reservations.add(reservation);
    }

    // makeReservation()

    @Test
    void shouldCreateReservationWhenAllDataIsValid() {
        when(carRepository.findAllByType(CarType.SEDAN)).thenReturn(List.of(car));

        when(reservationRepository
                .existsByCarIdAndStartDateLessThanAndEndDateGreaterThan(
                        car.getId(),
                        reservationRequestDto.endDate(),
                        reservationRequestDto.startDate()))
                .thenReturn(false);

        when(customerService.findOrCreate(customerDto)).thenReturn(customer);

        when(reservationRepository.save(any(Reservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        reservationService.makeReservation(reservationRequestDto);

        verify(reservationRepository, times(1)).save(any(Reservation.class));
    }

    @Test
    void shouldAssignAvailableCarOfRequestedType() {
        when(carRepository.findAllByType(CarType.SEDAN))
                .thenReturn(List.of(car));

        when(reservationRepository
                .existsByCarIdAndStartDateLessThanAndEndDateGreaterThan(
                        car.getId(),
                        reservationRequestDto.endDate(),
                        reservationRequestDto.startDate()))
                .thenReturn(false);

        when(customerService.findOrCreate(customerDto))
                .thenReturn(customer);

        when(reservationRepository.save(any(Reservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        reservationService.makeReservation(reservationRequestDto);

        var captor = ArgumentCaptor.forClass(Reservation.class);
        verify(reservationRepository).save(captor.capture());

        assertEquals(car, captor.getValue().getCar());
    }

    @Test
    void shouldCalculateTotalReservationCost() {
        when(carRepository.findAllByType(CarType.SEDAN))
                .thenReturn(List.of(car));

        when(reservationRepository
                .existsByCarIdAndStartDateLessThanAndEndDateGreaterThan(
                        car.getId(),
                        reservationRequestDto.endDate(),
                        reservationRequestDto.startDate()))
                .thenReturn(false);

        when(customerService.findOrCreate(customerDto))
                .thenReturn(customer);

        when(reservationRepository.save(any(Reservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        reservationService.makeReservation(reservationRequestDto);

        ArgumentCaptor<Reservation> captor = ArgumentCaptor.forClass(Reservation.class);
        verify(reservationRepository).save(captor.capture());

        assertEquals(
                new BigDecimal("450.00"),
                captor.getValue().getTotalCost()
        );
    }

    @Test
    void shouldThrowExceptionWhenCustomerIsUnderage() {
        var underageCustomer = new CustomerDto(
                "Jan",
                "Kowalski",
                "jan@example.com",
                "500100200",
                LocalDate.now().minusYears(17)
        );

        var request = new ReservationRequestDto(
                CarType.SEDAN,
                underageCustomer,
                LocalDate.now().plusDays(1),
                LocalDate.now().plusDays(4),
                new BigDecimal("450.00")
        );

        assertThrows(
                CustomerUnderageException.class,
                () -> reservationService.makeReservation(request)
        );

        verify(reservationRepository, never()).save(any(Reservation.class));
    }

    @Test
    void shouldThrowExceptionWhenStartDateIsInPast() {
        var request = new ReservationRequestDto(
                CarType.SEDAN,
                customerDto,
                LocalDate.now().minusDays(2),
                LocalDate.now().plusDays(2),
                new BigDecimal("600.00")
        );

        assertThrows(
                InvalidReservationDateException.class,
                () -> reservationService.makeReservation(request)
        );

        verify(reservationRepository, never()).save(any(Reservation.class));
    }

    @Test
    void shouldThrowExceptionWhenEndDateIsBeforeStartDate() {
        var request = new ReservationRequestDto(
                CarType.SEDAN,
                customerDto,
                LocalDate.now().plusDays(4),
                LocalDate.now().plusDays(2),
                new BigDecimal("300.00")
        );

        assertThrows(
                InvalidReservationDateException.class,
                () -> reservationService.makeReservation(request)
        );

        verify(reservationRepository, never()).save(any(Reservation.class));
    }

    @Test
    void shouldThrowExceptionWhenEndDateEqualsStartDate() {
        var date = LocalDate.now().plusDays(2);

        var request = new ReservationRequestDto(
                CarType.SEDAN,
                customerDto,
                date,
                date,
                new BigDecimal("0.00")
        );

        assertThrows(
                InvalidReservationDateException.class,
                () -> reservationService.makeReservation(request)
        );

        verify(reservationRepository, never()).save(any(Reservation.class));
    }

    @Test
    void shouldThrowExceptionWhenNoCarsOfRequestedTypeExist() {
        when(carRepository.findAllByType(CarType.SEDAN))
                .thenReturn(List.of());

        assertThrows(
                NoAvailableCarException.class,
                () -> reservationService.makeReservation(reservationRequestDto)
        );

        verify(reservationRepository, never()).save(any(Reservation.class));
    }

    @Test
    void shouldThrowExceptionWhenNoCarsAreAvailable() {
        when(carRepository.findAllByType(CarType.SEDAN))
                .thenReturn(List.of(car));

        when(reservationRepository
                .existsByCarIdAndStartDateLessThanAndEndDateGreaterThan(
                        car.getId(),
                        reservationRequestDto.endDate(),
                        reservationRequestDto.startDate()))
                .thenReturn(true);

        assertThrows(
                NoAvailableCarException.class,
                () -> reservationService.makeReservation(reservationRequestDto)
        );

        verify(reservationRepository, never()).save(any(Reservation.class));
    }

    // getReservationsByCustomer()

    @Test
    void shouldReturnReservationsForCustomer() {
        when(reservationRepository.findAllByCustomerPhoneNumber(customer.getPhoneNumber()))
                .thenReturn(reservations);

        var result = reservationService.getAllReservationsByCustomer(customer.getPhoneNumber());

        verify(reservationRepository).findAllByCustomerPhoneNumber(customer.getPhoneNumber());

        assertEquals(reservations.size(), result.size());
    }

    @Test
    void shouldReturnEmptyListWhenCustomerHasNoReservations() {
        when(reservationRepository.findAllByCustomerPhoneNumber(customer.getPhoneNumber()))
                .thenReturn(List.of());

        var result = reservationService.getAllReservationsByCustomer(customer.getPhoneNumber());

        assertTrue(result.isEmpty());
    }

    // getReservationsByDateRange()

    @Test
    void shouldReturnReservationsWithinDateRange() {
        when(reservationRepository
                .findAllByStartDateLessThanAndEndDateGreaterThan(
                        LocalDate.now().plusDays(4),
                        LocalDate.now().plusDays(1)))
                .thenReturn(reservations);

        var result = reservationService.getAllReservationsByDateRange(
                LocalDate.now().plusDays(4),
                LocalDate.now().plusDays(1));

        verify(reservationRepository).findAllByStartDateLessThanAndEndDateGreaterThan(
                LocalDate.now().plusDays(4),
                LocalDate.now().plusDays(1)
        );
        assertEquals(reservations.size(), result.size());
    }

    @Test
    void shouldReturnEmptyListWhenNoReservationsExistInDateRange() {
        when(reservationRepository.findAllByStartDateLessThanAndEndDateGreaterThan(LocalDate.now().plusDays(7),
                LocalDate.now().plusDays(5))).thenReturn(List.of());

        var result = reservationService.getAllReservationsByDateRange(LocalDate.now().plusDays(7),
                LocalDate.now().plusDays(5));

        assertTrue(result.isEmpty());
    }

    // getAllReservations()

    @Test
    void shouldReturnAllReservations() {
        when(reservationRepository.findAll()).thenReturn(reservations);

        var result = reservationService.getAllReservations();

        assertEquals(reservations.size(), result.size());
    }

    @Test
    void shouldReturnEmptyListWhenNoReservationsExist() {
        when(reservationRepository.findAll()).thenReturn(List.of());

        var result = reservationService.getAllReservations();

        assertTrue(result.isEmpty());
    }
}

