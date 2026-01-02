package com.map;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.ArrayList;
import java.util.List;
@Entity
public class Course {
    @Id
    private int courseId;
    private String courseName;
    private int duration;
    @ManyToMany(mappedBy = "courses")
    private List<Studentss> list;

    public Course() {
    }

    public Course(int courseId, String courseName, int duration, List<Studentss> students) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.duration = duration;
        this.list = students;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public List<Studentss> getList() {
        return list;
    }

    public void setList(List<Studentss> list) {
        this.list = list;
    }


}
