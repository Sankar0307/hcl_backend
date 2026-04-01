package com.foodorder.controller;

import com.foodorder.dto.CartItemRequest;
import com.foodorder.dto.CartResponse;
import com.foodorder.service.AuthService;
import com.foodorder.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    private Long requireUserId(HttpServletRequest request) {
        Long userId = AuthService.getSessionUserId(request);
        if (userId == null) throw new RuntimeException("Unauthorized: Please login");
        return userId;
    }

    @GetMapping
    public ResponseEntity<CartResponse> getCart(HttpServletRequest request) {
        Long userId = requireUserId(request);
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @PostMapping("/add")
    public ResponseEntity<CartResponse> addToCart(
            @Valid @RequestBody CartItemRequest cartItemRequest,
            HttpServletRequest request) {
        Long userId = requireUserId(request);
        return ResponseEntity.ok(cartService.addToCart(userId, cartItemRequest));
    }

    @PutMapping("/update")
    public ResponseEntity<CartResponse> updateCartItem(
            @RequestParam Long cartItemId,
            @RequestParam Integer quantity,
            HttpServletRequest request) {
        Long userId = requireUserId(request);
        return ResponseEntity.ok(cartService.updateCartItem(userId, cartItemId, quantity));
    }

    @DeleteMapping("/remove/{cartItemId}")
    public ResponseEntity<CartResponse> removeFromCart(
            @PathVariable Long cartItemId,
            HttpServletRequest request) {
        Long userId = requireUserId(request);
        return ResponseEntity.ok(cartService.removeFromCart(userId, cartItemId));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Map<String, String>> clearCart(HttpServletRequest request) {
        Long userId = requireUserId(request);
        cartService.clearCart(userId);
        return ResponseEntity.ok(Map.of("message", "Cart cleared"));
    }
}
