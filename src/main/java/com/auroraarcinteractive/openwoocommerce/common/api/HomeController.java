package com.auroraarcinteractive.openwoocommerce.common.api;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller cho trang home và login.
 *
 * @author Open WooCommerce Team
 */
@Controller
@RequiredArgsConstructor
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/login")
    public String login() {
        return "pages/login";
    }
}




