
package com.resume.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.Model.Skill;
import com.resume.Model.Resume;
import com.resume.Repository.SkillRepository;

@Service
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    public Skill saveSkill(Skill skill) {
        return skillRepository.save(skill);
    }

    public List<Skill> getSkillsByResume(Resume resume) {
        return skillRepository.findByResume(resume);
    }

    // Get Skill By ID for Editing
    public Skill getSkillById(int id) {
        return skillRepository.findById(id).orElse(null);
    }

    public void deleteSkill(int id) {
        skillRepository.deleteById(id);
    }

    public void deleteByResume(Resume resume) {
        skillRepository.deleteByResume(resume);
    }
}
