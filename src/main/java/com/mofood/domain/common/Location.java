package com.mofood.domain.common;

import java.util.Objects;

class Coordinate {
    private static final double EARTH_RADIUS_KM = 6371.0;
    private final double latitude;
    private final double longitude;
    protected Coordinate(double latitude, double longitude) {
        if (latitude < -90.0 || latitude > 90.0) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90. Provided: " + latitude);
        }
        if (longitude < -180.0 || longitude > 180.0) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180. Provided: " + longitude);
        }

        this.latitude = latitude;
        this.longitude = longitude;
    }

    protected double distanceTo(Coordinate other) {

        double latDistance = Math.toRadians(other.latitude - this.latitude);
        double lonDistance = Math.toRadians(other.longitude - this.longitude);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(this.latitude)) * Math.cos(Math.toRadians(other.latitude))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_KM * c;
    }

    protected double getLatitude() {
        return latitude;
    }

    protected double getLongitude() {
        return longitude;
    }

}

public final class Location {

    private static final String DEFAULT_ADDRESS = "";


    private final String address;
    private final Coordinate coordinate;

    public Location(String address, double longitude, double latitude) {
        Objects.requireNonNull(address, "address cannot be null");
        coordinate = new Coordinate(latitude,longitude);
        this.address = address;

    }

    // The Haversine formula
    public double distanceTo(Location loc) {
        Objects.requireNonNull(loc, "Target location cannot be null");

        return coordinate.distanceTo(loc.coordinate);
    }

    public double getLatitude() {
        return coordinate.getLatitude();
    }

    public double getLongitude() {
        return coordinate.getLongitude();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Location)) return false;
        Location location = (Location) o;
        return Double.compare(location.coordinate.getLatitude(), coordinate.getLatitude()) == 0 &&
                Double.compare(location.coordinate.getLongitude(), coordinate.getLongitude()) == 0 &&
                location.address.compareTo(address)==0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(coordinate.getLatitude(), coordinate.getLongitude(), address);
    }

    @Override
    public String toString() {
        return String.format("(%.4f, %.4f), %s", coordinate.getLatitude(), coordinate.getLongitude(), address);
    }

}
