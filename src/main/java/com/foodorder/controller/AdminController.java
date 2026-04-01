package com.foodorder.controller;

import com.foodorder.dto.MenuItemRequest;
import com.foodorder.dto.RestaurantRequest;
import com.foodorder.entity.MenuItem;
import com.foodorder.entity.Order;
import com.foodorder.entity.Restaurant;
import com.foodorder.service.AdminService;
import com.foodorder.service.AuthService;
import com.foodorder.service.OrderService;
import com.foodorder.dto.OrderResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.foodorder.exception.UnauthorizedAccessException;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;
    private final AuthService authService;
    private final OrderService orderService;

    private void requireAdmin(HttpServletRequest request) {
        String role = AuthService.getSessionRole(request);
        if (!"ADMIN".equals(role)) {
            throw new UnauthorizedAccessException("Unauthorized: Admin access required");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<com.foodorder.dto.LoginResponse> login(
            @RequestBody com.foodorder.dto.LoginRequest request,
            HttpServletRequest httpRequest) {
        // Set role explicitly to invoke admin login logic
        request.setRole("ADMIN");
        return ResponseEntity.ok(authService.loginUser(request, httpRequest));
    }

    @PostMapping("/restaurants")
    public ResponseEntity<Restaurant> addRestaurant(
            @jakarta.validation.Valid @RequestBody RestaurantRequest request,
            HttpServletRequest httpRequest) {
        requireAdmin(httpRequest);
        return ResponseEntity.status(201).body(adminService.addRestaurant(request));
    }

    @PostMapping("/menu")
    public ResponseEntity<MenuItem> addMenuItem(
            @jakarta.validation.Valid @RequestBody MenuItemRequest request,
            HttpServletRequest httpRequest) {
        requireAdmin(httpRequest);
        return ResponseEntity.status(201).body(adminService.addMenuItem(request));
    }

    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders(HttpServletRequest request) {
        requireAdmin(request);
        return ResponseEntity.ok(orderService.getAllOrdersAdmin());
    }

    @PutMapping("/orders/{orderId}/status")
    public ResponseEntity<OrderResponse> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestParam Order.OrderStatus status,
            HttpServletRequest request) {
        requireAdmin(request);
        return ResponseEntity.ok(orderService.updateOrderStatusAdmin(orderId, status));
    }
}
