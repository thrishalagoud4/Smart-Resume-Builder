
package com.resume.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.resume.Model.Resume;
import com.resume.Model.User;
import com.resume.Service.ResumeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @GetMapping("/resume/create")
    public String showResumeForm(HttpSession session, Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("resume", new Resume());

        return "resume/personal-info";
    }

    @PostMapping("/resume/save")
    public String saveResume(
            @ModelAttribute("resume") Resume resume,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        // Update Existing Resume
        if (resume.getResumeId() > 0) {

            Resume existingResume =
                    resumeService.getResumeById(resume.getResumeId());

            if (existingResume == null ||
                existingResume.getUser().getUserId() != user.getUserId()) {

                return "redirect:/my-resumes";
            }

            existingResume.setFullName(resume.getFullName());
            existingResume.setEmail(resume.getEmail());
            existingResume.setPhone(resume.getPhone());
            existingResume.setAddress(resume.getAddress());
            existingResume.setCareerObjective(resume.getCareerObjective());
            existingResume.setLinkedIn(resume.getLinkedIn());
            existingResume.setGithub(resume.getGithub());

            resumeService.saveResume(existingResume);

            return "redirect:/resume/" +
                    existingResume.getResumeId() + "/preview";
        }

        // Create New Resume
        resume.setUser(user);

        Resume savedResume = resumeService.saveResume(resume);

        return "redirect:/resume/" +
                savedResume.getResumeId() + "/education";
    }

    // Edit Resume
    @GetMapping("/resume/edit/{id}")
    public String editResume(
            @PathVariable int id,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(id);

        if (resume == null ||
            resume.getUser().getUserId() != user.getUserId()) {

            return "redirect:/my-resumes";
        }

        model.addAttribute("resume", resume);

        return "resume/personal-info";
    }
}
