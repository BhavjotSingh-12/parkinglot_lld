package com.bhavjot.models;

import java.util.List;

public class ParkingSlot {
    int slotId;
    Vehicle vehicle;
    boolean isOccupied;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.isOccupied = false;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.isOccupied = false;
    }

    public int getSlotId() {
        return slotId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void assignSlot(Vehicle vehicle) {
        if (isOccupied) {
            throw new RuntimeException("Already Occupied");
        }
        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    @Override
    public String toString() {
        return "ParkingSlot{" +
                "slotId=" + slotId +
                ", vehicle=" + vehicle +
                ", isOccupied=" + isOccupied +
                '}';
    }
}
