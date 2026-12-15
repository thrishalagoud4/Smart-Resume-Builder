
package com.resume.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.Model.Experience;
import com.resume.Model.Resume;
import com.resume.Repository.ExperienceRepository;

@Service
public class ExperienceService {

    @Autowired
    private ExperienceRepository experienceRepository;

    public Experience saveExperience(Experience experience) {
        return experienceRepository.save(experience);
    }

    public List<Experience> getExperienceByResume(Resume resume) {
        return experienceRepository.findByResume(resume);
    }

    public void deleteExperience(int id) {
        experienceRepository.deleteById(id);
    }

    public void deleteByResume(Resume resume) {
        experienceRepository.deleteByResume(resume);
    }
    public Experience getExperienceById(int id) {
        return experienceRepository.findById(id).orElse(null);
    }
}
