package com.skillswap.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateSwapRequestDTO {

    @NotNull
    private Long receiverId;

    @NotNull
    private Long offeredSkillId;

    @NotNull
    private Long requestedSkillId;

    @Size(max = 2000)
    private String message;
}
