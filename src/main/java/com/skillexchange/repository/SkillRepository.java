package com.skillexchange.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skillexchange.model.Skill;

public interface SkillRepository extends JpaRepository<Skill, Long> {
}