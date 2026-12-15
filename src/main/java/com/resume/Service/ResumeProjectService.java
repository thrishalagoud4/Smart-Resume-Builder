
package com.resume.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.Model.Resume;
import com.resume.Model.ResumeProject;
import com.resume.Repository.ResumeProjectRepository;

@Service
public class ResumeProjectService {

    @Autowired
    private ResumeProjectRepository resumeProjectRepository;

    public ResumeProject saveProject(ResumeProject project) {
        return resumeProjectRepository.save(project);
    }

    public List<ResumeProject> getProjectsByResume(Resume resume) {
        return resumeProjectRepository.findByResume(resume);
    }

    public void deleteProject(int id) {
        resumeProjectRepository.deleteById(id);
    }

    public void deleteByResume(Resume resume) {
        resumeProjectRepository.deleteByResume(resume);
    }
    public ResumeProject getProjectById(int id) {
        return resumeProjectRepository.findById(id).orElse(null);
    }
}
