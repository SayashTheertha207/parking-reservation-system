package org.example.automatedparkingreservationandmanagementsystem.models;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
public class Reservation {
    private String reservationId;
    private String userId;
    private String reservationStatus;
    private double reservationCost;
    private LocalTime startTime;
    private LocalTime endTime;
    private String vehicleNumber;
    private LocalDate reservationDate;
    private ParkingSlot parkingSlot;
    public Reservation(String userId, String reservationStatus, double reservationCost, LocalTime startTime, LocalTime endTime, String vehicleNumber, LocalDate reservationDate, ParkingSlot parkingSlot) {
        this.reservationId = "RSV-"+ UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.userId = userId; this.reservationStatus = reservationStatus; this.reservationCost = reservationCost;
        this.startTime = startTime; this.endTime = endTime; this.vehicleNumber = vehicleNumber; this.reservationDate = reservationDate; this.parkingSlot = parkingSlot;
    }
    public String getReservationId() { return reservationId; }
    public String getUserId() { return userId; }
    public String getReservationStatus() { return reservationStatus; }
    public double getReservationCost() { return reservationCost; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public String getVehicleNumber() { return vehicleNumber; }
    public LocalDate getReservationDate() { return reservationDate; }
    public ParkingSlot getParkingSlot() { return parkingSlot; }
}