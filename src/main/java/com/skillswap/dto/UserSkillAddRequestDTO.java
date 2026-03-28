package com.skillswap.dto;

import com.skillswap.entity.SkillType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserSkillAddRequestDTO {

    @NotNull
    private Long skillId;

    @NotNull
    private SkillType type;
}
