
package com.resume.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.Model.Education;
import com.resume.Model.Resume;
import com.resume.Repository.EducationRepository;

@Service
public class EducationService {

    @Autowired
    private EducationRepository educationRepository;

    public Education saveEducation(Education education) {
        return educationRepository.save(education);
    }

    public List<Education> getEducationByResume(Resume resume) {
        return educationRepository.findByResume(resume);
    }

    public void deleteEducation(int id) {
        educationRepository.deleteById(id);
    }

    public void deleteByResume(Resume resume) {
        educationRepository.deleteByResume(resume);
    }
    public Education getEducationById(int id) {
        return educationRepository.findById(id).orElse(null);
    }
}
