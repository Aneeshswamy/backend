package com.skillswap.repository;

import com.skillswap.entity.SwapRequest;
import com.skillswap.entity.SwapStatus;
import com.skillswap.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SwapRequestRepository extends JpaRepository<SwapRequest, Long> {

    List<SwapRequest> findBySenderOrReceiverOrderByCreatedAtDesc(User sender, User receiver);

    List<SwapRequest> findByStatus(SwapStatus status);
}
