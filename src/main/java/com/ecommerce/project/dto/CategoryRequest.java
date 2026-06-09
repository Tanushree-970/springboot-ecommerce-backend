package com.ecommerce.project.dto;

import lombok.Data;

import java.util.List;

@Data
public class CategoryRequest {

    private String categoryName;

    private String description;

    private String imageUrl;

    private Boolean active;

    private String categoryType;

    private List<ProductDTO> products;
}