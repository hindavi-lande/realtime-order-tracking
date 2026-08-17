package com.synth.ordertracking.service;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(String orderCode) {
        super("Order not found: " + orderCode);
    }
}
