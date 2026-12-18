package com.basha.parceltrack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ShipmentTest {

    @Test
    void newShipmentIsBookedWithOneHistoryEntry(){
        Shipment s=new Shipment("Anu", "Hyderabad");
        assertEquals(Status.BOOKED,s.getStatus());
        assertEquals(1,s.getHistory().size());
        assertTrue(s.getTrackingNumber().startsWith("PKG"));
    }

    @Test
    void validMoveUpdatesStatusAndHistory(){
        Shipment s = new Shipment("Anu", "Hyderabad");
        s.moveTo(Status.PICKED_UP);
        assertEquals(Status.PICKED_UP, s.getStatus());
        assertEquals(2, s.getHistory().size());

    }

    @Test
    void invalidMoveThrowsAndChangesNothing() {
        Shipment s = new Shipment("Anu", "Kochi");
        assertThrows(IllegalStateException.class, () -> s.moveTo(Status.DELIVERED));
        assertEquals(Status.BOOKED, s.getStatus());
        assertEquals(1, s.getHistory().size());
    }

}
