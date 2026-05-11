package org.example.service;

import org.example.model.Department;
import org.example.model.Section;
import org.example.model.Student;

public class EnrollmentServiceImplementation implements IEnrollmentService {

    @Override
    public void enrollStudent(Student student, Section section) {
        if (section.getEnrolledStudents().size() >= section.getMaxCapacity()) {
            System.out.println(">>> ERROR: Cannot enroll " + student.getName() +
                    ". Section " + section.getSectionCode() + " is full!");
        } else {
            section.getEnrolledStudents().add(student);
            System.out.println(">>> SUCCESS: Enrolled in " + section.getSectionCode());
        }
    }

    @Override
    public void viewDepartmentHierarchy(Department department) {
        System.out.println("\nDEPARTMENT: " + department.getName());
        System.out.println("======================================");

        if (department.getSections().isEmpty()) {
            System.out.println("No sections available in this department.");
            return;
        }

        for (Section section : department.getSections()) {
            System.out.println("\nSection: " + section.getSectionCode());

            String instructorName = (section.getInstructor() != null)
                    ? section.getInstructor().getName()
                    : "No Instructor Assigned";
            System.out.println("   Instructor: " + instructorName);

            System.out.println("   Enrolled Students (" + section.getEnrolledStudents().size() + "):");
            if (section.getEnrolledStudents().isEmpty()) {
                System.out.println("      - None");
            } else {
                for (Student s : section.getEnrolledStudents()) {
                    System.out.println("      - " + s.getName() + " (ID: " + s.getID() + ")");
                }
            }
        }
    }
}