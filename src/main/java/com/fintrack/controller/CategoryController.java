
package com.fintrack.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fintrack.dto.CategoryRequest;
import com.fintrack.dto.CategoryResponse;
import com.fintrack.entity.TransactionType;
import com.fintrack.service.CategoryService;

import jakarta.validation.Valid;

@RestController
public class CategoryController {

    private final CategoryService categoryService;

    // Constructor Injection
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // Create Category
    @PostMapping("/api/categories")
    public CategoryResponse addCategory(
            @Valid @RequestBody CategoryRequest request) {

        return categoryService.addCategory(request);
    }

    // Get All Categories
    @GetMapping("/api/categories")
    public List<CategoryResponse> getAllCategories() {

        return categoryService.getAllCategories();
    }

    // Get Categories by Type
    @GetMapping("/api/categories/filter")
    public List<CategoryResponse> getCategoriesByType(
            @RequestParam TransactionType type) {

        return categoryService.getCategoriesByType(type);
    }

    // Update Category
    @PutMapping("/api/categories/{id}")
    public CategoryResponse updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryRequest request) {

        return categoryService.updateCategory(id, request);
    }

    // Delete Category
    @DeleteMapping("/api/categories/{id}")
    public String deleteCategory(@PathVariable Long id) {

        categoryService.deleteCategory(id);

        return "Category deleted successfully!";
    }
}
