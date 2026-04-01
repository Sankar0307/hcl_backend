package com.foodorder.dto;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartResponse {
    private Long cartId;
    private List<CartItemResponse> items;
    private BigDecimal totalAmount;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CartItemResponse {
        private Long cartItemId;
        private Long menuItemId;
        private String menuItemName;
        private String menuItemImage;
        private BigDecimal price;
        private Integer quantity;
        private BigDecimal subtotal;
    }
}
