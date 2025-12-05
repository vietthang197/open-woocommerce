package com.auroraarcinteractive.openwoocommerce.common.events;

import java.math.BigDecimal;

/**
 * Event được publish khi một Product được tạo mới.
 *
 * @author Open WooCommerce Team
 */
public record ProductCreatedEvent(
    Long productId,
    String productName,
    String sku,
    BigDecimal price,
    String status
) {
}


