package com.parking;

import com.parking.db.ParkingDAO;
import com.parking.service.AutoSaveService;
import com.parking.ui.ParkingUI;

public class App {
    public static void main(String[] args) {

        ParkingUI ui = new ParkingUI();
        ui.setVisible(true);

        ParkingDAO dao = new ParkingDAO();
        AutoSaveService autoSave = new AutoSaveService(ui.getSlots(), dao);
        autoSave.start();
    }
}
