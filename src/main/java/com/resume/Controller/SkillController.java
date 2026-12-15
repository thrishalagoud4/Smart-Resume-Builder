
package com.resume.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.resume.Model.Skill;
import com.resume.Model.Resume;
import com.resume.Model.User;
import com.resume.Service.SkillService;
import com.resume.Service.ResumeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class SkillController {

    @Autowired
    private SkillService skillService;

    @Autowired
    private ResumeService resumeService;

    // Show Skills Page
    @GetMapping("/resume/{resumeId}/skills")
    public String showSkillForm(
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

        model.addAttribute("skill", new Skill());
        model.addAttribute("resume", resume);
        model.addAttribute("skillList",
                skillService.getSkillsByResume(resume));

        return "skills/skills";
    }

    // Open Existing Skill for Editing
    @GetMapping("/resume/{resumeId}/skills/edit/{skillId}")
    public String editSkill(
            @PathVariable int resumeId,
            @PathVariable int skillId,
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

        Skill skill = skillService.getSkillById(skillId);

        if (skill == null ||
                skill.getResume().getResumeId() != resumeId) {
            return "redirect:/resume/" + resumeId + "/skills";
        }

        model.addAttribute("skill", skill);
        model.addAttribute("resume", resume);
        model.addAttribute("skillList",
                skillService.getSkillsByResume(resume));

        return "skills/skills";
    }

    // Save or Update Skill
    @PostMapping("/resume/{resumeId}/skills/save")
    public String saveSkill(
            @PathVariable int resumeId,
            @ModelAttribute("skill") Skill skill,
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

        if (skill.getSkillId() > 0) {

            Skill existingSkill =
                    skillService.getSkillById(skill.getSkillId());

            if (existingSkill == null ||
                    existingSkill.getResume().getResumeId() != resumeId) {
                return "redirect:/resume/" + resumeId + "/skills";
            }

            existingSkill.setSkillName(skill.getSkillName());
            existingSkill.setSkillCategory(skill.getSkillCategory());
            existingSkill.setProficiency(skill.getProficiency());

            skillService.saveSkill(existingSkill);

        } else {

            skill.setResume(resume);
            skillService.saveSkill(skill);
        }

        return "redirect:/resume/" + resumeId + "/skills";
    }
}
