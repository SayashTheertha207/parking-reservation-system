package org.example.automatedparkingreservationandmanagementsystem;
import org.example.automatedparkingreservationandmanagementsystem.models.*;
import org.example.automatedparkingreservationandmanagementsystem.strategy.*;
import java.time.*;
public class ParkingSystemDemo {
    public static void main(String[] args) {
        User user = new User("John", "Doe", "john@example.com", "1234", "0771234567", LocalDate.now());
        Admin admin = new Admin("Alice", "Smith", "alice@admin.com", "admin123", "0712345678", LocalDate.now(), "System Administrator");
        ParkingSlot slot = new ParkingSlot("S1", "Car", "Available", "A1", 150.0);
        Reservation reservation = new Reservation(user.getUserID(), "Confirmed", 150.0, LocalTime.of(9,0), LocalTime.of(11,0), "CAR-1234", LocalDate.now(), slot);
        PaymentStrategy paymentStrategy = PaymentStrategyFactory.getPaymentStrategy("creditcard");
        PaymentProcessor processor = new PaymentProcessor(paymentStrategy);
        processor.processPayment(reservation.getReservationCost());
        Notification notification = new Notification(user.getUserID(), "Reservation", "Your reservation has been confirmed!", "Sent", LocalDate.now());
        Review review = new Review("Great Spot", "Clean and safe parking area.", user.getUserID(), slot.getSlotID(), LocalDate.now(), 5);
        SupportTicket ticket = new SupportTicket(user.getUserID(), "Payment issue", "Open", "High", "Billing", slot.getSlotID(), LocalDate.now());
        System.out.println("\n--- User Details ---");
        System.out.println("User ID: " + user.getUserID());
        System.out.println("Name: " + user.getFirstName() + " " + user.getLastName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("\n--- Admin Details ---");
        System.out.println("Admin ID: " + admin.getUserID());
        System.out.println("Name: " + admin.getFirstName() + " " + admin.getLastName());
        System.out.println("Role: " + admin.getRole());
        System.out.println("\n--- Parking Slot ---");
        System.out.println("Slot ID: " + slot.getSlotID());
        System.out.println("Type: " + slot.getSlotType());
        System.out.println("Location: " + slot.getSlotLocation());
        System.out.println("Rate: Rs." + slot.getRate());
        System.out.println("\n--- Reservation Details ---");
        System.out.println("Reservation ID: " + reservation.getReservationId());
        System.out.println("Status: " + reservation.getReservationStatus());
        System.out.println("Vehicle: " + reservation.getVehicleNumber());
        System.out.println("Time: " + reservation.getStartTime() + " - " + reservation.getEndTime());
        System.out.println("\n--- Notification ---");
        System.out.println("Notification ID: " + notification.getNotificationId());
        System.out.println("Message: " + notification.getMessage());
        System.out.println("\n--- Review ---");
        System.out.println("Review ID: " + review.getReviewId());
        System.out.println("Title: " + review.getReviewTitle());
        System.out.println("Rating: " + review.getRating());
        System.out.println("\n--- Support Ticket ---");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Issue: " + ticket.getDescription());
        System.out.println("Priority: " + ticket.getPriority());
    }
}