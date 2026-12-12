package com.builder.model;

import com.builder.validation.BeanValidator;

/**
 * Immutable TravelBooking domain object constructed via TravelBookingBuilder.
 */
public class TravelBooking {

    private final String source;
    private final String destination;
    private final int passengers;
    private final String travelClass;

    public TravelBooking(String source, String destination, int passengers, String travelClass) {
        String validSource = BeanValidator.requireNonBlank(source, "source");
        String validDestination = BeanValidator.requireNonBlank(destination, "destination");
        if (validSource.equalsIgnoreCase(validDestination)) {
            throw new IllegalArgumentException("source and destination must be different");
        }
        this.source = validSource;
        this.destination = validDestination;
        this.passengers = BeanValidator.requirePositiveInt(passengers, "passengers");
        this.travelClass = BeanValidator.requireNonBlank(travelClass, "travelClass");
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getPassengers() {
        return passengers;
    }

    public String getTravelClass() {
        return travelClass;
    }

    @Override
    public String toString() {
        return "TravelBooking [source=" + source + ", destination=" + destination
                + ", passengers=" + passengers + ", travelClass=" + travelClass + "]";
    }
}
