package com.bhavjot.services;

import com.bhavjot.models.ParkingLot;
import com.bhavjot.models.ParkingSlot;
import com.bhavjot.models.Ticket;
import com.bhavjot.models.Vehicle;

public class ParkingLotService {
    ParkingLot parkingLot;
    TicketService ticketService;

    public ParkingLotService(ParkingLot parkingLot, TicketService ticketService) {
        this.parkingLot = parkingLot;
        this.ticketService = ticketService;
    }

    public ParkingSlot assignParking(Vehicle vehicle) {
        for (ParkingSlot slot : parkingLot.getSlots()) {
            if (!slot.isOccupied()) {
                slot.assignSlot(vehicle);
                return slot;
            }
        }
        throw new RuntimeException("Parking Lot is full");
    }

    public double unPark(int ticketId) {
        Ticket ticket = ticketService.getTicketById(ticketId);
        ticket.closeTicket();
        int slotId = ticket.getSlotId();
        ParkingSlot slot = parkingLot.getSlotById(slotId);
        slot.removeVehicle();
        return ticketService.calculatePrice(ticket);
    }
}
