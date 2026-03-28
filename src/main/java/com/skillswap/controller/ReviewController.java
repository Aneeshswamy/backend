package com.skillswap.controller;

import com.skillswap.dto.CreateReviewRequestDTO;
import com.skillswap.dto.ReviewDTO;
import com.skillswap.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/add")
    public ResponseEntity<ReviewDTO> add(@Valid @RequestBody CreateReviewRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.add(dto));
    }

    @GetMapping("/feed")
    public Page<ReviewDTO> feed(@PageableDefault(size = 20) Pageable pageable) {
        return reviewService.recentFeed(pageable);
    }

    @GetMapping("/{userId}")
    public Page<ReviewDTO> listForUser(
            @PathVariable Long userId,
            @PageableDefault(size = 20) Pageable pageable
    ) {
        return reviewService.findByReviewedUser(userId, pageable);
    }
}
