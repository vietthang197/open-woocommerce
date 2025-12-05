package com.auroraarcinteractive.openwoocommerce.product.domain;

import com.auroraarcinteractive.openwoocommerce.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NaturalId;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity đại diện cho Category của Product với cấu trúc phân cấp.
 *
 * @author Open WooCommerce Team
 */
@Entity
@Table(name = "product_categories", schema = "product")
@Data
@EqualsAndHashCode(callSuper = true, exclude = {"parent", "children", "products"})
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Category extends BaseEntity {
    
    @NaturalId
    @Column(unique = true, length = 100, nullable = false)
    private String slug;
    
    @Column(nullable = false, length = 255)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Category parent;
    
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Category> children = new ArrayList<>();
    
    @ManyToMany(mappedBy = "categories")
    @Builder.Default
    private List<Product> products = new ArrayList<>();
    
    @Column(name = "display_order")
    private Integer displayOrder;
    
    @Column(name = "product_count")
    private Integer productCount;
}




