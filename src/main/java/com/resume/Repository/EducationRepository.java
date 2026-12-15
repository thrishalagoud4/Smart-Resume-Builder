
package com.resume.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.Model.Education;
import com.resume.Model.Resume;

public interface EducationRepository extends JpaRepository<Education, Integer> {

    List<Education> findByResume(Resume resume);

    void deleteByResume(Resume resume);

}

