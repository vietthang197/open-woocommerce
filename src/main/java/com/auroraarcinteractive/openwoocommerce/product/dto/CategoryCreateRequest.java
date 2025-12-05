package com.auroraarcinteractive.openwoocommerce.product.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Request DTO để tạo Category.
 */
public record CategoryCreateRequest(
    @NotBlank(message = "Slug is required")
    String slug,
    @NotBlank(message = "Name is required")
    String name,
    String description,
    Long parentId,
    Integer displayOrder
) {}





