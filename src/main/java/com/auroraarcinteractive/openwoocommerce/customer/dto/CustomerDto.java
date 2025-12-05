package com.auroraarcinteractive.openwoocommerce.customer.dto;

import java.time.LocalDateTime;
import java.util.List;

public record CustomerDto(
    Long id,
    String email,
    String firstName,
    String lastName,
    String phone,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    List<AddressDto> addresses
) {
    public record AddressDto(
        Long id,
        String addressType,
        String line1,
        String line2,
        String city,
        String state,
        String country,
        String postalCode
    ) {}
}





