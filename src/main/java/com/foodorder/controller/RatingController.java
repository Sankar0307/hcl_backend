package com.foodorder.controller;

import com.foodorder.dto.RatingRequest;
import com.foodorder.entity.Rating;
import com.foodorder.service.AuthService;
import com.foodorder.service.RatingService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    private Long requireUserId(HttpServletRequest request) {
        Long userId = AuthService.getSessionUserId(request);
        if (userId == null) throw new RuntimeException("Unauthorized: Please login");
        return userId;
    }

    @PostMapping("/rating")
    public ResponseEntity<Rating> submitRating(
            @Valid @RequestBody RatingRequest request,
            HttpServletRequest httpRequest) {
        Long userId = requireUserId(httpRequest);
        return ResponseEntity.status(201).body(ratingService.submitRating(userId, request));
    }

    @GetMapping("/restaurant/{id}/rating")
    public ResponseEntity<List<Rating>> getRestaurantRatings(@PathVariable Long id) {
        return ResponseEntity.ok(ratingService.getRatingsByRestaurant(id));
    }
}
