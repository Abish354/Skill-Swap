package com.skillswap.service;

import com.skillswap.model.Skill;
import com.skillswap.model.SkillType;
import com.skillswap.model.User;
import com.skillswap.repository.SkillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Transactional
    public Skill addSkill(User user, String name, String category,
                          String description, SkillType type, String level) {
        Skill skill = new Skill();
        skill.setUser(user);
        skill.setName(name);
        skill.setCategory(category);
        skill.setDescription(description);
        skill.setType(type);
        skill.setLevel(level);
        return skillRepository.save(skill);
    }

    @Transactional
    public void deleteSkill(Long skillId, User user) {
        Optional<Skill> opt = skillRepository.findById(skillId);
        opt.ifPresent(s -> {
            if (s.getUser().getId().equals(user.getId())) skillRepository.delete(s);
        });
    }

    public List<String> getCategories() {
        return List.of("Technology","Design","Languages","Music","Business",
            "Health & Fitness","Arts & Crafts","Cooking","Photography",
            "Writing","Sports","Education","Finance","Marketing","Other");
    }
}
