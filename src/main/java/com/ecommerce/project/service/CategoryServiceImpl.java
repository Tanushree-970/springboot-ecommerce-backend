package com.ecommerce.project.service;

import com.ecommerce.project.Repository.CategoryRepository;
import com.ecommerce.project.dto.CategoryRequest;
import com.ecommerce.project.dto.CategoryResponse;
import com.ecommerce.project.dto.ProductDTO;
import com.ecommerce.project.model.Category;
import com.ecommerce.project.model.CategoryType;
import com.ecommerce.project.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::mapToCategoryResponse)
                .toList();
    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"));

        return mapToCategoryResponse(category);
    }

    @Override
    public void createCategory(CategoryRequest categoryRequest) {
        Category category = new Category();
        updateCategoryFromRequest(category, categoryRequest);
        categoryRepository.save(category);
    }

    @Override
    public boolean updateCategory(Long id, CategoryRequest categoryRequest) {
        return categoryRepository.findById(id)
                .map(existingCategory -> {
                    updateCategoryFromRequest(existingCategory, categoryRequest);
                    categoryRepository.save(existingCategory);
                    return true;
                })
                .orElse(false);
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Resource not found"));

        categoryRepository.delete(category);

        return "Category with categoryId: " + categoryId + " deleted successfully";
    }

    private void updateCategoryFromRequest(Category category, CategoryRequest request) {
        category.setCategoryName(request.getCategoryName());
        category.setDescription(request.getDescription());
        category.setImageUrl(request.getImageUrl());
        category.setActive(request.getActive());

        if (request.getCategoryType() != null) {
            category.setCategoryType(CategoryType.valueOf(request.getCategoryType()));
        }

        if (request.getProducts() != null) {
            List<Product> products = new ArrayList<>();

            for (ProductDTO productDTO : request.getProducts()) {
                Product product = new Product();

                product.setProductName(productDTO.getProductName());
                product.setDescription(productDTO.getDescription());
                product.setPrice(productDTO.getPrice());
                product.setQuantity(productDTO.getQuantity());
                product.setImageUrl(productDTO.getImageUrl());

                products.add(product);
            }

            category.setProducts(products);
        }
    }

    private CategoryResponse mapToCategoryResponse(Category category) {
        CategoryResponse response = new CategoryResponse();

        response.setCategoryId(category.getCategoryId());
        response.setCategoryName(category.getCategoryName());
        response.setDescription(category.getDescription());
        response.setImageUrl(category.getImageUrl());
        response.setActive(category.getActive());
        response.setCategoryType(category.getCategoryType().name());

        if (category.getProducts() != null) {
            List<ProductDTO> productDTOList = new ArrayList<>();

            for (Product product : category.getProducts()) {
                ProductDTO productDTO = new ProductDTO();

                productDTO.setProductId(product.getProductId());
                productDTO.setProductName(product.getProductName());
                productDTO.setDescription(product.getDescription());
                productDTO.setPrice(product.getPrice());
                productDTO.setQuantity(product.getQuantity());
                productDTO.setImageUrl(product.getImageUrl());

                productDTOList.add(productDTO);
            }

            response.setProducts(productDTOList);
        }

        return response;
    }
}