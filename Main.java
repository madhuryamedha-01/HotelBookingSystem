package com.hotel;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Room room1 = new Room(101, RoomCategory.STANDARD, 2000);
        Room room2 = new Room(102, RoomCategory.DELUXE, 3500);
        Room room3 = new Room(103, RoomCategory.SUITE, 5000);

        System.out.println("Available Rooms:");
        room1.displayRoom();
        room2.displayRoom();
        room3.displayRoom();

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter Room ID to book:");
        int roomId = sc.nextInt();

        double price = 0;

        if(roomId == 101) price = 2000;
        if(roomId == 102) price = 3500;
        if(roomId == 103) price = 5000;

        if(Payment.processPayment(price)) {

            Booking booking = new Booking(1, roomId, name);
            booking.displayBooking();

            FileManager.saveBooking(name + "," + roomId);

            System.out.println("Booking saved successfully!");
        }

        sc.close();
    }
}