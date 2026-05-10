package org.example.service;
import org.example.model.Student;
import org.example.model.Section;

public interface IEnrollmentService {
    void enrollStudent(Student student, Section section);
    void displayHierarchy();
}