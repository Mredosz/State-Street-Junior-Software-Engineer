package pl.mateusz.redosz.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.mateusz.redosz.backend.model.dto.CustomerDto;
import pl.mateusz.redosz.backend.model.entity.Customer;
import pl.mateusz.redosz.backend.model.mapper.CustomerMapper;
import pl.mateusz.redosz.backend.repository.CustomerRepository;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    public Customer findOrCreate(CustomerDto customerDto){
        var customerFromRequest = CustomerMapper.toEntity(customerDto);

        return customerRepository
                .findByEmail(customerDto.email())
                .filter(customerFromDb -> customerFromDb.equals(customerFromRequest))
                .orElseGet(() -> customerRepository.save(customerFromRequest));
    }
}
