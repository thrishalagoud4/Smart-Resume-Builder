
package com.resume.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.resume.Model.Experience;
import com.resume.Model.Resume;
import com.resume.Model.User;
import com.resume.Service.ExperienceService;
import com.resume.Service.ResumeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ExperienceController {

    @Autowired
    private ExperienceService experienceService;

    @Autowired
    private ResumeService resumeService;

    @GetMapping("/resume/{resumeId}/experience")
    public String showExperienceForm(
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

        model.addAttribute("experience", new Experience());
        model.addAttribute("resume", resume);
        model.addAttribute("experienceList",
                experienceService.getExperienceByResume(resume));

        return "experience/experience";
    }

    // Edit Experience
    @GetMapping("/resume/{resumeId}/experience/edit/{experienceId}")
    public String editExperience(
            @PathVariable int resumeId,
            @PathVariable int experienceId,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);

        Experience experience =
                experienceService.getExperienceById(experienceId);

        if (resume == null ||
                resume.getUser().getUserId() != user.getUserId() ||
                experience == null ||
                experience.getResume().getResumeId() != resumeId) {

            return "redirect:/dashboard";
        }

        model.addAttribute("experience", experience);
        model.addAttribute("resume", resume);
        model.addAttribute("experienceList",
                experienceService.getExperienceByResume(resume));

        return "experience/experience";
    }

    @PostMapping("/resume/{resumeId}/experience/save")
    public String saveExperience(
            @PathVariable int resumeId,
            @ModelAttribute("experience") Experience experience,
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

        // Update existing experience
        if (experience.getExperienceId() > 0) {

            Experience existingExperience =
                    experienceService.getExperienceById(
                            experience.getExperienceId());

            if (existingExperience == null ||
                    existingExperience.getResume().getResumeId() != resumeId) {
                return "redirect:/resume/" + resumeId + "/experience";
            }

            existingExperience.setJobTitle(experience.getJobTitle());
            existingExperience.setCompanyName(experience.getCompanyName());
            existingExperience.setEmploymentType(experience.getEmploymentType());
            existingExperience.setLocation(experience.getLocation());
            existingExperience.setStartDate(experience.getStartDate());
            existingExperience.setEndDate(experience.getEndDate());
            existingExperience.setJobDescription(experience.getJobDescription());

            experienceService.saveExperience(existingExperience);

        } else {
            // Add new experience
            experience.setResume(resume);
            experienceService.saveExperience(experience);
        }

        return "redirect:/resume/" + resumeId + "/experience";
    }
}
