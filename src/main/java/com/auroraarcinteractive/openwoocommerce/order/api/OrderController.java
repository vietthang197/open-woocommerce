package com.auroraarcinteractive.openwoocommerce.order.api;

import com.auroraarcinteractive.openwoocommerce.order.domain.OrderStatus;
import com.auroraarcinteractive.openwoocommerce.order.dto.OrderCreateRequest;
import com.auroraarcinteractive.openwoocommerce.order.dto.OrderDto;
import com.auroraarcinteractive.openwoocommerce.order.dto.RefundRequest;
import com.auroraarcinteractive.openwoocommerce.order.service.OrderService;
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Order Management API")
public class OrderController {

    private final OrderService orderService;

    // Views
    @GetMapping
    public String list(@RequestParam(required = false) OrderStatus status,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "20") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<OrderDto> orders = orderService.findAll(status, pageable);
        model.addAttribute("orders", orders);
        model.addAttribute("status", status);
        return "pages/orders/list";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("order", orderService.findById(id));
        return "pages/orders/details";
    }

    @PostMapping("/{id}/complete")
    public String complete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        orderService.complete(id);
        redirectAttributes.addFlashAttribute("success", "Order completed successfully!");
        return "redirect:/admin/orders/" + id;
    }

    @PostMapping("/{id}/refund")
    public String refund(@PathVariable Long id, @ModelAttribute RefundRequest request, RedirectAttributes redirectAttributes) {
        orderService.refund(id, request);
        redirectAttributes.addFlashAttribute("success", "Order refunded successfully!");
        return "redirect:/admin/orders/" + id;
    }

    // APIs
    @PostMapping("/api")
    @ResponseBody
    @Operation(summary = "Create order")
    public ResponseEntity<OrderDto> createApi(@Valid @RequestBody OrderCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.create(request));
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Get order by ID")
    public ResponseEntity<OrderDto> getApi(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @PostMapping("/api/{id}/complete")
    @ResponseBody
    @Operation(summary = "Complete order")
    public ResponseEntity<Void> completeApi(@PathVariable Long id) {
        orderService.complete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/api/{id}/refund")
    @ResponseBody
    @Operation(summary = "Refund order")
    public ResponseEntity<Void> refundApi(@PathVariable Long id, @Valid @RequestBody RefundRequest request) {
        orderService.refund(id, request);
        return ResponseEntity.noContent().build();
    }
}





