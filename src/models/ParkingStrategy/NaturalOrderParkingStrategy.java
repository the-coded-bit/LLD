package models.ParkingStrategy;

import java.util.TreeSet;

public class NaturalOrderParkingStrategy implements ParkingStrategy {
    TreeSet<Integer> slotTreeSet;
    public NaturalOrderParkingStrategy() {
        slotTreeSet = new TreeSet<>();
    }

    @Override
    public void addSlot(int SlotNumber) {
        this.slotTreeSet.add(SlotNumber);
    }

    @Override
    public void removeSlot(int SlotNumber) {
        this.slotTreeSet.remove(SlotNumber);
    }

    @Override
    public int nextSlot() {
        return this.slotTreeSet.first();
    }
}
