package com.skillswap.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateDTO {

    @Size(max = 200)
    private String name;

    @Size(max = 200)
    private String location;

    @Size(max = 2000)
    private String bio;
}
