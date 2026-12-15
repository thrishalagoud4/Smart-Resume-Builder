
package com.resume.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.resume.Model.Certification;
import com.resume.Model.Resume;

@Repository
public interface CertificationRepository
        extends JpaRepository<Certification, Integer> {

    List<Certification> findByResume(Resume resume);

    void deleteByResume(Resume resume);
}
