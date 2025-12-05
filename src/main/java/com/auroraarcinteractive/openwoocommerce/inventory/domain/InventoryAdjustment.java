package com.auroraarcinteractive.openwoocommerce.inventory.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_adjustments", schema = "inventory")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryAdjustment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(nullable = false)
    private Integer delta;

    @Column(length = 100)
    private String reason; // ORDER_COMPLETED, ORDER_REFUNDED, MANUAL

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}





