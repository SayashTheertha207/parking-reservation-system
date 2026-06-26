package org.example.automatedparkingreservationandmanagementsystem.strategy;
public class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) { System.out.println("Payment of $" + amount + " made using Cash."); }
}