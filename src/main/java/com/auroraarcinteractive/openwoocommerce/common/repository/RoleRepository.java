package com.auroraarcinteractive.openwoocommerce.common.repository;

import com.auroraarcinteractive.openwoocommerce.common.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository cho Role entity.
 *
 * @author Open WooCommerce Team
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    
    Optional<Role> findByName(String name);
    
    boolean existsByName(String name);
}




