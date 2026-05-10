package org.example.service;
import org.example.model.Student;
import org.example.model.Section;

public class EnrollmentServiceImplementation implements IEnrollmentService {

    @Override
    public void enrollStudent(Student student, Section section) {
        if (section.getEnrolledStudents().size() >= section.getMaxCapacity()) {
            System.out.println(">>> ERROR: Cannot enroll " + student.getName() +
                    ". Section " + section.getName() + " is full!");
        } else {
            section.getEnrolledStudents().add(student);
            System.out.println(">>> SUCCESS: Enrolled in " + section.getName());
        }
    }

    @Override
    public void displayHierarchy() {
        // Here you would loop through Departments -> Sections -> Students
    }
}