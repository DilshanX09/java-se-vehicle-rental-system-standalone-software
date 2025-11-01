package com.rideswift.Entity;

public enum Transmission {
    Manual, Automatic;

    @Override
    public String toString() {
        return name();
    }
}
