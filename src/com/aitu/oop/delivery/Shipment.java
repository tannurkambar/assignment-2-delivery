package com.aitu.oop.delivery;

public abstract class Shipment {
    private String trackingCode;
    private double weightKg;
    protected String status;

    public Shipment(String trackingCode, double weightKg, String status) {
        this.trackingCode = trackingCode;
        setWeightKg(weightKg);
        this.status = status;
    }

    public String getTrackingCode() {
        return trackingCode;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        if (weightKg > 0) {
            this.weightKg = weightKg;
        }
    }

    public String getStatus() {
        return status;
    }

    public abstract String getCategory();

    public String summary() {
        return trackingCode + " [" + getCategory() + "] status=" + status + ", weight=" + weightKg + "kg";
    }

    @Override
    public String toString() {
        return summary();
    }
}
