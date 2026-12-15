package com.resume.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.Model.Accomplishment;
import com.resume.Model.Resume;
import com.resume.Repository.AccomplishmentRepository;

@Service
public class AccomplishmentService {

    @Autowired
    private AccomplishmentRepository accomplishmentRepository;

    public Accomplishment saveAccomplishment(Accomplishment accomplishment) {
        return accomplishmentRepository.save(accomplishment);
    }

    public List<Accomplishment> getAccomplishmentsByResume(Resume resume) {
        return accomplishmentRepository.findByResume(resume);
    }

    public Accomplishment getAccomplishmentById(int id) {
        return accomplishmentRepository.findById(id).orElse(null);
    }

    public void deleteAccomplishment(int id) {
        accomplishmentRepository.deleteById(id);
    }

    public void deleteByResume(Resume resume) {
        accomplishmentRepository.deleteByResume(resume);
    }
}