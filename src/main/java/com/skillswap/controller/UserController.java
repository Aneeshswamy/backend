package com.skillswap.controller;

import com.skillswap.dto.UserDTO;
import com.skillswap.dto.UserUpdateDTO;
import com.skillswap.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public UserDTO getProfile() {
        return userService.getProfile();
    }

    @PutMapping("/profile")
    public UserDTO updateProfile(@Valid @RequestBody UserUpdateDTO dto) {
        return userService.updateProfile(dto);
    }

    @GetMapping("/{id}")
    public UserDTO getById(@PathVariable Long id) {
        return userService.getById(id);
    }
}
