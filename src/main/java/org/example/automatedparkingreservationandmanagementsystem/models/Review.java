package org.example.automatedparkingreservationandmanagementsystem.models;

import java.time.LocalDate;

public class Review {
    public Review(String greatSpot, String s, String userID, String slotID, LocalDate now, int i) {
    }

    public String getReviewId() {
        return "R1";
    }

    public String getReviewTitle() {
        return "Car parking";
    }

    public String getRating() {
        return " 4 ";
    }
}
