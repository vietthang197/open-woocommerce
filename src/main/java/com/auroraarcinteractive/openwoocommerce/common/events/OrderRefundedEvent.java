package com.auroraarcinteractive.openwoocommerce.common.events;

import java.math.BigDecimal;
import java.util.List;

/**
 * Event được publish khi một Order được refund.
 *
 * @author Open WooCommerce Team
 */
public record OrderRefundedEvent(
    Long orderId,
    BigDecimal refundAmount,
    String reason,
    List<OrderItemDto> orderItems
) {
    public record OrderItemDto(
        Long productId,
        Integer quantity
    ) {}
}




