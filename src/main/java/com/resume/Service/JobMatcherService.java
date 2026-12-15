
package com.resume.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;


import com.resume.Model.Skill;

import org.springframework.stereotype.Service;

import com.resume.Model.JobMatchResult;

@Service
public class JobMatcherService {

    public JobMatchResult analyzeJob(String resumeText, String jobDescription) {

        List<String> skills = Arrays.asList(
            "java",
            "spring boot",
            "spring",
            "hibernate",
            "jdbc",
            "mysql",
            "sql",
            "html",
            "css",
            "javascript",
            "react",
            "python",
            "c",
            "rest api",
            "microservices",
            "git",
            "github",
            "jpa",
            "servlets",
            "jsp",
            "docker",
            "aws"
        );

        String resume = resumeText.toLowerCase(Locale.ROOT);
        String job = jobDescription.toLowerCase(Locale.ROOT);

        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();
        List<String> suggestions = new ArrayList<>();

        for (String skill : skills) {

            if (job.contains(skill)) {

                if (resume.contains(skill)) {
                    matchedSkills.add(skill);
                } else {
                    missingSkills.add(skill);
                }
            }
        }

        int totalSkills = matchedSkills.size() + missingSkills.size();

        int percentage = 0;

        if (totalSkills > 0) {
            percentage = (matchedSkills.size() * 100) / totalSkills;
        }

        for (String skill : missingSkills) {
            suggestions.add("Consider learning or demonstrating " + skill + " in a relevant project.");
        }

        if (totalSkills == 0) {
            suggestions.add("No supported technical skills were detected. Review the job description.");
        }

        JobMatchResult result = new JobMatchResult();

        result.setMatchPercentage(percentage);
        result.setMatchedSkills(matchedSkills);
        result.setMissingSkills(missingSkills);
        result.setSuggestions(suggestions);

        return result;
    }
}
