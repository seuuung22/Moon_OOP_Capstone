package org.example.model;
import java.util.ArrayList;
import java.util.List;

public class Section {
    private String sectionName;
    private int maxCapacity;
    private Instructor instructor;
    private List<Student> enrolledStudents = new ArrayList<>();

    public Section(String name, int capacity) {
        this.sectionName = name;
        this.maxCapacity = capacity;
    }

    // Getters and Setters
    public String getName() { return sectionName; }
    public int getMaxCapacity() { return maxCapacity; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }
}