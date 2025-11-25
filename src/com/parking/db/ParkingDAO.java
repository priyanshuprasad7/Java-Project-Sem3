package com.parking.db;

import com.parking.model.*;
import java.sql.*;
import java.util.*;

public class ParkingDAO {

    public ParkingDAO() {
        createTable();
    }

    private void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS parking(slot INTEGER, vehicle TEXT, type TEXT)";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {
            st.execute(sql);
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void saveAll(List<ParkingSlot> slots) {
        try (Connection con = DBConnection.getConnection()) {
            con.createStatement().execute("DELETE FROM parking");
            String insert = "INSERT INTO parking VALUES(?,?,?)";

            for (ParkingSlot s : slots) {
                if (!s.isFree()) {
                    PreparedStatement ps = con.prepareStatement(insert);
                    ps.setInt(1, s.getSlotId());
                    ps.setString(2, s.getVehicle().getNumber());
                    ps.setString(3, s.getVehicle().getType());
                    ps.execute();
                }
            }

        } catch (Exception e) { e.printStackTrace(); }
    }
}
