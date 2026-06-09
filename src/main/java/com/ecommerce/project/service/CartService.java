package com.ecommerce.project.service;

import com.ecommerce.project.dto.CartItemRequest;
import com.ecommerce.project.model.CartItem;

import java.util.List;

public interface CartService {

    boolean addToCart(String userId, CartItemRequest request);

    boolean deleteItemFromCart(Long userId, Long productId);

    List<CartItem> getCartItems(Long userId);



}