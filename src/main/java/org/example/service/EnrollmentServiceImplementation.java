package org.example.service;

import org.example.model.Section;
import org.example.model.Student;
import org.example.service.IEnrollmentService;

public class EnrollmentServiceImplementation implements IEnrollmentService {

    @Override
    public void enrollStudent(Student student, Section section) {
        // CRITICAL VALIDATION: Capacity Check
        if (section.getEnrolledStudents().size() >= section.getMaxCapacity()) {
            System.out.println(">>> ERROR: Cannot enroll " + student.getName() +
                    ". Section " + section.getSectionCode() + " is full!");
        } else {
            section.getEnrolledStudents().add(student);
            System.out.println(">>> SUCCESS: Enrolled in " + section.getSectionCode());
        }
    }

    @Override
    public void displayHierarchy() {
        // This will be used for the Department -> Section -> Student view requirement
        System.out.println("Displaying Institutional Hierarchy...");
    }
}