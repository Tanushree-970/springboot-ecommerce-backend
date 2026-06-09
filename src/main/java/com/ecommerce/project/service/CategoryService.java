package com.ecommerce.project.service;

import com.ecommerce.project.dto.CategoryRequest;
import com.ecommerce.project.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAllCategories();

    CategoryResponse getCategoryById(Long id);

    void createCategory(CategoryRequest categoryRequest);

    boolean updateCategory(Long id, CategoryRequest categoryRequest);

    String deleteCategory(Long categoryId);
}