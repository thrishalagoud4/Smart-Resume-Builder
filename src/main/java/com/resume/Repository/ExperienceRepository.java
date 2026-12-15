
package com.resume.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.Model.Experience;
import com.resume.Model.Resume;

public interface ExperienceRepository extends JpaRepository<Experience, Integer> {

    List<Experience> findByResume(Resume resume);
    
    void deleteByResume(Resume resume);

}

