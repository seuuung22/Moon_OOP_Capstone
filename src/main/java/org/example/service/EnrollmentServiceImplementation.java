package org.example.service;

import org.example.model.Department;
import org.example.model.Section;
import org.example.model.Student;
import org.example.model.Instructor;

public class EnrollmentServiceImplementation implements IEnrollmentService {

    @Override
    public void enrollStudent(Student student, Section section) {
        if (section.getEnrolledStudents().size() >= section.getMaxCapacity()) {
            System.out.println(">>> ERROR: Cannot enroll " + student.getName() +
                    ". Section " + section.getSectionCode() + " is full!");
        } else {
            section.getEnrolledStudents().add(student);
            // Link section to student so mainTask() can see it
            student.getEnrolledSections().add(section);
            System.out.println(">>> SUCCESS: " + student.getName() + " enrolled in " + section.getSectionCode());
        }
    }

    public void assignInstructor(Instructor instructor, Section section) {
        section.setInstructor(instructor);
        // Link section to instructor so mainTask() can see it
        if (!instructor.getAssignedSections().contains(section)) {
            instructor.getAssignedSections().add(section);
        }
        System.out.println(">>> SUCCESS: " + instructor.getName() + " assigned to " + section.getSectionCode());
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

            Instructor instructor = section.getInstructor();
            if (instructor != null) {
                System.out.println("   Instructor: " + instructor.getName());
                System.out.print("   Assignment Task: ");
                instructor.mainTask();
            } else {
                System.out.println("   Instructor: No Instructor Assigned");
            }

            System.out.println("   Enrolled Students (" + section.getEnrolledStudents().size() + "):");
            if (section.getEnrolledStudents().isEmpty()) {
                System.out.println("      - None");
            } else {
                for (Student s : section.getEnrolledStudents()) {
                    System.out.print("      - " + s.getName() + " (ID: " + s.getID() + ") -> ");
                    s.mainTask();
                }
            }
        }
    }
}