package com.map;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

import java.util.ArrayList;
import java.util.List;
@Entity
public class Studentss {
    @Id
    private int stuId;
    private String stuName;
    private String city;
    @ManyToMany
    @JoinTable(name="studentss_course")
    private List<Course> courses;

    public Studentss() {
    }

    public Studentss(int stuId, String stuName, String city, List<Course> course) {
        this.stuId = stuId;
        this.stuName = stuName;
        this.city = city;
        this.courses = course;
    }

    public int getStuId() {
        return stuId;
    }

    public void setStuId(int stuId) {
        this.stuId = stuId;
    }

    public String getStuName() {
        return stuName;
    }

    public void setStuName(String stuName) {
        this.stuName = stuName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }


}
