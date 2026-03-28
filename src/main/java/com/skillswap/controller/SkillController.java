package com.skillswap.controller;

import com.skillswap.dto.AddSkillCatalogRequestDTO;
import com.skillswap.dto.MyUserSkillDTO;
import com.skillswap.dto.SkillDTO;
import com.skillswap.dto.UserSkillAddRequestDTO;
import com.skillswap.service.SkillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
public class SkillController {

    private final SkillService skillService;

    @PostMapping("/add")
    public ResponseEntity<SkillDTO> add(@Valid @RequestBody AddSkillCatalogRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(skillService.addToCatalog(dto));
    }

    @GetMapping("/all")
    public List<SkillDTO> all() {
        return skillService.findAll();
    }

    @GetMapping("/search")
    public List<SkillDTO> search(@RequestParam(required = false) String q) {
        if (q == null || q.isBlank()) {
            return skillService.findAll();
        }
        return skillService.search(q, PageRequest.of(0, 500)).getContent();
    }

    @GetMapping("/user/mine")
    public List<MyUserSkillDTO> mySkills() {
        return skillService.listMySkills();
    }

    @PostMapping("/user/add")
    public ResponseEntity<Void> addUserSkill(@Valid @RequestBody UserSkillAddRequestDTO dto) {
        skillService.addUserSkill(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
