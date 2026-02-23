package com.bhavjot.models;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    List<ParkingSlot> slots;

    public ParkingLot(int capacity) {
        slots=new ArrayList<>();
        for(int i=0;i<capacity;i++){
            slots.add(new ParkingSlot(i));
        }
    }

    public boolean isFull(){
        for(ParkingSlot slot:slots){
            if(!slot.isOccupied()){
                return false;
            }
        }
        return true;
    }

    public ParkingSlot getSlotById(int slotId){
        for(ParkingSlot slot:slots){
            if(slot.getSlotId()==slotId){
                return slot;
            }
        }
        throw new RuntimeException("Slot not found");
    }

    public List<ParkingSlot> getSlots() {
        return slots;
    }
}
