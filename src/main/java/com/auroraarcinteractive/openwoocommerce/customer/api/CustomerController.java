package com.auroraarcinteractive.openwoocommerce.customer.api;

import com.auroraarcinteractive.openwoocommerce.customer.dto.CustomerCreateRequest;
import com.auroraarcinteractive.openwoocommerce.customer.dto.CustomerDto;
import com.auroraarcinteractive.openwoocommerce.customer.dto.CustomerUpdateRequest;
import com.auroraarcinteractive.openwoocommerce.customer.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping
@RequiredArgsConstructor
@Tag(name = "Customers", description = "Customer Management API")
public class CustomerController {

    private final CustomerService customerService;

    // Admin Views
    @GetMapping("/admin/customers")
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "20") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<CustomerDto> customers = customerService.findAll(keyword, pageable);
        model.addAttribute("customers", customers);
        model.addAttribute("keyword", keyword);
        return "pages/customers/list";
    }

    @GetMapping("/admin/customers/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("customer", customerService.findById(id));
        return "pages/customers/details";
    }

    @PutMapping("/admin/customers/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("customer") CustomerUpdateRequest request,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("customer", customerService.findById(id));
            model.addAttribute("errors", result.getAllErrors());
            return "pages/customers/details";
        }
        customerService.update(id, request);
        redirectAttributes.addFlashAttribute("success", "Customer updated successfully!");
        return "redirect:/admin/customers/" + id;
    }

    // REST API
    @GetMapping("/admin/customers/api")
    @ResponseBody
    @Operation(summary = "List customers")
    public ResponseEntity<Page<CustomerDto>> listApi(@RequestParam(required = false) String keyword,
                                                     @RequestParam(defaultValue = "0") int page,
                                                     @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(customerService.findAll(keyword, pageable));
    }

    @PostMapping("/admin/customers/api")
    @ResponseBody
    @Operation(summary = "Create customer")
    public ResponseEntity<CustomerDto> createApi(@Valid @RequestBody CustomerCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.create(request));
    }

    @GetMapping("/admin/customers/api/{id}")
    @ResponseBody
    @Operation(summary = "Get customer by ID")
    public ResponseEntity<CustomerDto> getApi(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.findById(id));
    }

    @PutMapping("/admin/customers/api/{id}")
    @ResponseBody
    @Operation(summary = "Update customer")
    public ResponseEntity<CustomerDto> updateApi(@PathVariable Long id,
                                                 @Valid @RequestBody CustomerUpdateRequest request) {
        return ResponseEntity.ok(customerService.update(id, request));
    }
}





