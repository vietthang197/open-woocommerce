package com.auroraarcinteractive.openwoocommerce.inventory.repository;

import com.auroraarcinteractive.openwoocommerce.inventory.domain.InventoryStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventoryStockRepository extends JpaRepository<InventoryStock, Long> {

    Optional<InventoryStock> findByProductId(Long productId);

    @Modifying
    @Query("UPDATE InventoryStock s SET s.quantity = s.quantity - :qty, s.updatedAt = CURRENT_TIMESTAMP WHERE s.productId = :productId AND s.quantity >= :qty")
    int decreaseStock(@Param("productId") Long productId, @Param("qty") Integer qty);

    @Modifying
    @Query("UPDATE InventoryStock s SET s.quantity = s.quantity + :qty, s.updatedAt = CURRENT_TIMESTAMP WHERE s.productId = :productId")
    int increaseStock(@Param("productId") Long productId, @Param("qty") Integer qty);
}





