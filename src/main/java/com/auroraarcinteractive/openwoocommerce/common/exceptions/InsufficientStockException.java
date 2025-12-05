package com.auroraarcinteractive.openwoocommerce.common.exceptions;

import lombok.Getter;

/**
 * Exception được ném khi không đủ hàng tồn kho.
 *
 * @author Open WooCommerce Team
 */
@Getter
public class InsufficientStockException extends RuntimeException {
    
    private final Long productId;
    private final String productName;
    private final Integer requestedQuantity;
    private final Integer availableQuantity;
    
    public InsufficientStockException(Long productId, String productName, 
                                     Integer requestedQuantity, Integer availableQuantity) {
        super(String.format("Insufficient stock for product '%s' (ID: %d). Requested: %d, Available: %d", 
            productName, productId, requestedQuantity, availableQuantity));
        this.productId = productId;
        this.productName = productName;
        this.requestedQuantity = requestedQuantity;
        this.availableQuantity = availableQuantity;
    }
}

