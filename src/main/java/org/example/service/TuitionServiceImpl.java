package org.example.service;
import org.example.model.Student;

public class TuitionServiceImpl implements ITuitionService {
    private final double RATE_PER_UNIT = 1000.00;

    @Override
    public double calculateTuition(int units) {
        return units * RATE_PER_UNIT;
    }

    @Override
    public void makePayment(Student student, double amount) {
        // Logic to subtract from student balance
        System.out.println("Payment of " + amount + " processed for " + student.getName());
    }
}