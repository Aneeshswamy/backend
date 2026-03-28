package com.skillswap.service;

import com.skillswap.dto.UserDTO;
import com.skillswap.entity.SkillType;
import com.skillswap.entity.User;
import com.skillswap.repository.UserRepository;
import com.skillswap.repository.UserSkillRepository;
import com.skillswap.util.DtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final UserRepository userRepository;
    private final UserSkillRepository userSkillRepository;
    private final UserService userService;

    /**
     * Users B where B wants at least one skill A offers AND B offers at least one skill A wants.
     */
    @Transactional(readOnly = true)
    public List<UserDTO> findMatchesForCurrentUser() {
        User current = userService.requireCurrentUser();
        List<Long> offeredIds = userSkillRepository.findByUserAndType(current, SkillType.OFFERED).stream()
                .map(us -> us.getSkill().getId())
                .collect(Collectors.toList());
        List<Long> wantedIds = userSkillRepository.findByUserAndType(current, SkillType.WANTED).stream()
                .map(us -> us.getSkill().getId())
                .collect(Collectors.toList());
        if (offeredIds.isEmpty() || wantedIds.isEmpty()) {
            return Collections.emptyList();
        }
        return userRepository.findReciprocalMatches(
                        current.getId(),
                        offeredIds,
                        wantedIds,
                        SkillType.WANTED,
                        SkillType.OFFERED
                ).stream()
                .map(DtoMapper::toUserDto)
                .collect(Collectors.toList());
    }
}
