🚗 Parking Slot Allocation System

A simple Java GUI-based project using OOP, Collections, Multithreading, and SQLite JDBC, designed to score high marks in your Java practical / internal evaluation.

📌 Project Overview

This project simulates a Parking Slot Allocation System where users can:
Add vehicles
Remove vehicles
View parking status
Auto-save data to a database
Use a simple Swing-based GUI

It includes:
OOP (Inheritance, Polymorphism, Interfaces)
Collections & Generics
Multithreading (Auto-save service)
JDBC + SQLite database
GUI using Swing

 📁 Project Structure

Parking-Allotment/
│
├── README.md
│
├── .vscode/
│   settings.json
│
├── lib/
│   sqlite-jdbc-3.51.0.0.jar
│
├── src/
│   com/
│     parking/
│       App.java
│
│       db/
│         DBConnection.java
│         ParkingDAO.java
│
│       model/
│         Vehicle.java
│         TwoWheeler.java
│         FourWheeler.java
│         ParkingSlot.java
│
│       service/
│         AutoSaveService.java
│
│       ui/
│         ParkingUI.java
│
└── bin/
    (generated after compilation)



🛠 Technologies Used

Java 8+
Swing GUI
OOP Concepts
SQLite JDBC
Collections & Generics
Multithreading
