package com.auroraarcinteractive.openwoocommerce.customer.service;

import com.auroraarcinteractive.openwoocommerce.common.exceptions.ResourceNotFoundException;
import com.auroraarcinteractive.openwoocommerce.customer.domain.Customer;
import com.auroraarcinteractive.openwoocommerce.customer.dto.CustomerCreateRequest;
import com.auroraarcinteractive.openwoocommerce.customer.dto.CustomerDto;
import com.auroraarcinteractive.openwoocommerce.customer.dto.CustomerUpdateRequest;
import com.auroraarcinteractive.openwoocommerce.customer.mapper.CustomerMapper;
import com.auroraarcinteractive.openwoocommerce.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public Page<CustomerDto> findAll(String keyword, Pageable pageable) {
        return customerRepository.search(keyword, pageable).map(customerMapper::toDto);
    }

    public CustomerDto findById(Long id) {
        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        return customerMapper.toDto(customer);
    }

    @Transactional
    public CustomerDto create(CustomerCreateRequest request) {
        Customer customer = customerMapper.toEntity(request);
        Customer saved = customerRepository.save(customer);
        log.info("Customer created: id={}, email={}", saved.getId(), saved.getEmail());
        return customerMapper.toDto(saved);
    }

    @Transactional
    public CustomerDto update(Long id, CustomerUpdateRequest request) {
        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
        customerMapper.updateEntity(request, customer);
        Customer saved = customerRepository.save(customer);
        log.info("Customer updated: id={}, email={}", saved.getId(), saved.getEmail());
        return customerMapper.toDto(saved);
    }
}





