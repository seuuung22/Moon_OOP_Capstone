package org.example.service;

public interface ITuitionService {

    double calculateTuition(int units, double rate);
    void processPayment(double amount);
}