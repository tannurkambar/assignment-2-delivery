package com.aitu.oop.delivery;

public final class TrackingChip {
    private final String serialNumber;
    private String lastHub;

    public TrackingChip(String serialNumber, String lastHub) {
        this.serialNumber = serialNumber;
        this.lastHub = lastHub;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public String getLastHub() {
        return lastHub;
    }

    public void setLastHub(String lastHub) {
        if (lastHub != null && !lastHub.isBlank()) {
            this.lastHub = lastHub;
        }
    }

    @Override
    public String toString() {
        return "TrackingChip{serial='" + serialNumber + "', hub='" + lastHub + "'}";
    }
}
