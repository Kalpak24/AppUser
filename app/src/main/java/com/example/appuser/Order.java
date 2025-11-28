package com.example.appuser;

import java.util.List;

public class Order {
    private String orderId;
    private String userEmail;
    private List<CartItem> items;
    private double totalAmount;
    private String address;
    private long timestamp;
    private String status; // Pending, Accepted, Rejected

    // Required empty constructor for Firebase
    public Order() {
        this.timestamp = System.currentTimeMillis();
        this.status = "Pending";
    }

    public Order(String orderId, String userEmail, List<CartItem> items, double totalAmount, String address) {
        this.orderId = orderId;
        this.userEmail = userEmail;
        this.items = items;
        this.totalAmount = totalAmount;
        this.address = address;
        this.timestamp = System.currentTimeMillis();
        this.status = "Pending";
    }

    public Order(String name, String address, String pincode, String mobile, String email) {
    }

    // Getters and setters
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
