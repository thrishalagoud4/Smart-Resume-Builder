
package com.resume.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.Model.Skill;
import com.resume.Model.Resume;

public interface SkillRepository extends JpaRepository<Skill, Integer> {

    List<Skill> findByResume(Resume resume);
   

    void deleteByResume(Resume resume);

}

