package com.bhavjot;

import com.bhavjot.factory.VehicleFactory;
import com.bhavjot.models.ParkingLot;
import com.bhavjot.models.ParkingSlot;
import com.bhavjot.models.Ticket;
import com.bhavjot.models.Vehicle;
import com.bhavjot.services.ParkingLotService;
import com.bhavjot.services.TicketService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        VehicleFactory factory= new VehicleFactory();
        Vehicle vehicle=factory.getVehicle("UP01AM2025","Car");

        ParkingLot parkingLot=new ParkingLot(100);
        TicketService ticketService=new TicketService();
        ParkingLotService parkingLotService=new ParkingLotService(parkingLot,ticketService) ;

        ParkingSlot slot=parkingLotService.assignParking(vehicle);
        System.out.println(slot);
        System.out.println("Vehicle parked at slot: " + slot.getSlotId());

        Ticket ticket=ticketService.generateTicket(vehicle, slot.getSlotId());

        System.out.println(ticket);

        double amount = parkingLotService.unPark(ticket.getTicketId());

        System.out.println(ticket);

        System.out.println("Final Amount to Pay: " + amount);

    }
}