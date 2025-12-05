package com.auroraarcinteractive.openwoocommerce.inventory.listener;

import com.auroraarcinteractive.openwoocommerce.common.events.OrderCompletedEvent;
import com.auroraarcinteractive.openwoocommerce.common.events.OrderRefundedEvent;
import com.auroraarcinteractive.openwoocommerce.common.events.ProductCreatedEvent;
import com.auroraarcinteractive.openwoocommerce.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryEventListener {

    private final InventoryService inventoryService;

    @ApplicationModuleListener
    @Transactional
    public void onProductCreated(ProductCreatedEvent event) {
        inventoryService.initializeStock(event.productId());
        log.info("Stock initialized for product {}", event.productId());
    }

    @ApplicationModuleListener
    @Transactional
    public void onOrderCompleted(OrderCompletedEvent event) {
        event.orderItems().forEach(item ->
            inventoryService.decrease(item.productId(), item.quantity(), "ORDER_COMPLETED")
        );
        log.info("Stock decreased for order {}", event.orderId());
    }

    @ApplicationModuleListener
    @Transactional
    public void onOrderRefunded(OrderRefundedEvent event) {
        event.orderItems().forEach(item ->
            inventoryService.increase(item.productId(), item.quantity(), "ORDER_REFUNDED")
        );
        log.info("Stock restored for refunded order {}", event.orderId());
    }
}





