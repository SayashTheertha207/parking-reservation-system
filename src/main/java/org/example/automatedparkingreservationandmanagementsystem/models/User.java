package org.example.automatedparkingreservationandmanagementsystem.models;
import java.time.LocalDate;
import java.util.UUID;
public class User {
    protected String userID;
    protected String firstName;
    protected String lastName;
    protected String email;
    protected String password;
    protected String contactNumber;
    protected LocalDate date;
    public User() {}
    public User(String firstName, String lastName, String email, String password, String contactNumber, LocalDate date) {
        this.userID = generateUserID();
        this.firstName = firstName; this.lastName = lastName; this.email = email; this.password = password; this.contactNumber = contactNumber; this.date = date;
    }
    public String getUserID() { return userID; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getContactNumber() { return contactNumber; }
    public LocalDate getDate() { return date; }
    public String generateUserID() { return "USR-"+ UUID.randomUUID().toString().substring(0, 8).toUpperCase(); }
}