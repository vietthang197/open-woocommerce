package com.auroraarcinteractive.openwoocommerce.product.dto;

/**
 * Request DTO để cập nhật Category.
 */
public record CategoryUpdateRequest(
    String slug,
    String name,
    String description,
    Long parentId,
    Integer displayOrder
) {}





