package org.example.service;

import org.example.model.Instructor;
import java.util.ArrayList;
import java.util.List;

public class InstructorRegistration {
    private List<Instructor> instructorList = new ArrayList<>();

    // ADD THIS GETTER: Allows Main.java to check the list status instantly
    public List<Instructor> getInstructorList() {
        return this.instructorList;
    }

    public void saveInstructor(Instructor instructor) {
        instructorList.add(instructor);
        System.out.println("Instructor saved successfully!");
    }

    public void displayAllInstructor() {
        if (instructorList.isEmpty()) {
            System.out.println("No instructors found.");
        } else {
            for (Instructor i : instructorList) {
                System.out.println("ID: " + i.getID() + " | Name: " + i.getName() + " | Specialization: " + i.getCourse());
            }
        }
    }

    public void updateInstructor(Instructor instructor) {
        if (instructorList.isEmpty()) {
            return;
        }

        for (int i = 0; i < instructorList.size(); i++) {
            if (instructorList.get(i).getID() == instructor.getID()) {
                instructorList.set(i, instructor);
                System.out.println("Instructor updated successfully!");
                return;
            }
        }
        System.out.println("Instructor ID not found.");
    }

    public void deleteInstructor(Instructor instructor) {
        if (instructorList.isEmpty()) {
            return;
        }

        boolean removed = instructorList.removeIf(i -> i.getID() == instructor.getID());
        if (removed) {
            System.out.println("Instructor deleted successfully!");
        } else {
            System.out.println("Could not find Instructor to delete.");
        }
    }
}