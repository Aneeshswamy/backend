package com.skillswap.controller;

import com.skillswap.dto.UserDTO;
import com.skillswap.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @GetMapping("/find")
    public List<UserDTO> find() {
        return matchService.findMatchesForCurrentUser();
    }
}
