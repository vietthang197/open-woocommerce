package com.auroraarcinteractive.openwoocommerce.common.events;

import java.math.BigDecimal;

/**
 * Event được publish khi một Product được cập nhật.
 *
 * @author Open WooCommerce Team
 */
public record ProductUpdatedEvent(
    Long productId,
    String productName,
    BigDecimal newPrice,
    String status
) {
}




