package pl.mateusz.redosz.backend.model.mapper;

import pl.mateusz.redosz.backend.model.dto.CustomerDto;
import pl.mateusz.redosz.backend.model.entity.Customer;

import static pl.mateusz.redosz.backend.util.PhoneNumberUtils.getPhoneSuffix;

public class CustomerMapper {
    private CustomerMapper() {
        /* This utility class should not be instantiated */
    }

    public static CustomerDto toDto(Customer customer) {
        return CustomerDto.builder()
                .name(customer.getName())
                .surname(customer.getSurname())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .birthday(customer.getBirthday())
                .build();
    }

    public static Customer toEntity(CustomerDto customerDto){
        return Customer.builder()
                .name(customerDto.name())
                .surname(customerDto.surname())
                .email(customerDto.email())
                .phoneNumber(getPhoneSuffix(customerDto.phoneNumber()))
                .birthday(customerDto.birthday())
                .build();
    }
}
