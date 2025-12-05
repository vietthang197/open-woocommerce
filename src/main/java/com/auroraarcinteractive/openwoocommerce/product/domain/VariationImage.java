package com.auroraarcinteractive.openwoocommerce.product.domain;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity đại diện cho hình ảnh của Product Variation.
 *
 * @author Open WooCommerce Team
 */
@Entity
@Table(name = "variation_images", schema = "product")
@Data
@EqualsAndHashCode(exclude = "variation")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VariationImage {
    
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
    @JoinColumn(name = "variation_id", nullable = false)
    private ProductVariation variation;
}




