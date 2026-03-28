package com.skillswap.repository;

import com.skillswap.entity.Review;
import com.skillswap.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    Page<Review> findByReviewedUserOrderByCreatedAtDesc(User reviewedUser, Pageable pageable);

    Page<Review> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
