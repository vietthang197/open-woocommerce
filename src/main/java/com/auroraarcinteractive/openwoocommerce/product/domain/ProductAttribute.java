package com.auroraarcinteractive.openwoocommerce.product.domain;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity đại diện cho thuộc tính của Product (size, color, material, etc.).
 *
 * @author Open WooCommerce Team
 */
@Entity
@Table(name = "product_attributes", schema = "product")
@Data
@EqualsAndHashCode(exclude = "product")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductAttribute {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(nullable = false, length = 255)
    private String value;
    
    @Column(name = "is_visible")
    @Builder.Default
    private Boolean isVisible = true;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}




