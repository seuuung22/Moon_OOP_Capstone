package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String program;
    private List<Section> enrolledSections;

    public Student() {
        this.enrolledSections = new ArrayList<>();
    }

    public Student(int ID, String name, String program) {
        super(ID, name);
        this.program = program;
        this.enrolledSections = new ArrayList<>();
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public List<Section> getEnrolledSections() {
        return enrolledSections;
    }

    public void display() {
        System.out.printf("Student ID: %d \n", getID());
        System.out.printf("Student Name: %s \n", getName());
        System.out.printf("Student Program: %s \n", getProgram());
        mainTask();
        System.out.println();
    }

    @Override
    public String toString() {
        return "Student{" +
                "ID=" + getID() +
                ", name='" + getName() + '\'' +
                ", program='" + program + '\'' +
                '}';
    }

    @Override
    public void mainTask() {
        if (enrolledSections == null || enrolledSections.isEmpty()) {
            System.out.println("I Study (Not enrolled in any subjects yet)");
        } else {
            System.out.print("I Study: ");
            for (int i = 0; i < enrolledSections.size(); i++) {
                String courseName = enrolledSections.get(i).getCourse().getCourseName();
                System.out.print(courseName + (i < enrolledSections.size() - 1 ? ", " : ""));
            }
            System.out.println();
        }
    }
}