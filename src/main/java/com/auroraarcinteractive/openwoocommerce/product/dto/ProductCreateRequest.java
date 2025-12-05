package com.auroraarcinteractive.openwoocommerce.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

/**
 * Request DTO để tạo mới Product.
 *
 * @author Open WooCommerce Team
 */
public record ProductCreateRequest(
    @NotBlank(message = "Product name is required")
    String name,
    
    String description,
    
    String shortDescription,
    
    @NotNull(message = "Regular price is required")
    @Positive(message = "Regular price must be positive")
    BigDecimal regularPrice,
    
    BigDecimal salePrice,
    
    @NotBlank(message = "SKU is required")
    String sku,
    
    String status,
    
    String productType,
    
    Integer stockQuantity,
    
    Boolean manageStock,
    
    Boolean featured,
    
    BigDecimal weight,
    
    BigDecimal length,
    
    BigDecimal width,
    
    BigDecimal height,
    
    List<Long> categoryIds,
    
    List<String> images
) {}




