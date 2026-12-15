
package com.resume.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.resume.Model.JobMatchResult;
import com.resume.Model.Resume;
import com.resume.Model.User;
import com.resume.Model.Skill;

import com.resume.Service.JobMatcherService;
import com.resume.Service.ResumeService;
import com.resume.Service.EducationService;
import com.resume.Service.ExperienceService;
import com.resume.Service.SkillService;
import com.resume.Service.ResumeProjectService;

import jakarta.servlet.http.HttpSession;

@Controller
public class JobMatcherController {

    @Autowired
    private JobMatcherService jobMatcherService;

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


    // OPEN JOB MATCHER PAGE

    @GetMapping("/job-matcher")
    public String showJobMatcher(HttpSession session, Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("resumeList",
                resumeService.getUserResumes(user));

        return "job/job-matcher";
    }


    // ANALYZE JOB DESCRIPTION

    @PostMapping("/job-matcher/analyze")
    public String analyzeJob(
            @RequestParam int resumeId,
            @RequestParam String jobDescription,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        Resume resume = resumeService.getResumeById(resumeId);

        if (resume == null ||
                resume.getUser().getUserId() != user.getUserId()) {

            return "redirect:/job-matcher";
        }

        StringBuilder resumeText = new StringBuilder();

        resumeText.append(resume.getFullName()).append(" ");
        resumeText.append(resume.getCareerObjective()).append(" ");

        educationService.getEducationByResume(resume)
                .forEach(e -> resumeText.append(e.getDegree()).append(" ")
                        .append(e.getDescription()).append(" "));

        experienceService.getExperienceByResume(resume)
                .forEach(e -> resumeText.append(e.getJobTitle()).append(" ")
                        .append(e.getCompanyName()).append(" ")
                        .append(e.getJobDescription()).append(" "));

        skillService.getSkillsByResume(resume)
                .forEach(s -> resumeText.append(s.getSkillName()).append(" ")
                        .append(s.getSkillCategory()).append(" "));

        projectService.getProjectsByResume(resume)
                .forEach(p -> resumeText.append(p.getProjectTitle()).append(" ")
                        .append(p.getTechnologies()).append(" ")
                        .append(p.getProjectDescription()).append(" "));

        JobMatchResult result = jobMatcherService.analyzeJob(
                resumeText.toString(),
                jobDescription);

        model.addAttribute("result", result);
        model.addAttribute("resume", resume);
        model.addAttribute("jobDescription", jobDescription);

        return "job/job-result";
    }


    // ADD SELECTED SKILLS TO RESUME

    @PostMapping("/job-matcher/add-skills")
    public String addSelectedSkills(
            @RequestParam int resumeId,
            @RequestParam(required = false) List<String> selectedSkills,
            @RequestParam String proficiency,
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

        if (selectedSkills == null || selectedSkills.isEmpty()) {
            return "redirect:/resume/" + resumeId + "/skills";
        }

        for (String selectedSkill : selectedSkills) {

            boolean alreadyExists = skillService
                    .getSkillsByResume(resume)
                    .stream()
                    .anyMatch(existing ->
                            existing.getSkillName()
                                    .equalsIgnoreCase(selectedSkill));

            if (!alreadyExists) {

                Skill skill = new Skill();

                skill.setSkillName(selectedSkill);
                skill.setSkillCategory("Technical");
                skill.setProficiency(proficiency);
                skill.setResume(resume);

                skillService.saveSkill(skill);
            }
        }

        return "redirect:/resume/" + resumeId + "/skills";
    }

}
