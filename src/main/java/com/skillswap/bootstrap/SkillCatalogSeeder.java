package com.skillswap.bootstrap;

import com.skillswap.entity.Skill;
import com.skillswap.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SkillCatalogSeeder implements CommandLineRunner {

    private final SkillRepository skillRepository;

    @Override
    public void run(String... args) {
        if (skillRepository.count() > 0) {
            return;
        }
        String[][] rows = {
                {"React & TypeScript", "Component architecture, hooks, and scalable front-end systems."},
                {"Python & Automation", "Scripts, APIs, and data workflows for makers and analysts."},
                {"UX & Product Design", "Research, prototyping, and design systems that ship."},
                {"Portrait Photography", "Lighting, direction, and editorial post-processing."},
                {"Yoga & Mobility", "Breath-led flows and sustainable movement for busy schedules."},
                {"Artisan Bread & Pastry", "Sourdough, lamination, and kitchen science."},
                {"Jazz Piano", "Harmony, improvisation, and ensemble communication."},
                {"Woodworking & Joinery", "Hand tools, precision cuts, and furniture-grade finishing."},
                {"Public Speaking", "Story structure, presence, and live audience energy."},
                {"Spanish Conversation", "Fluency drills, culture, and real-world dialogues."},
        };
        for (String[] row : rows) {
            skillRepository.save(Skill.builder()
                    .skillName(row[0])
                    .description(row[1])
                    .build());
        }
    }
}
