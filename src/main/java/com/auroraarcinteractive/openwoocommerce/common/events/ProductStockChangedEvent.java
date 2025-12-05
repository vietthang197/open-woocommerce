package com.auroraarcinteractive.openwoocommerce.common.events;

/**
 * Event được publish khi stock của Product thay đổi.
 *
 * @author Open WooCommerce Team
 */
public record ProductStockChangedEvent(
    Long productId,
    Integer newQuantity,
    Integer oldQuantity
) {
}




