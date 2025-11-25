package com.parking.db;

import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:sqlite:parking.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
