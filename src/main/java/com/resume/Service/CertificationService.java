
package com.resume.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resume.Model.Certification;
import com.resume.Model.Resume;
import com.resume.Repository.CertificationRepository;

@Service
public class CertificationService {

    @Autowired
    private CertificationRepository certificationRepository;

    public Certification saveCertification(Certification certification) {
        return certificationRepository.save(certification);
    }

    public List<Certification> getCertificationsByResume(Resume resume) {
        return certificationRepository.findByResume(resume);
    }

    public Certification getCertificationById(int id) {
        return certificationRepository.findById(id).orElse(null);
    }

    public void deleteCertification(int id) {
        certificationRepository.deleteById(id);
    }

    public void deleteByResume(Resume resume) {
        certificationRepository.deleteByResume(resume);
    }
}
