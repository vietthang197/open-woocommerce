package com.auroraarcinteractive.openwoocommerce.common.config;

import com.auroraarcinteractive.openwoocommerce.common.domain.Role;
import com.auroraarcinteractive.openwoocommerce.common.domain.User;
import com.auroraarcinteractive.openwoocommerce.common.repository.RoleRepository;
import com.auroraarcinteractive.openwoocommerce.common.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Collections;

/**
 * Component để khởi tạo dữ liệu ban đầu cho hệ thống.
 *
 * @author Open WooCommerce Team
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) {
        // Initialize roles
        if (roleRepository.count() == 0) {
            roleRepository.save(Role.builder().name("ADMIN").build());
            roleRepository.save(Role.builder().name("SHOP_MANAGER").build());
            roleRepository.save(Role.builder().name("CUSTOMER").build());
            
            log.info("Created roles: ADMIN, SHOP_MANAGER, CUSTOMER");
        }
        
        // Initialize admin user
        if (!userRepository.existsByUsername("admin")) {
            Role adminRole = roleRepository.findByName("ADMIN").orElseThrow();
            
            User admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin"))
                .email("admin@openwoocommerce.com")
                .firstName("Admin")
                .lastName("User")
                .enabled(true)
                .roles(Collections.singletonList(adminRole))
                .build();
            
            userRepository.save(admin);
            log.info("Created admin user: admin/admin");
        }
    }
}

