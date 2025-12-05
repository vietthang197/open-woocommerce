package com.auroraarcinteractive.openwoocommerce.common.domain;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity đại diện cho Role trong hệ thống.
 *
 * @author Open WooCommerce Team
 */
@Entity
@Table(name = "roles", schema = "public")
@Data
@EqualsAndHashCode(exclude = "users")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, length = 50, nullable = false)
    private String name;
    
    @ManyToMany(mappedBy = "roles")
    @Builder.Default
    private java.util.List<User> users = new java.util.ArrayList<>();
}

