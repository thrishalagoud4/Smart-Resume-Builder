
package com.resume.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.Model.Resume;
import com.resume.Model.User;

public interface ResumeRepository extends JpaRepository<Resume, Integer> {

    List<Resume> findByUser(User user);

}
