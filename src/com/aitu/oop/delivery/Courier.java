package com.aitu.oop.delivery;

public class Courier {
    private String name;
    private String vehiclePlate;

    public Courier(String name, String vehiclePlate) {
        this.name = name;
        this.vehiclePlate = vehiclePlate;
    }

    public String getName() {
        return name;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    @Override
    public String toString() {
        return "Courier{name='" + name + "', plate='" + vehiclePlate + "'}";
    }
}
