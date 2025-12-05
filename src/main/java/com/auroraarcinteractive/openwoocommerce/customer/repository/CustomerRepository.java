package com.auroraarcinteractive.openwoocommerce.customer.repository;

import com.auroraarcinteractive.openwoocommerce.customer.domain.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);

    @Query("SELECT c FROM Customer c WHERE (:keyword IS NULL OR :keyword = '' OR c.email LIKE %:keyword% OR c.firstName LIKE %:keyword% OR c.lastName LIKE %:keyword%)")
    Page<Customer> search(@Param("keyword") String keyword, Pageable pageable);
}





