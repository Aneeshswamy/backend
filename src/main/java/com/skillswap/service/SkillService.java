package com.skillswap.service;

import com.skillswap.dto.AddSkillCatalogRequestDTO;
import com.skillswap.dto.MyUserSkillDTO;
import com.skillswap.dto.SkillDTO;
import com.skillswap.dto.UserSkillAddRequestDTO;
import com.skillswap.entity.Skill;
import com.skillswap.entity.User;
import com.skillswap.entity.UserSkill;
import com.skillswap.exception.BadRequestException;
import com.skillswap.exception.ResourceNotFoundException;
import com.skillswap.repository.SkillRepository;
import com.skillswap.repository.UserSkillRepository;
import com.skillswap.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository skillRepository;
    private final UserSkillRepository userSkillRepository;
    private final UserService userService;

    @Transactional
    public SkillDTO addToCatalog(AddSkillCatalogRequestDTO dto) {
        skillRepository.findBySkillNameIgnoreCase(dto.getSkillName()).ifPresent(s -> {
            throw new BadRequestException("Skill with this name already exists");
        });
        Skill skill = Skill.builder()
                .skillName(dto.getSkillName())
                .description(dto.getDescription())
                .build();
        skill = skillRepository.save(skill);
        return DtoMapper.toSkillDto(skill);
    }

    @Transactional(readOnly = true)
    public List<SkillDTO> findAll() {
        return skillRepository.findAll().stream()
                .map(DtoMapper::toSkillDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<SkillDTO> search(String q, Pageable pageable) {
        if (q == null || q.isBlank()) {
            return skillRepository.findAll(pageable).map(DtoMapper::toSkillDto);
        }
        return skillRepository.findBySkillNameContainingIgnoreCase(q, pageable).map(DtoMapper::toSkillDto);
    }

    @Transactional(readOnly = true)
    public List<MyUserSkillDTO> listMySkills() {
        User user = userService.requireCurrentUser();
        return userSkillRepository.findByUser(user).stream()
                .map(us -> MyUserSkillDTO.builder()
                        .skillId(us.getSkill().getId())
                        .skillName(us.getSkill().getSkillName())
                        .type(us.getType())
                        .build())
                .collect(Collectors.toList());
    }

    @Transactional
    public void addUserSkill(UserSkillAddRequestDTO dto) {
        User user = userService.requireCurrentUser();
        Skill skill = skillRepository.findById(dto.getSkillId())
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found with id: " + dto.getSkillId()));
        if (userSkillRepository.existsByUserAndSkillIdAndType(user, dto.getSkillId(), dto.getType())) {
            throw new BadRequestException("This skill is already added for the given type");
        }
        UserSkill us = UserSkill.builder()
                .user(user)
                .skill(skill)
                .type(dto.getType())
                .build();
        userSkillRepository.save(us);
    }
}
