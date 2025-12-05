package com.auroraarcinteractive.openwoocommerce.common.api;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller cho Dashboard.
 *
 * @author Open WooCommerce Team
 */
@Controller
@RequiredArgsConstructor
public class DashboardController {
    
    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("title", "Dashboard - Open WooCommerce");
        
        // TODO: Add real statistics
        model.addAttribute("totalProducts", 0);
        model.addAttribute("totalOrders", 0);
        model.addAttribute("totalCustomers", 0);
        model.addAttribute("totalRevenue", 0);
        
        return "pages/dashboard";
    }
}




