package com.map;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Certifate {
    @Id
    private int certificateId;
    @Column(name="Certificate Name")
    private String certName;
    @Column(name = "Duration(Months)")
    private int duration;
    @OneToMany(mappedBy = "certifate")
    private List<Students> student;

    public int getCertificateId() {
        return certificateId;
    }

    public void setCertificateId(int certificateId) {
        this.certificateId = certificateId;
    }

    public String getCertName() {
        return certName;
    }

    public void setCertName(String certName) {
        this.certName = certName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }


    public Certifate() {
    }

    public Certifate(int certificateId, String certName, int duration, List<Students> student) {
        this.certificateId = certificateId;
        this.certName = certName;
        this.duration = duration;
        this.student = student;
    }

    public List<Students> getStudent() {
        return student;
    }

    public void setStudent(List<Students> student) {
        this.student = student;
    }
}
