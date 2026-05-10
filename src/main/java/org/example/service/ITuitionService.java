package org.example.service;
import org.example.model.Student;

public interface ITuitionService {
    double calculateTuition(int units);
    void makePayment(Student student, double amount);
}