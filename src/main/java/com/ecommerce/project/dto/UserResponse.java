package com.ecommerce.project.dto;

import lombok.Data;

@Data
public class UserResponse {

    private Long userId;

    private String username;

    private String email;
}