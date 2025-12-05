package com.auroraarcinteractive.openwoocommerce.product.dto;

import com.auroraarcinteractive.openwoocommerce.product.domain.ProductStatus;
import com.auroraarcinteractive.openwoocommerce.product.domain.ProductType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO cho Product.
 *
 * @author Open WooCommerce Team
 */
public record ProductDto(
    Long id,
    String name,
    String description,
    String shortDescription,
    BigDecimal regularPrice,
    BigDecimal salePrice,
    String sku,
    ProductStatus status,
    ProductType productType,
    Integer stockQuantity,
    Boolean manageStock,
    Boolean inStock,
    Boolean featured,
    BigDecimal weight,
    BigDecimal length,
    BigDecimal width,
    BigDecimal height,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    List<String> categories,
    List<ProductImageDto> images
) {
    public record ProductImageDto(
        Long id,
        String url,
        String alt,
        Integer displayOrder
    ) {}
}




