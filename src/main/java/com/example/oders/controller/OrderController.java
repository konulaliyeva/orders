package com.example.oders.controller;

import com.example.oders.dto.OrderItemRequest;
import com.example.oders.dto.OrderResponseDTO;
import com.example.oders.model.Order;
import com.example.oders.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/{email}")
    public ResponseEntity<?> createOrder(@PathVariable("email") String email, @RequestBody List<OrderItemRequest> items) {
        Order createdOrder = orderService.createOrder(email, items);

        return ResponseEntity.ok(Map.of(
                "message", "Sifariş uğurla yaradıldı!",
                "orderId", createdOrder.getId(),
                "totalPrice", createdOrder.getPrice()
        ));
    }
    @GetMapping("/{email}")
    public ResponseEntity<List<OrderResponseDTO>> getOrders(@PathVariable String email) {
        List<OrderResponseDTO> orders = orderService.getUserOrders(email);
        return ResponseEntity.ok(orders);
    }
}
