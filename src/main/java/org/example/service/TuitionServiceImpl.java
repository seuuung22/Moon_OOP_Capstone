package org.example.service;

import java.util.HashMap;
import java.util.Map;

public class TuitionServiceImpl implements ITuitionService {
    private Map<Integer, Double> studentBalances = new HashMap<>();

    @Override
    public double calculateTuition(int units, double rate) {
        return units * rate;
    }

    @Override
    public void processPayment(int studentId, double amount) {
        if (amount <= 0) {
            System.out.println(">>> ERROR: Payment amount must be greater than zero.");
            return;
        }

        double currentBalance = getBalance(studentId);
        double newBalance = currentBalance - amount;

        studentBalances.put(studentId, Math.max(0, newBalance));

        System.out.println(">>> SUCCESS: Payment of " + amount + " recorded for ID: " + studentId);

        if (newBalance <= 0) {
            System.out.println(">>> STATUS: FULLY PAID. Change: " + Math.abs(newBalance));
        } else {
            System.out.println(">>> STATUS: Remaining Balance: " + newBalance);
        }
    }

    @Override
    public double getBalance(int studentId) {
        return studentBalances.getOrDefault(studentId, 0.0);
    }

    public void setStudentBalance(int studentId, double amount) {
        studentBalances.put(studentId, amount);
    }
}