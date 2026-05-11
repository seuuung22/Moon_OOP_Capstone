package org.example.service;

public interface ITuitionService {
    double calculateTuition(int units, double rate);
    void processPayment(int studentId, double amount);
    double getBalance(int studentId);
}