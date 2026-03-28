package com.skillswap.dto;

import com.skillswap.entity.SkillType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MyUserSkillDTO {

    private Long skillId;
    private String skillName;
    private SkillType type;
}
