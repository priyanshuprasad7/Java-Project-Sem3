package com.parking.service;

import com.parking.db.ParkingDAO;
import com.parking.model.ParkingSlot;
import java.util.List;

public class AutoSaveService extends Thread {

    private final List<ParkingSlot> slots;
    private final ParkingDAO dao;

    public AutoSaveService(List<ParkingSlot> slots, ParkingDAO dao) {
        this.slots = slots;
        this.dao = dao;
    }

    @Override
    public void run() {
        while (true) {
            dao.saveAll(slots);
            try { Thread.sleep(5000); } 
            catch (InterruptedException ignored) {}
        }
    }
}
