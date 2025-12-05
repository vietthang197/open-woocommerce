package com.auroraarcinteractive.openwoocommerce.common.exceptions;

import lombok.Getter;

/**
 * Exception được ném khi có lỗi trong quá trình xử lý thanh toán.
 *
 * @author Open WooCommerce Team
 */
@Getter
public class PaymentProcessingException extends RuntimeException {
    
    private final String gateway;
    private final String transactionId;
    
    public PaymentProcessingException(String gateway, String transactionId, String message) {
        super(String.format("Payment processing failed via %s [Transaction: %s]: %s", 
            gateway, transactionId, message));
        this.gateway = gateway;
        this.transactionId = transactionId;
    }
    
    public PaymentProcessingException(String gateway, String message) {
        super(String.format("Payment processing failed via %s: %s", gateway, message));
        this.gateway = gateway;
        this.transactionId = null;
    }
}

