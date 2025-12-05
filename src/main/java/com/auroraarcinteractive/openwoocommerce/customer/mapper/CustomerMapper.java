package com.auroraarcinteractive.openwoocommerce.customer.mapper;

import com.auroraarcinteractive.openwoocommerce.customer.domain.Address;
import com.auroraarcinteractive.openwoocommerce.customer.domain.Customer;
import com.auroraarcinteractive.openwoocommerce.customer.dto.CustomerCreateRequest;
import com.auroraarcinteractive.openwoocommerce.customer.dto.CustomerDto;
import com.auroraarcinteractive.openwoocommerce.customer.dto.CustomerUpdateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CustomerMapper {

    CustomerDto toDto(Customer customer);

    List<CustomerDto> toDtoList(List<Customer> customers);

    default Customer toEntity(CustomerCreateRequest request) {
        if (request == null) return null;
        return Customer.builder()
            .email(request.email())
            .firstName(request.firstName())
            .lastName(request.lastName())
            .phone(request.phone())
            .build();
    }

    void updateEntity(CustomerUpdateRequest request, @MappingTarget Customer customer);

    default CustomerDto.AddressDto toDto(Address address) {
        if (address == null) return null;
        return new CustomerDto.AddressDto(
            address.getId(),
            address.getAddressType(),
            address.getLine1(),
            address.getLine2(),
            address.getCity(),
            address.getState(),
            address.getCountry(),
            address.getPostalCode()
        );
    }
}





