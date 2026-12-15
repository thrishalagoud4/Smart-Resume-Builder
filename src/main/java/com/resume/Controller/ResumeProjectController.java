
package com.resume.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.resume.Model.Resume;
import com.resume.Model.ResumeProject;
import com.resume.Model.User;
import com.resume.Service.ResumeService;
import com.resume.Service.ResumeProjectService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ResumeProjectController {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private ResumeProjectService projectService;

    @GetMapping("/resume/{resumeId}/projects")
    public String showProjects(@PathVariable int resumeId,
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

        model.addAttribute("resume", resume);
        model.addAttribute("project", new ResumeProject());
        model.addAttribute("projectList",
                projectService.getProjectsByResume(resume));

        return "resume/projects";
    }

    @GetMapping("/resume/{resumeId}/projects/edit/{projectId}")
    public String editProject(@PathVariable int resumeId,
                              @PathVariable int projectId,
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

        ResumeProject project = projectService.getProjectById(projectId);

        if (project == null ||
            project.getResume().getResumeId() != resumeId) {
            return "redirect:/resume/" + resumeId + "/projects";
        }

        model.addAttribute("resume", resume);
        model.addAttribute("project", project);
        model.addAttribute("projectList",
                projectService.getProjectsByResume(resume));

        return "resume/projects";
    }

    @PostMapping("/resume/{resumeId}/projects/save")
    public String saveProject(@PathVariable int resumeId,
                              @ModelAttribute("project") ResumeProject project,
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

        if (project.getProjectId() > 0) {

            ResumeProject existingProject =
                    projectService.getProjectById(project.getProjectId());

            if (existingProject == null ||
                existingProject.getResume().getResumeId() != resumeId) {
                return "redirect:/resume/" + resumeId + "/projects";
            }

            existingProject.setProjectTitle(project.getProjectTitle());
            existingProject.setTechnologies(project.getTechnologies());
            existingProject.setProjectDescription(project.getProjectDescription());
            existingProject.setGithubLink(project.getGithubLink());
            existingProject.setProjectLink(project.getProjectLink());

            projectService.saveProject(existingProject);

        } else {

            project.setResume(resume);
            projectService.saveProject(project);
        }

        return "redirect:/resume/" + resumeId + "/projects";
    }

    @PostMapping("/resume/{resumeId}/projects/delete/{projectId}")
    public String deleteProject(@PathVariable int resumeId,
                                @PathVariable int projectId,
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

        ResumeProject project = projectService.getProjectById(projectId);

        if (project != null &&
            project.getResume().getResumeId() == resumeId) {

            projectService.deleteProject(projectId);
        }

        return "redirect:/resume/" + resumeId + "/projects";
    }
}
