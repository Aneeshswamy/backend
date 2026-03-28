package com.skillswap.repository;

import com.skillswap.entity.SkillType;
import com.skillswap.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    @Query("""
            SELECT DISTINCT u FROM User u
            WHERE u.id <> :currentUserId
            AND EXISTS (
                SELECT 1 FROM UserSkill usWant
                WHERE usWant.user = u AND usWant.type = :wantedType
                AND usWant.skill.id IN :offeredByCurrent
            )
            AND EXISTS (
                SELECT 1 FROM UserSkill usOffer
                WHERE usOffer.user = u AND usOffer.type = :offeredType
                AND usOffer.skill.id IN :wantedByCurrent
            )
            """)
    List<User> findReciprocalMatches(
            @Param("currentUserId") Long currentUserId,
            @Param("offeredByCurrent") List<Long> offeredByCurrent,
            @Param("wantedByCurrent") List<Long> wantedByCurrent,
            @Param("wantedType") SkillType wantedType,
            @Param("offeredType") SkillType offeredType);
}
