package com.auroraarcinteractive.openwoocommerce.product.dto;

import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

/**
 * Request DTO để cập nhật Product.
 *
 * @author Open WooCommerce Team
 */
public record ProductUpdateRequest(
    String name,
    String description,
    String shortDescription,
    @Positive(message = "Regular price must be positive")
    BigDecimal regularPrice,
    BigDecimal salePrice,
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




