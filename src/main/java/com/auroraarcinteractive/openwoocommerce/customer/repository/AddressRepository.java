package com.auroraarcinteractive.openwoocommerce.customer.repository;

import com.auroraarcinteractive.openwoocommerce.customer.domain.Address;
import com.auroraarcinteractive.openwoocommerce.customer.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByCustomer(Customer customer);
}





