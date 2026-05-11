package org.example.service;

import org.example.model.Section;
import org.example.model.Student;

public class SectionService {

    public void enrollStudent(Student student, Section section) {
        if (section.getEnrolledStudents().contains(student)) {
            System.out.println("Error: Student is already enrolled in this section.");
            return;
        }

        // CRITICAL VALIDATION: Capacity Check
        if (section.getEnrolledStudents().size() >= section.getMaxCapacity()) {
            System.out.println("ENROLLMENT REJECTED: Section " + section.getSectionCode() + " is at full capacity (" + section.getMaxCapacity() + ").");
        } else {
            section.getEnrolledStudents().add(student);
            System.out.println("Successfully enrolled " + student.getName() + " in " + section.getSectionCode());
        }
    }
}