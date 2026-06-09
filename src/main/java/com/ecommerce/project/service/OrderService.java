package com.ecommerce.project.service;



import com.ecommerce.project.Repository.UserRepository;
import com.ecommerce.project.Repository.CartItemRepository;
import com.ecommerce.project.model.User;
import com.ecommerce.project.model.CartItem;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.ecommerce.project.Repository.CartItemRepository;
import com.ecommerce.project.Repository.OrderRepository;
import com.ecommerce.project.Repository.UserRepository;
import com.ecommerce.project.dto.OrderRequest;
import com.ecommerce.project.dto.OrderResponse;
import com.ecommerce.project.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;


    public OrderResponse createOrder(OrderRequest orderRequest) {
        Order order = new Order();
        updateOrderFromRequest(order,orderRequest);
        Order savedOrder = orderRepository.save(order);
        return mapToOrderResponse(savedOrder);

    }

    private OrderResponse mapToOrderResponse(Order savedOrder) {

        OrderResponse response = new OrderResponse();

        response.setOrderId(savedOrder.getOrderId());
        response.setOrderDate(savedOrder.getOrderDate());
        response.setTotalAmount(savedOrder.getTotalAmount());
        response.setOrderStatus(savedOrder.getOrderStatus());
        response.setPaymentMethod(savedOrder.getPaymentMethod());
        response.setShippingAddress(savedOrder.getShippingAddress());

        return response;
    }

    private void updateOrderFromRequest(Order order, OrderRequest orderRequest) {

        order.setOrderDate(orderRequest.getOrderDate());
        order.setTotalAmount(orderRequest.getTotalAmount());
        order.setOrderStatus(orderRequest.getOrderStatus());
        order.setPaymentMethod(orderRequest.getPaymentMethod());
        order.setShippingAddress(orderRequest.getShippingAddress());
    }


    public OrderResponse updateOrder(Long id, OrderRequest orderRequest) {

        return orderRepository.findById(id)
                .map(existingOrder -> {

                    updateOrderFromRequest(existingOrder, orderRequest);

                    Order savedOrder = orderRepository.save(existingOrder);

                    return mapToOrderResponse(savedOrder);
                })
                .orElseThrow(() ->
                        new RuntimeException("Order Not Found : " + id));
    }


    public List<OrderResponse> getAllOrders() {

        return orderRepository.findAll()
                .stream()
                .map(order -> mapToOrderResponse(order))
                .collect(Collectors.toList());
    }


    public OrderResponse getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order Not Found : " + id));

        return mapToOrderResponse(order);
    }

    public String deleteOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order Not Found : " + id));

        orderRepository.delete(order);

        return "Order with id " + id + " deleted successfully";
    }

    public OrderResponse placeOrder(Long userId, OrderRequest orderRequest) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found : " + userId));

        List<CartItem> cartItems = cartItemRepository.findByUserUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double totalAmount = 0.0;

        for (CartItem cartItem : cartItems) {
            totalAmount = totalAmount + cartItem.getPrice().doubleValue();
        }

        Order order = new Order();

        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(totalAmount);
        order.setOrderStatus("PLACED");
        order.setPaymentMethod(orderRequest.getPaymentMethod());
        order.setShippingAddress(orderRequest.getShippingAddress());

        Order savedOrder = orderRepository.save(order);

        cartItemRepository.deleteAll(cartItems);

        return mapToOrderResponse(savedOrder);
    }
}
