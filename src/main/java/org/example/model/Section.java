package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Section {
    private String sectionCode;
    private Course course;
    private Instructor instructor; // 1. ADD THIS
    private List<Student> enrolledStudents;
    private int maxCapacity;

    public Section(String sectionCode, Course course, int maxCapacity) {
        this.sectionCode = sectionCode;
        this.course = course;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getSectionCode() { return sectionCode; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public int getMaxCapacity() { return maxCapacity; }
    public Course getCourse() { return course; }
    public Instructor getInstructor() { return instructor; } // 2. ADD THIS

    public void setSectionCode(String sectionCode) { this.sectionCode = sectionCode; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }
    public void setCourse(Course course) { this.course = course; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; } // 3. ADD THIS

    public boolean isFull() {
        return enrolledStudents.size() >= maxCapacity;
    }
}