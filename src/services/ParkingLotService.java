package services;

import exceptions.ParkingLotException;
import models.Car;
import models.ParkingLot;
import models.ParkingStrategy.ParkingStrategy;
import models.Slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ParkingLotService {
    private ParkingLot parkingLot;
    private ParkingStrategy parkingStrategy;

    public ParkingLotService() {}

    public void createParkingLot(final ParkingLot parkingLot, final ParkingStrategy parkingStrategy) {
        if(this.parkingLot !=null) {
            throw new ParkingLotException("Parking lot already exists");
        }

        this.parkingLot = parkingLot;
        this.parkingStrategy = parkingStrategy;
        for (int i = 1; i <= this.parkingLot.getCapacity(); i++) {
            parkingStrategy.addSlot(i);
        }
    }

    public int parkCar(final Car car) {
        checkParkingLotExists();
        int slot = parkingStrategy.nextSlot();
        parkingLot.park(car, slot);
        parkingStrategy.removeSlot(slot);

        return slot;
    }

    public void makeSlotFree(final int slotNumber) {
        checkParkingLotExists();
        parkingLot.freeSlot(slotNumber);
        parkingStrategy.addSlot(slotNumber);
    }

    public List<Slot> getOccupiedSlots() {
        checkParkingLotExists();
        List<Slot> occupiedSlots = new ArrayList<>();
        Map<Integer, Slot> allSlots = parkingLot.getSlots();

        for(int i = 1; i <= parkingLot.getCapacity(); i++) {
            if(allSlots.containsKey(i)) {
                final Slot slot = allSlots.get(i);
                if(!slot.isSlotEmpty()){
                    occupiedSlots.add(slot);
                }
            }
        }

        return occupiedSlots;
    }

    public List<Slot> getSlotsForColor(final String color) {
        final List<Slot> occupiedSlots = getOccupiedSlots();

        return occupiedSlots.stream().filter(slot -> slot.getParkedCar().getColor().equals(color)).collect(Collectors.toList());
    }

    public void checkParkingLotExists(){
        if (parkingLot == null){
            throw new ParkingLotException("Parking lot does not exist");
        }
    }
}
