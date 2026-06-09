package com.ecommerce.project.Repository;

import com.ecommerce.project.model.CartItem;
import com.ecommerce.project.model.Product;
import com.ecommerce.project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByUser(User user);

    Optional<CartItem> findByUserAndProduct(User user, Product product);

    void deleteByUser(User user);

    Optional<CartItem> findByUserUserIdAndProductProductId(Long userId, Long productId);
    List<CartItem> findByUserUserId(Long userId);



    void deleteByUserUserId(Long userId);

}