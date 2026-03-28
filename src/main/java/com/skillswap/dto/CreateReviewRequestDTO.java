package com.skillswap.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateReviewRequestDTO {

    @NotNull
    private Long reviewedUserId;

    @NotNull @Min(1) @Max(5)
    private Integer rating;

    @Size(max = 2000)
    private String comment;
}
