
package com.resume.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.resume.Model.Education;
import com.resume.Model.Resume;
import com.resume.Model.User;
import com.resume.Service.EducationService;
import com.resume.Service.ResumeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class EducationController {

    @Autowired
    private EducationService educationService;

    @Autowired
    private ResumeService resumeService;

    @GetMapping("/resume/{resumeId}/education")
    public String showEducationForm(
            @PathVariable int resumeId,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);

        if (resume == null ||
                resume.getUser().getUserId() != user.getUserId()) {
            return "redirect:/dashboard";
        }

        model.addAttribute("education", new Education());
        model.addAttribute("resume", resume);
        model.addAttribute("educationList",
                educationService.getEducationByResume(resume));

        return "education/education";
    }

    // Edit Education
    @GetMapping("/resume/{resumeId}/education/edit/{educationId}")
    public String editEducation(
            @PathVariable int resumeId,
            @PathVariable int educationId,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);
        Education education =
                educationService.getEducationById(educationId);

        if (resume == null ||
                resume.getUser().getUserId() != user.getUserId() ||
                education == null ||
                education.getResume().getResumeId() != resumeId) {

            return "redirect:/dashboard";
        }

        model.addAttribute("education", education);
        model.addAttribute("resume", resume);
        model.addAttribute("educationList",
                educationService.getEducationByResume(resume));

        return "education/education";
    }

    @PostMapping("/resume/{resumeId}/education/save")
    public String saveEducation(
            @PathVariable int resumeId,
            @ModelAttribute("education") Education education,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);

        if (resume == null ||
                resume.getUser().getUserId() != user.getUserId()) {
            return "redirect:/dashboard";
        }

        // Update existing education
        if (education.getEducationId() > 0) {

            Education existingEducation =
                    educationService.getEducationById(
                            education.getEducationId());

            if (existingEducation == null ||
                    existingEducation.getResume().getResumeId() != resumeId) {
                return "redirect:/resume/" + resumeId + "/education";
            }

            existingEducation.setDegree(education.getDegree());
            existingEducation.setInstitution(education.getInstitution());
            existingEducation.setLocation(education.getLocation());
            existingEducation.setStartYear(education.getStartYear());
            existingEducation.setEndYear(education.getEndYear());
            existingEducation.setDescription(education.getDescription());

            educationService.saveEducation(existingEducation);

        } else {
            // Add new education
            education.setResume(resume);
            educationService.saveEducation(education);
        }

        return "redirect:/resume/" + resumeId + "/education";
    }
}
