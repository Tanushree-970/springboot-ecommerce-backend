package com.ecommerce.project.dto;

import lombok.Data;

import java.util.List;

@Data
public class CategoryResponse {

    private Long categoryId;

    private String categoryName;

    private String description;

    private String imageUrl;

    private Boolean active;

    private String categoryType;

    private List<ProductDTO> products;
}