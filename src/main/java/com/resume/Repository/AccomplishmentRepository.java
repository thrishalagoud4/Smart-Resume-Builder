package com.resume.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.resume.Model.Accomplishment;
import com.resume.Model.Resume;

@Repository
public interface AccomplishmentRepository extends JpaRepository<Accomplishment, Integer> {

    List<Accomplishment> findByResume(Resume resume);

    void deleteByResume(Resume resume);
}