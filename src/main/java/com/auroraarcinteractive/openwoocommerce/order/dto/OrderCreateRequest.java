package com.auroraarcinteractive.openwoocommerce.order.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record OrderCreateRequest(
    @NotNull Long customerId,
    @NotNull BigDecimal subtotal,
    @NotNull BigDecimal tax,
    @NotNull BigDecimal shippingCost,
    @NotNull BigDecimal total,
    @NotNull List<Item> items
) {
    public record Item(
        @NotNull Long productId,
        String productName,
        @NotNull Integer quantity,
        @NotNull BigDecimal price
    ) {}
}





