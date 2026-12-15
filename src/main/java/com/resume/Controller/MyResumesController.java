
package com.resume.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.resume.Model.User;
import com.resume.Service.ResumeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MyResumesController {

    @Autowired
    private ResumeService resumeService;

    @GetMapping("/my-resumes")
    public String myResumes(HttpSession session, Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("resumeList",
                resumeService.getUserResumes(user));

        return "resume/my-resumes";
    }

    @PostMapping("/resume/delete/{resumeId}")
    public String deleteResume(@PathVariable int resumeId,
                               HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        boolean deleted = resumeService.deleteResume(resumeId, user);

        return "redirect:/my-resumes";
    }
}
