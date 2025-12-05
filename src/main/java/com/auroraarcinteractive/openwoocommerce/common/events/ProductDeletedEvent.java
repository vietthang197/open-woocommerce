package com.auroraarcinteractive.openwoocommerce.common.events;

/**
 * Event được publish khi một Product bị xóa.
 *
 * @author Open WooCommerce Team
 */
public record ProductDeletedEvent(
    Long productId,
    String productName
) {
}




