package com.bhavjot.models;

import java.time.LocalDateTime;

public class Ticket {

    private int ticketId;
    private String vehicleNumber;
    private String vehicleType;
    private int slotId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public Ticket(int ticketId, String vehicleNumber, String vehicleType, int slotId) {
        this.ticketId = ticketId;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.slotId = slotId;
        this.entryTime = LocalDateTime.now();
    }

    public void closeTicket() {
        this.exitTime = LocalDateTime.now();
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getSlotId() {
        return slotId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId=" + ticketId +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", slotId=" + slotId +
                ", entryTime=" + entryTime +
                ", exitTime=" + exitTime +
                '}';
    }
}