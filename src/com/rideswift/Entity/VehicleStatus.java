package com.rideswift.Entity;

public enum VehicleStatus {
    Booked, Available, Maintenance, Deactive;

    @Override
    public String toString() {
        return name();
    }

}
