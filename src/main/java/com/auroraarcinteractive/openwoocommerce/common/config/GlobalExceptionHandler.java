package com.auroraarcinteractive.openwoocommerce.common.config;

import com.auroraarcinteractive.openwoocommerce.common.exceptions.InsufficientStockException;
import com.auroraarcinteractive.openwoocommerce.common.exceptions.PaymentProcessingException;
import com.auroraarcinteractive.openwoocommerce.common.exceptions.ResourceNotFoundException;
import com.auroraarcinteractive.openwoocommerce.common.exceptions.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Global exception handler để xử lý các exception trên toàn ứng dụng.
 *
 * @author Open WooCommerce Team
 */
@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleResourceNotFound(ResourceNotFoundException ex, Model model) {
        log.error("Resource not found: {}", ex.getMessage());
        model.addAttribute("error", ex.getMessage());
        model.addAttribute("status", HttpStatus.NOT_FOUND.value());
        return "error/404";
    }
    
    @ExceptionHandler(ValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleValidation(ValidationException ex, Model model) {
        log.error("Validation error: {}", ex.getErrors());
        model.addAttribute("errors", ex.getErrors());
        model.addAttribute("status", HttpStatus.BAD_REQUEST.value());
        return "error/validation";
    }
    
    @ExceptionHandler(InsufficientStockException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleInsufficientStock(InsufficientStockException ex, Model model) {
        log.error("Insufficient stock: {}", ex.getMessage());
        model.addAttribute("error", ex.getMessage());
        model.addAttribute("productId", ex.getProductId());
        model.addAttribute("productName", ex.getProductName());
        model.addAttribute("requestedQuantity", ex.getRequestedQuantity());
        model.addAttribute("availableQuantity", ex.getAvailableQuantity());
        model.addAttribute("status", HttpStatus.CONFLICT.value());
        return "error/insufficient-stock";
    }
    
    @ExceptionHandler(PaymentProcessingException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handlePaymentProcessing(PaymentProcessingException ex, Model model) {
        log.error("Payment processing error: {}", ex.getMessage());
        model.addAttribute("error", ex.getMessage());
        model.addAttribute("gateway", ex.getGateway());
        model.addAttribute("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        return "error/payment-error";
    }
    
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleGeneric(Exception ex, Model model) {
        log.error("Unexpected error occurred", ex);
        model.addAttribute("error", "An unexpected error occurred. Please try again later.");
        model.addAttribute("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        return "error/500";
    }
}




