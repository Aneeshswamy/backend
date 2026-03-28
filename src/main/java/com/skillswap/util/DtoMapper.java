package com.skillswap.util;

import com.skillswap.dto.SkillDTO;
import com.skillswap.dto.UserDTO;
import com.skillswap.entity.Skill;
import com.skillswap.entity.User;

public final class DtoMapper {

    private DtoMapper() {
    }

    public static UserDTO toUserDto(User user) {
        if (user == null) {
            return null;
        }
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .location(user.getLocation())
                .bio(user.getBio())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public static SkillDTO toSkillDto(Skill skill) {
        if (skill == null) {
            return null;
        }
        return SkillDTO.builder()
                .id(skill.getId())
                .skillName(skill.getSkillName())
                .description(skill.getDescription())
                .build();
    }
}
