package com.auroraarcinteractive.openwoocommerce.common.events;

/**
 * Event được publish khi một Customer được tạo mới.
 *
 * @author Open WooCommerce Team
 */
public record CustomerCreatedEvent(
    Long customerId,
    String email,
    String firstName,
    String lastName
) {
}




