package com.foodorder.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RestaurantRequest {
    
    @NotBlank(message = "Name cannot be empty")
    private String name;
    
    private String description;
    
    @NotBlank(message = "Address required")
    private String address;
    
    private String cuisine;
    private String imageUrl;
}
