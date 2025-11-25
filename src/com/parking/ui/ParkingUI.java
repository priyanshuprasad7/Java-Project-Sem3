package com.parking.ui;

import com.parking.model.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class ParkingUI extends JFrame {

    private final List<ParkingSlot> slots = new ArrayList<>();

    public ParkingUI() {
        setTitle("Parking Slot Allocation System");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        for (int i = 1; i <= 5; i++) slots.add(new ParkingSlot(i));

        JTextField number = new JTextField();
        String[] types = { "Two Wheeler", "Four Wheeler" };
        JComboBox<String> type = new JComboBox<>(types);
        JButton allocateBtn = new JButton("Allocate Slot");
        JTextArea area = new JTextArea();

        allocateBtn.addActionListener(e -> {
            try {
                String num = number.getText();
                Vehicle v = type.getSelectedItem().equals("Two Wheeler")
                        ? new TwoWheeler(num)
                        : new FourWheeler(num);

                for (ParkingSlot s : slots) {
                    if (s.isFree()) {
                        s.allocate(v);
                        area.append("Allocated Slot " + s.getSlotId() + " to " + v.getNumber() + "\n");
                        return;
                    }
                }

                area.append("No Free Slots!\n");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        setLayout(new GridLayout(5,1));
        add(new JLabel("Vehicle Number:"));
        add(number);
        add(type);
        add(allocateBtn);
        add(new JScrollPane(area));
    }

    public List<ParkingSlot> getSlots() {
        return slots;
    }
}
