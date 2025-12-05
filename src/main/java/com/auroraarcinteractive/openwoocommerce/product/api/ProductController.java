package com.auroraarcinteractive.openwoocommerce.product.api;

import com.auroraarcinteractive.openwoocommerce.product.dto.ProductCreateRequest;
import com.auroraarcinteractive.openwoocommerce.product.dto.ProductDto;
import com.auroraarcinteractive.openwoocommerce.product.dto.ProductUpdateRequest;
import com.auroraarcinteractive.openwoocommerce.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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

/**
 * Controller cho Product management với cả REST API và Thymeleaf views.
 *
 * @author Open WooCommerce Team
 */
@Slf4j
@Controller
@RequestMapping("/admin/products")
@RequiredArgsConstructor
@Tag(name = "Products", description = "Product Management API")
public class ProductController {
    
    private final ProductService productService;
    
    // ==================== Thymeleaf Views ====================
    
    /**
     * Hiển thị danh sách products (admin view).
     */
    @GetMapping
    public String listProducts(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            Model model) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductDto> products;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            products = productService.search(keyword.trim(), pageable);
            model.addAttribute("keyword", keyword);
        } else {
            products = productService.findAll(status, pageable);
        }
        
        model.addAttribute("products", products);
        model.addAttribute("status", status);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", products.getTotalPages());
        
        return "pages/products/list";
    }
    
    /**
     * Hiển thị form tạo mới product.
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new ProductCreateRequest("", null, null, null, null, 
            "", "DRAFT", "SIMPLE", null, false, false, null, null, null, null, null, null));
        return "pages/products/form";
    }
    
    /**
     * Tạo mới product (form submission).
     */
    @PostMapping
    public String createProduct(
            @Valid @ModelAttribute("product") ProductCreateRequest request,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            model.addAttribute("errors", result.getAllErrors());
            model.addAttribute("product", request);
            return "pages/products/form";
        }
        
        try {
            ProductDto created = productService.create(request);
            redirectAttributes.addFlashAttribute("success", "Product created successfully!");
            return "redirect:/admin/products/" + created.id();
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("product", request);
            return "pages/products/form";
        }
    }
    
    /**
     * Hiển thị chi tiết product.
     */
    @GetMapping("/{id}")
    public String viewProduct(@PathVariable Long id, Model model) {
        ProductDto product = productService.findById(id);
        model.addAttribute("product", product);
        return "pages/products/details";
    }
    
    /**
     * Hiển thị form edit product.
     */
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        ProductDto product = productService.findById(id);
        model.addAttribute("product", product);
        model.addAttribute("editMode", true);
        return "pages/products/form";
    }
    
    /**
     * Cập nhật product (form submission).
     */
    @PutMapping("/{id}")
    public String updateProduct(
            @PathVariable Long id,
            @Valid @ModelAttribute("product") ProductUpdateRequest request,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            ProductDto existingProduct = productService.findById(id);
            model.addAttribute("product", existingProduct);
            model.addAttribute("errors", result.getAllErrors());
            model.addAttribute("editMode", true);
            return "pages/products/form";
        }
        
        productService.update(id, request);
        redirectAttributes.addFlashAttribute("success", "Product updated successfully!");
        return "redirect:/admin/products/" + id;
    }
    
    /**
     * Xóa product.
     */
    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        
        productService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Product deleted successfully!");
        return "redirect:/admin/products";
    }
    
    // ==================== REST API ====================
    
    /**
     * REST API: Lấy danh sách products.
     */
    @GetMapping("/api")
    @ResponseBody
    public ResponseEntity<Page<ProductDto>> getProductsApi(
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductDto> products = productService.findAll(status, pageable);
        return ResponseEntity.ok(products);
    }
    
    /**
     * REST API: Tạo mới product.
     */
    @PostMapping("/api")
    @ResponseBody
    @Operation(summary = "Create a new product")
    public ResponseEntity<ProductDto> createProductApi(@Valid @RequestBody ProductCreateRequest request) {
        ProductDto created = productService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    /**
     * REST API: Lấy product theo ID.
     */
    @GetMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Get product by ID")
    public ResponseEntity<ProductDto> getProductApi(@PathVariable Long id) {
        ProductDto product = productService.findById(id);
        return ResponseEntity.ok(product);
    }
    
    /**
     * REST API: Cập nhật product.
     */
    @PutMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Update product")
    public ResponseEntity<ProductDto> updateProductApi(
            @PathVariable Long id,
            @Valid @RequestBody ProductUpdateRequest request) {
        ProductDto updated = productService.update(id, request);
        return ResponseEntity.ok(updated);
    }
    
    /**
     * REST API: Xóa product.
     */
    @DeleteMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Delete product")
    public ResponseEntity<Void> deleteProductApi(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}




