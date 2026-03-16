package com.hotel;

public class Booking {

    int bookingId;
    int roomId;
    String customerName;
    String status;

    public Booking(int bookingId, int roomId, String customerName) {
        this.bookingId = bookingId;
        this.roomId = roomId;
        this.customerName = customerName;
        this.status = "CONFIRMED";
    }

    public void displayBooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Room ID: " + roomId);
        System.out.println("Status: " + status);
    }
}