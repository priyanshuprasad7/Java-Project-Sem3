package com.parking.model;

public class ParkingSlot {
    private int slotId;
    private boolean isFree;
    private Vehicle vehicle;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.isFree = true;
    }

    public int getSlotId() {
        return slotId;
    }

    public boolean isFree() {
        return isFree;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void allocate(Vehicle v) {
        if (!isFree) throw new RuntimeException("Slot already occupied!");
        this.vehicle = v;
        this.isFree = false;
    }

    public void release() {
        this.vehicle = null;
        this.isFree = true;
    }
}
