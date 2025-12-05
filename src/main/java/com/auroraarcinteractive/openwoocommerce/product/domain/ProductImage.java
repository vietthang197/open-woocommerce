package com.auroraarcinteractive.openwoocommerce.product.domain;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity đại diện cho hình ảnh của Product.
 *
 * @author Open WooCommerce Team
 */
@Entity
@Table(name = "product_images", schema = "product")
@Data
@EqualsAndHashCode(exclude = "product")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductImage {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 500)
    private String url;
    
    @Column(length = 500)
    private String alt;
    
    @Column(name = "display_order")
    private Integer displayOrder;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}




