package com.auroraarcinteractive.openwoocommerce.order.repository;

import com.auroraarcinteractive.openwoocommerce.order.domain.Refund;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RefundRepository extends JpaRepository<Refund, Long> {
}





