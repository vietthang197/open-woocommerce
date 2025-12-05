package com.auroraarcinteractive.openwoocommerce.customer.api;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CustomerDashboardController {

    // Theo yêu cầu: /customers/dashboard, nhưng Security hiện bảo vệ /customer/**.
    // Ta cung cấp cả hai đường dẫn để tương thích.
    @GetMapping({"/customer/dashboard", "/customers/dashboard"})
    public String dashboard() {
        return "pages/customers/dashboard";
    }
}





