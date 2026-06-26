package org.example.automatedparkingreservationandmanagementsystem.strategy;
public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) { System.out.println("Payment of $" + amount + " made using PayPal."); }
}