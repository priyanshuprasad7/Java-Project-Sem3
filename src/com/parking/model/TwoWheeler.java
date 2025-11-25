package com.parking.model;

public class TwoWheeler extends Vehicle {

    public TwoWheeler(String number) {
        super(number);
    }

    @Override
    public String getType() {
        return "Two Wheeler";
    }
}
