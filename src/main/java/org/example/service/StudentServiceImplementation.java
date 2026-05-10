package org.example.service;

import org.example.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentServiceImplementation implements IStudentService {
    private List<Student> studentList = new ArrayList<>();

    // ADD THIS GETTER: This allows the Main class to check list status in real-time
    @Override
    public List<Student> getStudentList() {
        return this.studentList;
    }

    @Override
    public void saveStudent(Student student) {
        studentList.add(student);
        System.out.println("Student saved successfully.");
    }

    @Override
    public void displayAllStudent() {
        if (studentList.isEmpty()) {
            System.out.println("No students registered.");
        } else {
            for (Student s : studentList) {
                System.out.println("ID: " + s.getID() + " | Name: " + s.getName() + " | Program: " + s.getProgram());
            }
        }
    }

    @Override
    public void updateStudent(Student student) {
        // Keep these guard clauses as a second layer of safety
        if (studentList.isEmpty()) {
            return;
        }
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getID() == student.getID()) {
                studentList.set(i, student);
                System.out.println("Update successful.");
                return;
            }
        }
        System.out.println("Student ID not found.");
    }

    @Override
    public void delete(Student student) {
        if (studentList.isEmpty()) {
            return;
        }
        boolean removed = studentList.removeIf(s -> s.getID() == student.getID());
        if (removed) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student ID not found.");
        }
    }
}