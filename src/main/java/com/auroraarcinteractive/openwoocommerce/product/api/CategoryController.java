package com.auroraarcinteractive.openwoocommerce.product.api;

import com.auroraarcinteractive.openwoocommerce.product.dto.CategoryCreateRequest;
import com.auroraarcinteractive.openwoocommerce.product.dto.CategoryDto;
import com.auroraarcinteractive.openwoocommerce.product.dto.CategoryUpdateRequest;
import com.auroraarcinteractive.openwoocommerce.product.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/admin/categories")
@RequiredArgsConstructor
@Tag(name = "Categories", description = "Category Management API")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public String list(Model model) {
        List<CategoryDto> roots = categoryService.getRootCategories();
        model.addAttribute("categories", roots);
        return "pages/categories/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("category", new CategoryCreateRequest("", "", null, null, 0));
        model.addAttribute("parents", categoryService.getRootCategories());
        return "pages/categories/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("category") CategoryCreateRequest request,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("errors", result.getAllErrors());
            model.addAttribute("parents", categoryService.getRootCategories());
            return "pages/categories/form";
        }
        CategoryDto created = categoryService.create(request);
        redirectAttributes.addFlashAttribute("success", "Category created successfully!");
        return "redirect:/admin/categories/" + created.id();
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        CategoryDto category = categoryService.findById(id);
        model.addAttribute("category", category);
        model.addAttribute("children", categoryService.getChildren(id));
        return "pages/categories/details";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        CategoryDto category = categoryService.findById(id);
        model.addAttribute("category", category);
        model.addAttribute("editMode", true);
        model.addAttribute("parents", categoryService.getRootCategories());
        return "pages/categories/form";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("category") CategoryUpdateRequest request,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("category", categoryService.findById(id));
            model.addAttribute("errors", result.getAllErrors());
            model.addAttribute("editMode", true);
            model.addAttribute("parents", categoryService.getRootCategories());
            return "pages/categories/form";
        }
        categoryService.update(id, request);
        redirectAttributes.addFlashAttribute("success", "Category updated successfully!");
        return "redirect:/admin/categories/" + id;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        categoryService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Category deleted successfully!");
        return "redirect:/admin/categories";
    }

    // REST APIs
    @GetMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Get category by ID")
    public ResponseEntity<CategoryDto> getApi(@PathVariable Long id) {
        return ResponseEntity.ok(categoryService.findById(id));
    }

    @PostMapping("/api")
    @ResponseBody
    @Operation(summary = "Create category")
    public ResponseEntity<CategoryDto> createApi(@Valid @RequestBody CategoryCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.create(request));
    }

    @PutMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Update category")
    public ResponseEntity<CategoryDto> updateApi(@PathVariable Long id,
                                                 @Valid @RequestBody CategoryUpdateRequest request) {
        return ResponseEntity.ok(categoryService.update(id, request));
    }

    @DeleteMapping("/api/{id}")
    @ResponseBody
    @Operation(summary = "Delete category")
    public ResponseEntity<Void> deleteApi(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}





