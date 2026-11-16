package pl.mateusz.redosz.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.mateusz.redosz.backend.model.dto.CustomerDto;
import pl.mateusz.redosz.backend.model.entity.Customer;
import pl.mateusz.redosz.backend.repository.CustomerRepository;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {
    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    private CustomerDto customerDto;
    private Customer existingCustomer;

    @BeforeEach
    void setUp() {
        customerDto = new CustomerDto(
                "Jan",
                "Kowalski",
                "jan@example.com",
                "500100200",
                LocalDate.of(2002,10,12)
        );

        existingCustomer = new Customer();
        existingCustomer.setName("Jan");
        existingCustomer.setSurname("Kowalski");
        existingCustomer.setEmail("jan@example.com");
        existingCustomer.setPhoneNumber("500100200");
        existingCustomer.setBirthday(LocalDate.of(2002,10,12));
    }

    @Test
    void shouldReturnExistingCustomerWhenCustomerAlreadyExists() {
        when(customerRepository.findByEmail(customerDto.email()))
                .thenReturn(Optional.of(existingCustomer));

        var result = customerService.findOrCreate(customerDto);

        assertSame(existingCustomer, result);
        verify(customerRepository, never()).save(any(Customer.class));
    }

    @Test
    void shouldCreateNewCustomerWhenCustomerDoesNotExist() {
        when(customerRepository.findByEmail(customerDto.email()))
                .thenReturn(Optional.empty());
        when(customerRepository.save(any(Customer.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        var result = customerService.findOrCreate(customerDto);

        assertNotNull(result);
        assertEquals(customerDto.email(), result.getEmail());

        verify(customerRepository, times(1)).save(result);
    }
}
