
package com.resume.Controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.resume.Model.Certification;
import com.resume.Model.Resume;
import com.resume.Model.User;
import com.resume.Service.CertificationService;
import com.resume.Service.ResumeService;

@Controller
public class CertificationController {

    @Autowired
    private CertificationService certificationService;

    @Autowired
    private ResumeService resumeService;

    // Display certifications
    @GetMapping("/resume/{resumeId}/certifications")
    public String showCertifications(
            @PathVariable int resumeId,
            Model model,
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

        List<Certification> certificationList =
                certificationService.getCertificationsByResume(resume);

        model.addAttribute("certification", new Certification());
        model.addAttribute("resume", resume);
        model.addAttribute("certificationList", certificationList);

        return "certification/certifications";
    }

    // Edit certification
    @GetMapping("/resume/{resumeId}/certifications/edit/{certificationId}")
    public String editCertification(
            @PathVariable int resumeId,
            @PathVariable int certificationId,
            Model model,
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

        Certification certification =
                certificationService.getCertificationById(certificationId);

        if (certification == null ||
            certification.getResume().getResumeId() != resumeId) {
            return "redirect:/resume/" + resumeId + "/certifications";
        }

        model.addAttribute("certification", certification);
        model.addAttribute("resume", resume);

        model.addAttribute("certificationList",
                certificationService.getCertificationsByResume(resume));

        return "certification/certifications";
    }

    // Save or update certification
    @PostMapping("/resume/{resumeId}/certifications/save")
    public String saveCertification(
            @PathVariable int resumeId,
            @ModelAttribute("certification") Certification certification,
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

        if (certification.getCertificationId() > 0) {

            Certification existing =
                    certificationService.getCertificationById(
                            certification.getCertificationId());

            if (existing == null ||
                existing.getResume().getResumeId() != resumeId) {
                return "redirect:/resume/" + resumeId + "/certifications";
            }

            existing.setCertificationName(certification.getCertificationName());
            existing.setIssuingOrganization(certification.getIssuingOrganization());
            existing.setIssueDate(certification.getIssueDate());
            existing.setCredentialId(certification.getCredentialId());
            existing.setCredentialUrl(certification.getCredentialUrl());

            certificationService.saveCertification(existing);

        } else {

            certification.setResume(resume);
            certificationService.saveCertification(certification);
        }

        return "redirect:/resume/" + resumeId + "/certifications";
    }

    // Delete certification
    @PostMapping("/resume/{resumeId}/certifications/delete/{certificationId}")
    public String deleteCertification(
            @PathVariable int resumeId,
            @PathVariable int certificationId,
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

        Certification certification =
                certificationService.getCertificationById(certificationId);

        if (certification != null &&
            certification.getResume().getResumeId() == resumeId) {

            certificationService.deleteCertification(certificationId);
        }

        return "redirect:/resume/" + resumeId + "/certifications";
    }
}
