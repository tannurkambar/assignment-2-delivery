package com.aitu.oop.delivery;

public class StandardParcel extends Shipment implements ITrackable {
    private int estimatedDays;
    private boolean signatureRequired;
    private final TrackingChip chip;

    public StandardParcel(String trackingCode, double weightKg, String status, int estimatedDays, boolean signatureRequired, String chipSerial) {
        super(trackingCode, weightKg, status);
        this.estimatedDays = Math.max(1, estimatedDays);
        this.signatureRequired = signatureRequired;
        this.chip = new TrackingChip(chipSerial, "Astana Hub");
    }

    public int getEstimatedDays() {
        return estimatedDays;
    }

    public boolean isSignatureRequired() {
        return signatureRequired;
    }

    public void delayByDays(int extraDays) {
        if (extraDays > 0) {
            this.estimatedDays += extraDays;
            this.status = "Delayed";
        }
    }

    @Override
    public String getCategory() {
        return "StandardParcel";
    }

    @Override
    public String summary() {
        return super.summary() + ", days=" + estimatedDays + ", chip=" + chip.getSerialNumber();
    }

    @Override
    public void updateLocation(String hubName) {
        chip.setLastHub(hubName);
    }

    @Override
    public String getCurrentLocation() {
        return chip.getLastHub();
    }
}
