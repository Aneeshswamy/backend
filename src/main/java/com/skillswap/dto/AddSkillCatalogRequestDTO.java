package com.skillswap.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddSkillCatalogRequestDTO {

    @NotBlank @Size(max = 200)
    private String skillName;

    @Size(max = 2000)
    private String description;
}
