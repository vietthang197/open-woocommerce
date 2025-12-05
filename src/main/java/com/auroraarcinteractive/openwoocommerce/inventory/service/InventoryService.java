package com.auroraarcinteractive.openwoocommerce.inventory.service;

import com.auroraarcinteractive.openwoocommerce.inventory.domain.InventoryAdjustment;
import com.auroraarcinteractive.openwoocommerce.inventory.domain.InventoryStock;
import com.auroraarcinteractive.openwoocommerce.inventory.repository.InventoryAdjustmentRepository;
import com.auroraarcinteractive.openwoocommerce.inventory.repository.InventoryStockRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryStockRepository stockRepository;
    private final InventoryAdjustmentRepository adjustmentRepository;

    @Transactional
    public void initializeStock(Long productId) {
        stockRepository.findByProductId(productId).orElseGet(() -> {
            InventoryStock stock = InventoryStock.builder()
                .productId(productId)
                .quantity(0)
                .lowStockThreshold(5)
                .updatedAt(LocalDateTime.now())
                .build();
            return stockRepository.save(stock);
        });
        log.info("Initialized stock for product {}", productId);
    }

    @Transactional
    public void decrease(Long productId, int quantity, String reason) {
        int updated = stockRepository.decreaseStock(productId, quantity);
        if (updated == 0) {
            throw new IllegalStateException("Insufficient stock for product: " + productId);
        }
        recordAdjustment(productId, -quantity, reason);
    }

    @Transactional
    public void increase(Long productId, int quantity, String reason) {
        stockRepository.increaseStock(productId, quantity);
        recordAdjustment(productId, quantity, reason);
    }

    private void recordAdjustment(Long productId, int delta, String reason) {
        InventoryAdjustment adj = InventoryAdjustment.builder()
            .productId(productId)
            .delta(delta)
            .reason(reason)
            .createdAt(LocalDateTime.now())
            .build();
        adjustmentRepository.save(adj);
    }
}





