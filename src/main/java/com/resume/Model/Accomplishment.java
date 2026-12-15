
package com.resume.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "accomplishments")
public class Accomplishment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int accomplishmentId;

    @Column(length = 500, nullable = false)
    private String accomplishmentTitle;

    @Column(length = 2000)
    private String accomplishmentDescription;

    @ManyToOne
    @JoinColumn(name = "resume_id", nullable = false)
    private Resume resume;

    public int getAccomplishmentId() {
        return accomplishmentId;
    }

    public void setAccomplishmentId(int accomplishmentId) {
        this.accomplishmentId = accomplishmentId;
    }

    public String getAccomplishmentTitle() {
        return accomplishmentTitle;
    }

    public void setAccomplishmentTitle(String accomplishmentTitle) {
        this.accomplishmentTitle = accomplishmentTitle;
    }

    public String getAccomplishmentDescription() {
        return accomplishmentDescription;
    }

    public void setAccomplishmentDescription(String accomplishmentDescription) {
        this.accomplishmentDescription = accomplishmentDescription;
    }

    public Resume getResume() {
        return resume;
    }

    public void setResume(Resume resume) {
        this.resume = resume;
    }
}
