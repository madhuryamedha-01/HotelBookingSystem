package com.hotel;

public class Payment {

    public static boolean processPayment(double amount) {

        System.out.println("Processing payment of ₹" + amount);
        System.out.println("Payment Successful!");

        return true;
    }
}