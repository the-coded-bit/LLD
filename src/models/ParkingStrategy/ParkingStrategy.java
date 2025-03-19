package models.ParkingStrategy;

import models.ParkingLot;

public interface ParkingStrategy {
    public void addSlot(int SlotNumber);
    public void removeSlot(int SlotNumber);
    public int nextSlot();
}
