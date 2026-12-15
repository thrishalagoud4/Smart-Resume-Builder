
package com.resume.Service;

import java.util.List;



import com.resume.Service.AccomplishmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.resume.Model.Resume;
import com.resume.Model.User;
import com.resume.Repository.ResumeRepository;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private EducationService educationService;

    @Autowired
    private ExperienceService experienceService;

    @Autowired
    private SkillService skillService;

    @Autowired
    private ResumeProjectService resumeProjectService;
    
    @Autowired
    private AccomplishmentService accomplishmentService;

    public Resume saveResume(Resume resume) {
        return resumeRepository.save(resume);
    }

    public List<Resume> getUserResumes(User user) {
        return resumeRepository.findByUser(user);
    }

    public Resume getResumeById(int id) {
        return resumeRepository.findById(id).orElse(null);
    }

    @Transactional
    public boolean deleteResume(int id, User user) {

        Resume resume = getResumeById(id);

        if (resume == null ||
            resume.getUser().getUserId() != user.getUserId()) {
            return false;
        }

        educationService.deleteByResume(resume);
        experienceService.deleteByResume(resume);
        skillService.deleteByResume(resume);
        resumeProjectService.deleteByResume(resume);

        resumeRepository.delete(resume);
        accomplishmentService.deleteByResume(resume);

        return true;
    }
}
