package org.example.service;

import org.example.model.Section;
import org.example.model.Student;

public interface IEnrollmentService {
    void enrollStudent(Student student, Section section);
    void displayHierarchy();
}