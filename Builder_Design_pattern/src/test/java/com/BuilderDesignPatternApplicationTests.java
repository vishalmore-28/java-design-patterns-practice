package com;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.builder.model.A;
import com.builder.model.TravelBooking;
import com.builder.pattern.ABuilder;
import com.builder.pattern.TravelBookingBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BuilderDesignPatternApplicationTests {

    @Test
    void buildsImmutablePairAndTravelBookingsCleanly() {
        A pair = new ABuilder().setA(100).setB(200).build();
        assertEquals(100, pair.getA());
        assertEquals(200, pair.getB());

        TravelBooking booking = new TravelBookingBuilder()
                .setSource("Pune")
                .setDestination("Hyderabad")
                .setPassengers(3)
                .setTravelClass("AC")
                .build();

        assertEquals("Pune", booking.getSource());
        assertEquals("Hyderabad", booking.getDestination());
        assertEquals(3, booking.getPassengers());
        assertEquals("AC", booking.getTravelClass());
    }

    @Test
    void rejectsInvalidRoutesBlankFieldsAndNonPositivePassengers() {
        assertThrows(IllegalArgumentException.class, () -> new TravelBookingBuilder()
                .setSource("Pune")
                .setDestination("Pune")
                .setPassengers(2)
                .setTravelClass("AC")
                .build());

        assertThrows(IllegalArgumentException.class, () -> new TravelBookingBuilder()
                .setSource("Pune")
                .setDestination("Delhi")
                .setPassengers(0)
                .setTravelClass("AC")
                .build());

        assertThrows(IllegalArgumentException.class, () -> new TravelBookingBuilder()
                .setSource(" ")
                .setDestination("Delhi")
                .setPassengers(1)
                .setTravelClass("Economy")
                .build());
    }
}
