package com.auroraarcinteractive.openwoocommerce.product.dto;

/**
 * DTO cho Category.
 *
 * @author Open WooCommerce Team
 */
public record CategoryDto(
    Long id,
    String slug,
    String name,
    String description,
    Long parentId,
    String parentName,
    Integer displayOrder,
    Integer productCount
) {}




