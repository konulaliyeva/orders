package com.example.oders.service;

import com.example.oders.dto.OrderItemDTO;
import com.example.oders.dto.OrderItemRequest;
import com.example.oders.dto.OrderResponseDTO;
import com.example.oders.model.Order;
import com.example.oders.model.OrderItem;
import com.example.oders.model.Product;
import com.example.oders.model.User;
import com.example.oders.repository.OrdersRepository;
import com.example.oders.repository.ProductRepository;
import com.example.oders.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrdersRepository ordersRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;


    @Transactional
    public Order createOrder(String email, List<OrderItemRequest> orderItemRequests) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setOrderItems(new ArrayList<>());

        double totalPrice = 0;

        for (OrderItemRequest request : orderItemRequests) {
            Product product = productRepository.findById(request.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(request.getQuantity());

            item.setOrder(order);
            order.getOrderItems().add(item);

            totalPrice += product.getPrice() * request.getQuantity();
        }

        order.setPrice(totalPrice);
        order.setProductName(order.getOrderItems().get(0).getProduct().getProductName());

        return ordersRepository.save(order);
    }
    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getUserOrders(String email) {
        List<Order> orders = ordersRepository.findAllByEmailWithDetails(email);

        return orders.stream().map(order -> {
            List<OrderItemDTO> itemDTOs = new ArrayList<>();

            if (order.getOrderItems() != null) {
                itemDTOs = order.getOrderItems().stream()
                        .map(item -> new OrderItemDTO(
                                item.getProduct() != null ? item.getProduct().getProductName() : "Naməlum məhsul",
                                item.getQuantity()
                        )).toList();
            }

            return new OrderResponseDTO(
                    order.getId(),
                    order.getProductName(),
                    order.getPrice(),
                    itemDTOs
            );
        }).toList();
    }}
