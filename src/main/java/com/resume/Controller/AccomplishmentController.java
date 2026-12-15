package com.resume.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import com.resume.Model.Accomplishment;
import com.resume.Model.Resume;
import com.resume.Model.User;
import com.resume.Service.AccomplishmentService;
import com.resume.Service.ResumeService;

@Controller
public class AccomplishmentController {

    @Autowired
    private AccomplishmentService accomplishmentService;

    @Autowired
    private ResumeService resumeService;

    @GetMapping("/resume/{resumeId}/accomplishments")
    public String showAccomplishments(@PathVariable int resumeId,
                                      Model model,
                                      HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);

        if (resume == null || resume.getUser().getUserId() != user.getUserId()) {
            return "redirect:/my-resumes";
        }

        model.addAttribute("resume", resume);
        model.addAttribute("accomplishment", new Accomplishment());
        model.addAttribute("accomplishmentList",
                accomplishmentService.getAccomplishmentsByResume(resume));

        return "accomplishment/accomplishments";
    }

    @GetMapping("/resume/{resumeId}/accomplishments/edit/{accomplishmentId}")
    public String editAccomplishment(@PathVariable int resumeId,
                                     @PathVariable int accomplishmentId,
                                     Model model,
                                     HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);
        Accomplishment accomplishment =
                accomplishmentService.getAccomplishmentById(accomplishmentId);

        if (resume == null || resume.getUser().getUserId() != user.getUserId()
                || accomplishment == null
                || accomplishment.getResume().getResumeId() != resumeId) {
            return "redirect:/my-resumes";
        }

        model.addAttribute("resume", resume);
        model.addAttribute("accomplishment", accomplishment);
        model.addAttribute("accomplishmentList",
                accomplishmentService.getAccomplishmentsByResume(resume));

        return "accomplishment/accomplishments";
    }

    @PostMapping("/resume/{resumeId}/accomplishments/save")
    public String saveAccomplishment(@PathVariable int resumeId,
                                     @ModelAttribute Accomplishment accomplishment,
                                     HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);

        if (resume == null || resume.getUser().getUserId() != user.getUserId()) {
            return "redirect:/my-resumes";
        }

        if (accomplishment.getAccomplishmentId() > 0) {

            Accomplishment existing =
                    accomplishmentService.getAccomplishmentById(
                            accomplishment.getAccomplishmentId());

            if (existing == null
                    || existing.getResume().getResumeId() != resumeId) {
                return "redirect:/my-resumes";
            }

            existing.setAccomplishmentTitle(
                    accomplishment.getAccomplishmentTitle());

            existing.setAccomplishmentDescription(
                    accomplishment.getAccomplishmentDescription());

            accomplishmentService.saveAccomplishment(existing);

        } else {

            accomplishment.setResume(resume);
            accomplishmentService.saveAccomplishment(accomplishment);
        }

        return "redirect:/resume/" + resumeId + "/accomplishments";
    }

    @PostMapping("/resume/{resumeId}/accomplishments/delete/{accomplishmentId}")
    public String deleteAccomplishment(@PathVariable int resumeId,
                                       @PathVariable int accomplishmentId,
                                       HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);
        Accomplishment accomplishment =
                accomplishmentService.getAccomplishmentById(accomplishmentId);

        if (resume == null || resume.getUser().getUserId() != user.getUserId()
                || accomplishment == null
                || accomplishment.getResume().getResumeId() != resumeId) {
            return "redirect:/my-resumes";
        }

        accomplishmentService.deleteAccomplishment(accomplishmentId);

        return "redirect:/resume/" + resumeId + "/accomplishments";
    }
}