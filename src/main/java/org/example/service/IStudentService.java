package org.example.service;

import org.example.model.Student;
import java.util.List;

public interface IStudentService {
    void saveStudent(Student student);
    void displayAllStudent();
    void updateStudent(Student student);
    void delete(Student student);

    List<Student> getStudentList();
}