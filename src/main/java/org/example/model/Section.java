package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Section {
    private String sectionCode;
    private Course course;
    private List<Student> enrolledStudents;
    private int maxCapacity;

    public Section(String sectionCode, Course course, int maxCapacity) {
        this.sectionCode = sectionCode;
        this.course = course;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = new ArrayList<>();
    }

    // Getters
    public String getSectionCode() { return sectionCode; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public int getMaxCapacity() { return maxCapacity; }
    public Course getCourse() { return course; }

    // Added Setters (In case you want to change capacity or course later)
    public void setSectionCode(String sectionCode) { this.sectionCode = sectionCode; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }
    public void setCourse(Course course) { this.course = course; }

    // Helper method to check if full
    public boolean isFull() {
        return enrolledStudents.size() >= maxCapacity;
    }
}