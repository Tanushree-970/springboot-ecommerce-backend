package com.ecommerce.project.service;

import com.ecommerce.project.Repository.CartItemRepository;
import com.ecommerce.project.Repository.ProductRepository;
import com.ecommerce.project.Repository.UserRepository;
import com.ecommerce.project.dto.CartItemRequest;
import com.ecommerce.project.model.CartItem;
import com.ecommerce.project.model.Product;
import com.ecommerce.project.model.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {

    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;

    @Override
    public boolean addToCart(CartItemRequest request) {

        User user = getLoggedInUser();

        Optional<Product> productOpt =
                productRepository.findById(request.getProductId());

        if (productOpt.isEmpty()) {
            return false;
        }

        Product product = productOpt.get();

        if (product.getQuantity() < request.getQuantity()) {
            return false;
        }

        Optional<CartItem> existingCartItemOpt =
                cartItemRepository.findByUserAndProduct(user, product);

        if (existingCartItemOpt.isPresent()) {

            CartItem existingCartItem = existingCartItemOpt.get();

            existingCartItem.setQuantity(
                    existingCartItem.getQuantity() + request.getQuantity()
            );

            existingCartItem.setPrice(
                    BigDecimal.valueOf(product.getPrice() * existingCartItem.getQuantity())
            );

            cartItemRepository.save(existingCartItem);

        } else {

            CartItem cartItem = new CartItem();

            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getQuantity());

            cartItem.setPrice(
                    BigDecimal.valueOf(product.getPrice() * request.getQuantity())
            );

            cartItemRepository.save(cartItem);
        }

        return true;
    }

    @Override
    public boolean deleteItemFromCart(Long productId) {

        User user = getLoggedInUser();

        Optional<Product> productOpt =
                productRepository.findById(productId);

        if (productOpt.isEmpty()) {
            return false;
        }

        Product product = productOpt.get();

        Optional<CartItem> cartItem =
                cartItemRepository.findByUserAndProduct(user, product);

        if (cartItem.isEmpty()) {
            return false;
        }

        cartItemRepository.delete(cartItem.get());

        return true;
    }

    @Override
    public List<CartItem> getCartItems() {

        User user = getLoggedInUser();

        return cartItemRepository.findByUser(user);
    }

    private User getLoggedInUser() {

        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}