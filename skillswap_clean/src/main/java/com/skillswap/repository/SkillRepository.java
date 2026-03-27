package com.skillswap.repository;

import com.skillswap.model.Skill;
import com.skillswap.model.SkillType;
import com.skillswap.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findByUserAndType(User user, SkillType type);
    List<Skill> findByUser(User user);
}
