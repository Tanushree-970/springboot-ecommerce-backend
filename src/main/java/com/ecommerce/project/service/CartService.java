package com.ecommerce.project.service;

import com.ecommerce.project.dto.CartItemRequest;
import com.ecommerce.project.model.CartItem;

import java.util.List;

public interface CartService {

    boolean addToCart(CartItemRequest request);

    boolean deleteItemFromCart(Long productId);

    List<CartItem> getCartItems();
}