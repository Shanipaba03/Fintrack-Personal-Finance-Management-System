
package com.fintrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fintrack.dto.CategoryRequest;
import com.fintrack.dto.CategoryResponse;
import com.fintrack.entity.Category;
import com.fintrack.entity.TransactionType;
import com.fintrack.exception.DuplicateCategoryException;
import com.fintrack.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    // Constructor Injection
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // Check Duplicate Category
    private void validateDuplicateCategory(
            String name,
            TransactionType type,
            Long currentCategoryId) {

        List<Category> categories = categoryRepository.findByName(name);

        boolean duplicateExists = categories.stream()
                .anyMatch(category ->
                        category.getType() == type &&
                        !category.getId().equals(currentCategoryId));

        throw new DuplicateCategoryException(
        "Category already exists with this name and type");
    }

    // Create Category
    public CategoryResponse addCategory(CategoryRequest request) {

        validateDuplicateCategory(
                request.getName(),
                request.getType(),
                null
        );

        Category category = new Category();

        category.setName(request.getName());
        category.setType(request.getType());

        Category savedCategory = categoryRepository.save(category);

        return convertToResponse(savedCategory);
    }

    // Get All Categories
    public List<CategoryResponse> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Categories by Type
    public List<CategoryResponse> getCategoriesByType(TransactionType type) {

        return categoryRepository.findByType(type)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Update Category
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        validateDuplicateCategory(
                request.getName(),
                request.getType(),
                id
        );

        category.setName(request.getName());
        category.setType(request.getType());

        Category updatedCategory = categoryRepository.save(category);

        return convertToResponse(updatedCategory);
    }

    // Delete Category
    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        categoryRepository.delete(category);
    }

    // Convert Entity to Response DTO
    private CategoryResponse convertToResponse(Category category) {

        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getType()
        );
    }
}
