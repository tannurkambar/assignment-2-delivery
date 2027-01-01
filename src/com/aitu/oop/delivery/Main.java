package com.aitu.oop.delivery;

public class Main {
    public static void main(String[] args) {
        // Different reference types: superclass, subclass, interfaces
        Shipment standardRef = new StandardParcel("TRK-101", 2.5, "In transit", 4, false, "CHIP-01");
        ExpressParcel express = new ExpressParcel("TRK-202", 1.8, "Priority", 2500, true);
        ITrackable trackableRef = (ITrackable) standardRef;
        IChargeable chargeableRef = express;

        FragileCargo fragile = new FragileCargo("TRK-303", 5.0, "Pending", "Glass", true);
        fragile.markInspected();

        // Polymorphic array of superclass type
        Shipment[] shipments = { standardRef, express, fragile };
        for (Shipment s : shipments) {
            System.out.println(s.summary());
        }

        // Upcasting & downcasting
        Shipment upcastedExpress = express;
        if (upcastedExpress instanceof ExpressParcel) {
            ExpressParcel downcastedExpress = (ExpressParcel) upcastedExpress;
            downcastedExpress.applyDiscount(500);
            System.out.println("Express cost: " + chargeableRef.calculateShippingCost() + ", paid=" + chargeableRef.isPaid());
        }

        // Tracking & aggregation
        trackableRef.updateLocation("Almaty Hub");
        System.out.println("Standard current location: " + trackableRef.getCurrentLocation());

        Courier c1 = new Courier("Dias", "777KZ01");
        Courier c2 = new Courier("Madina", "505KZ01");
        DispatchHub hub = new DispatchHub("Astana Central Hub");
        hub.assignCourier(c1);
        hub.assignCourier(c2);

        System.out.println(hub);
        System.out.println("Couriers count: " + hub.getCourierCount());
        System.out.println(express);
    }
}
