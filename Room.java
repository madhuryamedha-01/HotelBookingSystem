package com.hotel;

public class Room {

    int roomId;
    RoomCategory category;
    double price;
    boolean isAvailable;

    public Room(int roomId, RoomCategory category, double price) {
        this.roomId = roomId;
        this.category = category;
        this.price = price;
        this.isAvailable = true;
    }

    public void displayRoom() {
        System.out.println("Room ID: " + roomId);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Available: " + isAvailable);
    }
}