package com.auroraarcinteractive.openwoocommerce.common.exceptions;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * Exception được ném khi có lỗi validation.
 *
 * @author Open WooCommerce Team
 */
@Getter
public class ValidationException extends RuntimeException {
    
    private final List<String> errors = new ArrayList<>();
    
    public ValidationException(String message) {
        super(message);
        this.errors.add(message);
    }
    
    public ValidationException(List<String> errors) {
        super(String.join(", ", errors));
        this.errors.addAll(errors);
    }
    
    public void addError(String error) {
        this.errors.add(error);
    }
}


