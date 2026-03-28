package com.skillswap.controller;

import com.skillswap.dto.CreateSwapRequestDTO;
import com.skillswap.dto.SwapRequestDTO;
import com.skillswap.service.SwapRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@RequiredArgsConstructor
public class SwapRequestController {

    private final SwapRequestService swapRequestService;

    @PostMapping("/send")
    public ResponseEntity<SwapRequestDTO> send(@Valid @RequestBody CreateSwapRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(swapRequestService.send(dto));
    }

    @PutMapping("/{id}/accept")
    public SwapRequestDTO accept(@PathVariable Long id) {
        return swapRequestService.accept(id);
    }

    @PutMapping("/{id}/reject")
    public SwapRequestDTO reject(@PathVariable Long id) {
        return swapRequestService.reject(id);
    }

    @GetMapping("/my")
    public List<SwapRequestDTO> my() {
        return swapRequestService.listMine();
    }
}
