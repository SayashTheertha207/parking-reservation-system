package org.example.automatedparkingreservationandmanagementsystem.strategy;
public class PaymentStrategyFactory {
    public static PaymentStrategy getPaymentStrategy(String type) {
        return switch (type.toLowerCase()) {
            case "creditcard" -> new CreditCardPayment();
            case "paypal" -> new PayPalPayment();
            case "cash" -> new CashPayment();
            default -> throw new IllegalArgumentException("Invalid payment method: " + type);
        };
    }
}