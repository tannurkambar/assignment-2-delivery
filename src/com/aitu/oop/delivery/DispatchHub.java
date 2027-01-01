package com.aitu.oop.delivery;

import java.util.ArrayList;
import java.util.List;

public class DispatchHub {
    private final String hubTitle;
    private final List<Courier> couriers = new ArrayList<>();

    public DispatchHub(String hubTitle) {
        this.hubTitle = hubTitle;
    }

    public void assignCourier(Courier courier) {
        if (courier != null) {
            couriers.add(courier);
        }
    }

    public final int getCourierCount() {
        return couriers.size();
    }

    @Override
    public String toString() {
        return "DispatchHub{title='" + hubTitle + "', couriers=" + couriers.size() + "}";
    }
}
