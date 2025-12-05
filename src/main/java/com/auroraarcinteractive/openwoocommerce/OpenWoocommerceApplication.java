package com.auroraarcinteractive.openwoocommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.modulith.Modulith;

/**
 * Main application class cho Open WooCommerce.
 * Sử dụng Spring Modulith architecture với modular monolith pattern.
 *
 * @author Open WooCommerce Team
 */
@Modulith(sharedModules = {"common"})
@SpringBootApplication
public class OpenWoocommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OpenWoocommerceApplication.class, args);
    }

}
