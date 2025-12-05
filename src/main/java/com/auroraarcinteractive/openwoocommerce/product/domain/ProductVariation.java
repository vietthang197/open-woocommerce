package com.auroraarcinteractive.openwoocommerce.product.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Entity đại diện cho biến thể của Product (ví dụ: Size S, M, L với màu Red, Blue).
 *
 * @author Open WooCommerce Team
 */
@Entity
@Table(name = "product_variations", schema = "product")
@Data
@EqualsAndHashCode(exclude = "product")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductVariation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(length = 100)
    private String sku;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    @Column(name = "sale_price", precision = 10, scale = 2)
    private BigDecimal salePrice;
    
    @Column(name = "stock_quantity")
    private Integer stockQuantity;
    
    @Column(name = "in_stock")
    @Builder.Default
    private Boolean inStock = true;
    
    @Column(name = "variation_data", columnDefinition = "TEXT")
    private String variationData; // JSON format: {"size": "M", "color": "Blue"}
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    
    @OneToMany(mappedBy = "variation", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private java.util.List<VariationImage> images = new java.util.ArrayList<>();
}




