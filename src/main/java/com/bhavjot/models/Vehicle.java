package com.bhavjot.models;

import java.time.LocalDateTime;

public class Vehicle {
    String vehicleType;
    String vehicleNumber;
    LocalDateTime entryTime;
    Ticket ticket;

    public Vehicle(String vehicleType, String vehicleNumber) {
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.entryTime=LocalDateTime.now();
    }

    public Ticket getTicket() {
        return ticket;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleType='" + vehicleType + '\'' +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", entryTime=" + entryTime +
                ", ticket=" + ticket +
                '}';
    }
}
