package com.auroraarcinteractive.openwoocommerce.common.events;

import java.math.BigDecimal;
import java.util.List;

/**
 * Event được publish khi một Order được hoàn thành.
 *
 * @author Open WooCommerce Team
 */
public record OrderCompletedEvent(
    Long orderId,
    Long customerId,
    BigDecimal total,
    List<OrderItemDto> orderItems
) {
    public record OrderItemDto(
        Long productId,
        Integer quantity
    ) {}
}




