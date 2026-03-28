package com.skillswap.service;

import com.skillswap.dto.CreateSwapRequestDTO;
import com.skillswap.dto.SwapRequestDTO;
import com.skillswap.entity.Skill;
import com.skillswap.entity.SwapRequest;
import com.skillswap.entity.SwapStatus;
import com.skillswap.entity.User;
import com.skillswap.exception.BadRequestException;
import com.skillswap.exception.ForbiddenException;
import com.skillswap.exception.ResourceNotFoundException;
import com.skillswap.exception.UnauthorizedException;
import com.skillswap.repository.SkillRepository;
import com.skillswap.repository.SwapRequestRepository;
import com.skillswap.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SwapRequestService {

    private final SwapRequestRepository swapRequestRepository;
    private final SkillRepository skillRepository;
    private final UserService userService;

    @Transactional
    public SwapRequestDTO send(CreateSwapRequestDTO dto) {
        User sender = userService.requireCurrentUser();
        User receiver = userService.requireUserById(dto.getReceiverId());
        if (receiver.getId().equals(sender.getId())) {
            throw new BadRequestException("Cannot send a swap request to yourself");
        }
        Skill offered = skillRepository.findById(dto.getOfferedSkillId())
                .orElseThrow(() -> new ResourceNotFoundException("Offered skill not found"));
        Skill requested = skillRepository.findById(dto.getRequestedSkillId())
                .orElseThrow(() -> new ResourceNotFoundException("Requested skill not found"));

        SwapRequest sr = SwapRequest.builder()
                .sender(sender)
                .receiver(receiver)
                .offeredSkill(offered)
                .requestedSkill(requested)
                .status(SwapStatus.PENDING)
                .message(dto.getMessage())
                .build();
        sr = swapRequestRepository.save(sr);
        return toDto(sr);
    }

    @Transactional
    public SwapRequestDTO accept(Long id) {
        SwapRequest sr = swapRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Swap request not found"));
        User current = userService.requireCurrentUser();
        if (!sr.getReceiver().getId().equals(current.getId())) {
            throw new UnauthorizedException("Only the receiver can accept this request");
        }
        if (sr.getStatus() != SwapStatus.PENDING) {
            throw new BadRequestException("Request is not pending");
        }
        sr.setStatus(SwapStatus.ACCEPTED);
        sr = swapRequestRepository.save(sr);
        return toDto(sr);
    }

    @Transactional
    public SwapRequestDTO reject(Long id) {
        SwapRequest sr = swapRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Swap request not found"));
        User current = userService.requireCurrentUser();
        if (!sr.getReceiver().getId().equals(current.getId())) {
            throw new ForbiddenException("Only the receiver can reject this request");
        }
        if (sr.getStatus() != SwapStatus.PENDING) {
            throw new BadRequestException("Request is not pending");
        }
        sr.setStatus(SwapStatus.REJECTED);
        sr = swapRequestRepository.save(sr);
        return toDto(sr);
    }

    @Transactional(readOnly = true)
    public List<SwapRequestDTO> listMine() {
        User current = userService.requireCurrentUser();
        return swapRequestRepository.findBySenderOrReceiverOrderByCreatedAtDesc(current, current).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private SwapRequestDTO toDto(SwapRequest sr) {
        return SwapRequestDTO.builder()
                .id(sr.getId())
                .sender(DtoMapper.toUserDto(sr.getSender()))
                .receiver(DtoMapper.toUserDto(sr.getReceiver()))
                .offeredSkill(DtoMapper.toSkillDto(sr.getOfferedSkill()))
                .requestedSkill(DtoMapper.toSkillDto(sr.getRequestedSkill()))
                .status(sr.getStatus())
                .message(sr.getMessage())
                .createdAt(sr.getCreatedAt())
                .build();
    }
}
