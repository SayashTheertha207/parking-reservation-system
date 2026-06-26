package org.example.automatedparkingreservationandmanagementsystem.models;

import java.time.LocalDate;

public class SupportTicket {
    public SupportTicket(String userID, String paymentIssue, String open, String high, String billing, String slotID, LocalDate now) {
    }

    public String getTicketId() {
        return "T1";
    }

    public String getDescription() {
        return " 2025-10-15";
    }

    public String getPriority() {
        return " A ";
    }
}
