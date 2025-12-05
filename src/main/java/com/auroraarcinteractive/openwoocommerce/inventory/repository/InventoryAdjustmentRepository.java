package com.auroraarcinteractive.openwoocommerce.inventory.repository;

import com.auroraarcinteractive.openwoocommerce.inventory.domain.InventoryAdjustment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryAdjustmentRepository extends JpaRepository<InventoryAdjustment, Long> {
}





