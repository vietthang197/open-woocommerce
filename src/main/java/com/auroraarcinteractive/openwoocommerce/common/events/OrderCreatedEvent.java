package com.auroraarcinteractive.openwoocommerce.common.events;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Event được publish khi một Order được tạo mới.
 *
 * @author Open WooCommerce Team
 */
public record OrderCreatedEvent(
    Long orderId,
    Long customerId,
    String orderStatus,
    BigDecimal total,
    LocalDateTime createdAt,
    List<OrderItemDto> orderItems
) {
    public record OrderItemDto(
        Long productId,
        String productName,
        Integer quantity,
        BigDecimal price
    ) {}
}




