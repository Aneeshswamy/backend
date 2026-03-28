package com.skillswap.service;

import com.skillswap.dto.CreateReviewRequestDTO;
import com.skillswap.dto.ReviewDTO;
import com.skillswap.entity.Review;
import com.skillswap.entity.User;
import com.skillswap.exception.BadRequestException;
import com.skillswap.repository.ReviewRepository;
import com.skillswap.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserService userService;

    @Transactional
    public ReviewDTO add(CreateReviewRequestDTO dto) {
        User reviewer = userService.requireCurrentUser();
        User reviewed = userService.requireUserById(dto.getReviewedUserId());
        if (reviewer.getId().equals(reviewed.getId())) {
            throw new BadRequestException("Cannot review yourself");
        }
        Review r = Review.builder()
                .reviewer(reviewer)
                .reviewedUser(reviewed)
                .rating(dto.getRating())
                .comment(dto.getComment())
                .build();
        r = reviewRepository.save(r);
        return toDto(r);
    }

    @Transactional(readOnly = true)
    public Page<ReviewDTO> findByReviewedUser(Long userId, Pageable pageable) {
        User u = userService.requireUserById(userId);
        return reviewRepository.findByReviewedUserOrderByCreatedAtDesc(u, pageable).map(this::toDto);
    }

    @Transactional(readOnly = true)
    public Page<ReviewDTO> recentFeed(Pageable pageable) {
        return reviewRepository.findAllByOrderByCreatedAtDesc(pageable).map(this::toDto);
    }

    private ReviewDTO toDto(Review r) {
        return ReviewDTO.builder()
                .id(r.getId())
                .reviewer(DtoMapper.toUserDto(r.getReviewer()))
                .reviewedUser(DtoMapper.toUserDto(r.getReviewedUser()))
                .rating(r.getRating())
                .comment(r.getComment())
                .createdAt(r.getCreatedAt())
                .build();
    }
}
