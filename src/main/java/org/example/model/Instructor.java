package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Instructor extends Person {
    private String specialization;
    private List<Section> assignedSections;

    public Instructor() {
        this.assignedSections = new ArrayList<>();
    }

    public Instructor(int ID, String name, String specialization) {
        super(ID, name);
        this.specialization = specialization;
        this.assignedSections = new ArrayList<>();
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public List<Section> getAssignedSections() {
        return assignedSections;
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "ID=" + getID() +
                ", name='" + getName() + '\'' +
                ", specialization='" + specialization + '\'' +
                '}';
    }

    @Override
    public void mainTask() {
        if (assignedSections == null || assignedSections.isEmpty()) {
            System.out.println("I Teach (No sections assigned yet)");
        } else {
            System.out.print("I Teach: ");
            for (int i = 0; i < assignedSections.size(); i++) {
                String courseName = assignedSections.get(i).getCourse().getCourseName();
                System.out.print(courseName + (i < assignedSections.size() - 1 ? ", " : ""));
            }
            System.out.println();
        }
    }
}