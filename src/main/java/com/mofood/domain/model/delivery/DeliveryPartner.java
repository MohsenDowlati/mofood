package com.mofood.domain.model.delivery;

import com.mofood.domain.common.Location;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public class DeliveryPartner {
    private final String id;
    private final String name;
    private final double rating; //out of five
    private volatile Location liveLocation;
    private final AtomicReference<PartnerStatus> status;

    public DeliveryPartner(String id, String name, double rating, Location liveLocation, AtomicReference<PartnerStatus> status) {
        this.id = Objects.requireNonNull(id, "Partner ID cannot be null");
        this.name = Objects.requireNonNull(name, "Partner Name cannot be null");
        this.rating = rating;
        this.liveLocation = Objects.requireNonNull(liveLocation, "Location cannot be null");
        this.status = new AtomicReference<>(PartnerStatus.AVAILABLE);
    }

    public boolean tryAssign() {
        return status.compareAndSet(PartnerStatus.AVAILABLE, PartnerStatus.ASSIGNED);
    }

    public void markOutForDelivery() {
        status.set(PartnerStatus.DELIVERING);
    }

    public void releaseToAvailable() {
        status.set(PartnerStatus.AVAILABLE);
    }

    public void setOffline() {
        status.set(PartnerStatus.OFFLINE);
    }

    public void updateLocation(Location newLocation) {
        this.liveLocation = Objects.requireNonNull(newLocation);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getRating() { return rating; }
    public Location getLiveLocation() { return liveLocation; }
    public PartnerStatus getStatus() { return status.get(); }
}
