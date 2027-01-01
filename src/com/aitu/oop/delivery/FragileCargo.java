package com.aitu.oop.delivery;

public class FragileCargo extends Shipment {
    private String materialType;
    private boolean shockSensorTriggered;

    public FragileCargo(String trackingCode, double weightKg, String status, String materialType, boolean shockSensorTriggered) {
        super(trackingCode, weightKg, status);
        this.materialType = materialType;
        this.shockSensorTriggered = shockSensorTriggered;
    }

    public String getMaterialType() {
        return materialType;
    }

    public boolean isShockSensorTriggered() {
        return shockSensorTriggered;
    }

    public void markInspected() {
        this.shockSensorTriggered = false;
        this.status = "Verified";
    }

    @Override
    public String getCategory() {
        return "FragileCargo";
    }

    @Override
    public String summary() {
        return super.summary() + ", material=" + materialType + ", shock=" + shockSensorTriggered;
    }
}
