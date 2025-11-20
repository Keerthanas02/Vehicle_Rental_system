package com.carrental.model;

public class Vehicle {
    private int id;
    private String model;
    private String type;
    private double price; // base price per unit (hour or km depending on strategy)
    private String status; // Available, Booked, Rented
    private int branchId;
    private int bookingCount;

    public Vehicle() {}

    public Vehicle(String model, String type, double price, String status, int branchId) {
        this.model = model;
        this.type = type;
        this.price = price;
        this.status = status;
        this.branchId = branchId;
    }

    // getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getBranchId() { return branchId; }
    public void setBranchId(int branchId) { this.branchId = branchId; }
    public int getBookingCount() { return bookingCount; }
    public void setBookingCount(int bookingCount) { this.bookingCount = bookingCount; }

    @Override
    public String toString() {
        return "Vehicle{id=" + id + ", model='" + model + "', type='" + type + "', price=" + price + ", status='" + status + "', branchId=" + branchId + "}";
    }
}
