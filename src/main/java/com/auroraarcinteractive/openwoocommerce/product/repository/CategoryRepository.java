package com.auroraarcinteractive.openwoocommerce.product.repository;

import com.auroraarcinteractive.openwoocommerce.product.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository cho Category entity.
 *
 * @author Open WooCommerce Team
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    Optional<Category> findBySlug(String slug);
    
    List<Category> findByParentIsNull();
    
    List<Category> findByParent(Category parent);
}




