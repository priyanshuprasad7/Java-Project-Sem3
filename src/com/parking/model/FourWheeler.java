package com.parking.model;

public class FourWheeler extends Vehicle {

    public FourWheeler(String number) {
        super(number);
    }

    @Override
    public String getType() {
        return "Four Wheeler";
    }
}
