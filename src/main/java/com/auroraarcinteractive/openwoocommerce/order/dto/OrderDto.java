package com.auroraarcinteractive.openwoocommerce.order.dto;

import com.auroraarcinteractive.openwoocommerce.order.domain.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderDto(
    Long id,
    Long customerId,
    OrderStatus status,
    BigDecimal subtotal,
    BigDecimal tax,
    BigDecimal shippingCost,
    BigDecimal total,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    List<OrderItemDto> items
) {
    public record OrderItemDto(
        Long id,
        Long productId,
        String productName,
        Integer quantity,
        BigDecimal price
    ){}
}





