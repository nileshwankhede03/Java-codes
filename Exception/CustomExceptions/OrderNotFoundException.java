// package com.example.orders.exceptions;

public class OrderNotFoundException extends Exception {
    public OrderNotFoundException(String orderId) {
        super("No order found with id: " + orderId);
    }
}