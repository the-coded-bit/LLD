package models;

public class Slot {
    private int slotNumber;
    private Car parkedCar;

    public Slot(int slotNumber) {
        this.slotNumber = slotNumber;
    }

    public int getSlotNumber() {
        return slotNumber;
    }
    public Car getParkedCar() {
        return parkedCar;
    }
    public void assignCar(Car parkedCar) {
        this.parkedCar = parkedCar;
    }

    public void unassignCar() {
        this.parkedCar = null;
    }

    public boolean isSlotEmpty() {
        return parkedCar == null;
    }
}
