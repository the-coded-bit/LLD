package models;

import exceptions.ParkingLotException;

import java.util.HashMap;
import java.util.Map;

public class ParkingLot {
    private static int MAX_CAPACITY = 1000;
    private int capacity;
    Map<Integer, Slot> slots;

    public ParkingLot(final int capacity) {
        if(capacity > MAX_CAPACITY || capacity <= 0) {
            throw new ParkingLotException("Invalid capacity");
        }

        this.capacity = capacity;
        this.slots = new HashMap<Integer, Slot>();
    }

    public Map<Integer, Slot> getSlots() {
        return slots;
    }

    public int getCapacity() {
        return capacity;
    }

    public Slot getSlot(final int slotNumber) {
        if(slotNumber < 0 || slotNumber >= getCapacity()) {
            throw new ParkingLotException("Invalid slotNumber");
        }

        Map<Integer, Slot> allSlots = getSlots();

        if(!allSlots.containsKey(slotNumber)) {
            allSlots.put(slotNumber, new Slot(slotNumber));
        }

        return allSlots.get(slotNumber);
    }

    public Slot park(final Car car, final int slotNumber) {
        Slot slot = getSlot(slotNumber);
        if(!slot.isSlotEmpty()){
            throw new ParkingLotException("Slot already Occupied");
        }

        slot.assignCar(car);
        return slot;
    }

    public Slot freeSlot(final int slotNumber) {
        Slot slot = getSlot(slotNumber);
        slot.unassignCar();
        return slot;
    }
}
