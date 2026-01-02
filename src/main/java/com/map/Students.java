package com.map;

import jakarta.persistence.*;

@Entity
public class Students {

    @Id
    private int stdId;
    @Column(name = "Student_name")
    private String name;
    private String city;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn
    private Certifate certifate;

    public Students() {
    }

    public int getStdId() {
        return stdId;
    }

    public void setStdId(int stdId) {
        this.stdId = stdId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Certifate getCertifate() {
        return certifate;
    }

    public void setCertifate(Certifate certifate) {
        this.certifate = certifate;
    }

    public Students(int stdId, String name, String city, Certifate certifate) {
        this.stdId = stdId;
        this.name = name;
        this.city = city;
        this.certifate = certifate;
    }
}
