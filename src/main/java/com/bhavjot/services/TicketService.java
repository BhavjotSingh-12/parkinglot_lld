package com.bhavjot.services;

import com.bhavjot.models.Ticket;
import com.bhavjot.models.Vehicle;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class TicketService {
    int ticketIdCounter = 1;

    Map<Integer, Ticket> tickets = new HashMap<>();

    public Ticket generateTicket(Vehicle vehicle, int slotId) {
        int ticketId = ticketIdCounter++;
        Ticket ticket = new Ticket(ticketId, vehicle.getVehicleNumber(), vehicle.getVehicleType(), slotId);
        tickets.put(ticketId, ticket);
        return ticket;
    }

    Ticket getTicketById(int ticketId) {
        return tickets.get(ticketId);
    }

    public double calculatePrice(Ticket ticket) {
        String vehicleType = ticket.getVehicleType();
        LocalDateTime exitTime = ticket.getExitTime().plusHours(2);// to manually edit exit time
        LocalDateTime entryTime = ticket.getEntryTime();

        long minutes = Duration.between(entryTime, exitTime).toMinutes();
        if (minutes < 15) {
            return 0;
        }
        long hours = (long) Math.ceil(minutes / 60.0);
        if (vehicleType.equalsIgnoreCase("Car"))
            return 50 + (hours - 1) * 30;

        return hours * 20;
    }
}
