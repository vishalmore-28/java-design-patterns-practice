package com.builder.pattern;

import com.builder.model.TravelBooking;

/**
 * Fluent Builder for validated TravelBooking instances.
 */
public class TravelBookingBuilder {

    private String source;
    private String destination;
    private int passengers;
    private String travelClass;

    public TravelBookingBuilder setSource(String source) {
        this.source = source;
        return this;
    }

    public TravelBookingBuilder setDestination(String destination) {
        this.destination = destination;
        return this;
    }

    public TravelBookingBuilder setPassengers(int passengers) {
        this.passengers = passengers;
        return this;
    }

    public TravelBookingBuilder setTravelClass(String travelClass) {
        this.travelClass = travelClass;
        return this;
    }

    public TravelBooking build() {
        return new TravelBooking(source, destination, passengers, travelClass);
    }
}
