package org.example.service;

public class TuitionServiceImpl implements ITuitionService {
    private double balance;

    @Override
    public double calculateTuition(int units, double rate) {
        // Calculate based on a fixed rate per unit/course (Phase 2 Requirement)
        this.balance = units * rate;
        return this.balance;
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Payment amount must be greater than zero.");
            return;
        }

        this.balance -= amount;
        System.out.println("Payment of " + amount + " successful.");
        System.out.println("Remaining Balance: " + this.balance);
    }
}