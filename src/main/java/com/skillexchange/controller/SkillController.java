package com.skillexchange.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.skillexchange.model.Skill;
import com.skillexchange.repository.SkillRepository;

@RestController
@CrossOrigin("*")
@RequestMapping("/skills")
public class SkillController {

    @Autowired
    private SkillRepository repo;

    // ✅ Add Skill manually
    @PostMapping("/add")
    public Skill addSkill(@RequestBody Skill skill) {
        return repo.save(skill);
    }

    // ✅ Get all skills
    @GetMapping("/all")
    public List<Skill> getAllSkills() {
        return repo.findAll();
    }

    // 🔥 AUTO ADD DEFAULT SKILLS
    @GetMapping("/add-default")
    public String addDefaultSkills() {

        // Clear old data (optional)
        repo.deleteAll();

        Skill s1 = new Skill();
        s1.setName("Java");
        s1.setUserName("Rahul");

        Skill s2 = new Skill();
        s2.setName("Python");
        s2.setUserName("Anjali");

        Skill s3 = new Skill();
        s3.setName("React");
        s3.setUserName("Kiran");

        Skill s4 = new Skill();
        s4.setName("UI/UX Design");
        s4.setUserName("Sneha");

        Skill s5 = new Skill();
        s5.setName("Full Stack Developer");
        s5.setUserName("Arjun");

        repo.save(s1);
        repo.save(s2);
        repo.save(s3);
        repo.save(s4);
        repo.save(s5);

        return "Default Skills Added Successfully ✅";
    }
}