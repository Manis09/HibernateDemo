package com.tutorial;

import jakarta.persistence.Embeddable;

@Embeddable
public class Course {
    private String course;
    private int courseCode;

    public Course() {
    }

    public Course(String course, int courseCode) {
        this.course = course;
        this.courseCode = courseCode;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(int courseCode) {
        this.courseCode = courseCode;
    }
}
