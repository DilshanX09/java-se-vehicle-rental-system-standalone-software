package com.rideswift.Entity;

public enum UserTypes {
    Active, Block;

    @Override
    public String toString() {
        return name();
    }

}
