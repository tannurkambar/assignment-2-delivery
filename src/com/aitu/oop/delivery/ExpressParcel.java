package com.aitu.oop.delivery;

public class ExpressParcel extends Shipment implements ITrackable, IChargeable {
    private double expressSurcharge;
    private boolean paid;
    private String currentHub;

    public ExpressParcel(String trackingCode, double weightKg, String status, double expressSurcharge, boolean paid) {
        super(trackingCode, weightKg, status);
        this.expressSurcharge = Math.max(0, expressSurcharge);
        this.paid = paid;
        this.currentHub = "Sorting Center";
    }

    public double getExpressSurcharge() {
        return expressSurcharge;
    }

    public void applyDiscount(double amount) {
        if (amount > 0 && amount <= expressSurcharge) {
            this.expressSurcharge -= amount;
        }
    }

    @Override
    public String getCategory() {
        return "ExpressParcel";
    }

    @Override
    public String summary() {
        return super.summary() + ", surcharge=" + expressSurcharge + ", paid=" + paid;
    }

    @Override
    public void updateLocation(String hubName) {
        this.currentHub = hubName;
    }

    @Override
    public String getCurrentLocation() {
        return currentHub;
    }

    @Override
    public double calculateShippingCost() {
        return getWeightKg() * 1200 + expressSurcharge;
    }

    @Override
    public boolean isPaid() {
        return paid;
    }
}
