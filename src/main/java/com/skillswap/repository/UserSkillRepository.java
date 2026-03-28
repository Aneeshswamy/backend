package com.skillswap.repository;

import com.skillswap.entity.SkillType;
import com.skillswap.entity.User;
import com.skillswap.entity.UserSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserSkillRepository extends JpaRepository<UserSkill, Long> {

    List<UserSkill> findByUser(User user);

    List<UserSkill> findByUserAndType(User user, SkillType type);

    Optional<UserSkill> findByUserAndSkillIdAndType(User user, Long skillId, SkillType type);

    boolean existsByUserAndSkillIdAndType(User user, Long skillId, SkillType type);
}
