package org.example.automatedparkingreservationandmanagementsystem;
import org.example.automatedparkingreservationandmanagementsystem.strategy.PaymentStrategy;
public class PaymentProcessor {
    private PaymentStrategy strategy;
    public PaymentProcessor(PaymentStrategy strategy) { this.strategy = strategy; }
    public void processPayment(double amount) {
        strategy.pay(amount);
    }
}