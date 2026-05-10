package org.example.service;
import org.example.model.Instructor;

public interface IInstructorService {
    void saveInstructor(Instructor instructor);
    void displayAllInstructor();
    void updateInstructor(Instructor instructor);
    void deleteInstructor(Instructor instructor);
}