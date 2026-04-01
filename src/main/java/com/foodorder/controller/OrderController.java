package com.foodorder.controller;

import com.foodorder.dto.OrderResponse;
import com.foodorder.service.AuthService;
import com.foodorder.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    private Long requireUserId(HttpServletRequest request) {
        Long userId = AuthService.getSessionUserId(request);
        if (userId == null) throw new RuntimeException("Unauthorized: Please login");
        return userId;
    }

    @PostMapping("/place")
    public ResponseEntity<OrderResponse> placeOrder(HttpServletRequest request) {
        Long userId = requireUserId(request);
        return ResponseEntity.status(201).body(orderService.placeOrder(userId));
    }

    @PutMapping("/cancel/{orderId}")
    public ResponseEntity<OrderResponse> cancelOrder(
            @PathVariable Long orderId,
            HttpServletRequest request) {
        Long userId = requireUserId(request);
        return ResponseEntity.ok(orderService.cancelOrder(userId, orderId));
    }

    @GetMapping("/history")
    public ResponseEntity<List<OrderResponse>> getOrderHistory(HttpServletRequest request) {
        Long userId = requireUserId(request);
        return ResponseEntity.ok(orderService.getOrderHistory(userId));
    }
}
