package com.skillswap.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {

    private Long id;
    private UserDTO reviewer;
    private UserDTO reviewedUser;
    private Integer rating;
    private String comment;
    private Instant createdAt;
}
