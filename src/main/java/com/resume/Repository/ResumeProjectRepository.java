
package com.resume.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.resume.Model.Resume;
import com.resume.Model.ResumeProject;

@Repository
public interface ResumeProjectRepository
        extends JpaRepository<ResumeProject, Integer> {

	List<ResumeProject> findByResume(Resume resume);

	void deleteByResume(Resume resume);;

}

