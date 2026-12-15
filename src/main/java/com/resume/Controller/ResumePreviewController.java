
package com.resume.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.resume.Model.User;
import com.resume.Model.Resume;

import com.resume.Service.ResumeService;
import com.resume.Service.EducationService;
import com.resume.Service.ExperienceService;
import com.resume.Service.SkillService;
import com.resume.Service.ResumeProjectService;
import com.resume.Service.CertificationService;
import com.resume.Service.AccomplishmentService;

@Controller
public class ResumePreviewController {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private EducationService educationService;

    @Autowired
    private ExperienceService experienceService;

    @Autowired
    private SkillService skillService;

    @Autowired
    private ResumeProjectService projectService;

    @Autowired
    private CertificationService certificationService;

    @Autowired
    private AccomplishmentService accomplishmentService;

    // Choose Resume Template
    @GetMapping("/resume/{resumeId}/choose-template")
    public String chooseTemplate(
            @PathVariable int resumeId,
            @SessionAttribute(value = "loggedInUser", required = false) User user,
            Model model) {

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);

        if (resume == null || resume.getUser() == null
                || resume.getUser().getUserId() != user.getUserId()) {
            return "redirect:/my-resumes";
        }

        model.addAttribute("resume", resume);

        return "resume/choose-template";
    }

    // Resume Preview
    @GetMapping("/resume/{resumeId}/preview")
    public String previewResume(
            @PathVariable int resumeId,
            @RequestParam(defaultValue = "1") int template,
            @SessionAttribute(value = "loggedInUser", required = false) User user,
            Model model) {

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);

        if (resume == null || resume.getUser() == null
                || resume.getUser().getUserId() != user.getUserId()) {
            return "redirect:/my-resumes";
        }

        // Resume details
        model.addAttribute("resume", resume);

        // Education details
        model.addAttribute("educationList",
                educationService.getEducationByResume(resume));

        // Experience details
        model.addAttribute("experienceList",
                experienceService.getExperienceByResume(resume));

        // Skills
        model.addAttribute("skillList",
                skillService.getSkillsByResume(resume));

        // Projects
        model.addAttribute("projectList",
                projectService.getProjectsByResume(resume));

        // Certifications
        model.addAttribute("certificationList",
                certificationService.getCertificationsByResume(resume));

        // Accomplishments
        model.addAttribute("accomplishmentList",
                accomplishmentService.getAccomplishmentsByResume(resume));

        // Select Resume Template
        switch (template) {

            case 1:
                return "resume/preview";

            case 2:
                return "resume/preview-modern";

            case 3:
                return "resume/preview-two-column";

            case 4:
                return "resume/preview-minimal";

            default:
                return "resume/preview";
        }
    }
}
