package com.skillswap.dto;

import com.skillswap.entity.SwapStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SwapRequestDTO {

    private Long id;
    private UserDTO sender;
    private UserDTO receiver;
    private SkillDTO offeredSkill;
    private SkillDTO requestedSkill;
    private SwapStatus status;
    private String message;
    private Instant createdAt;
}
