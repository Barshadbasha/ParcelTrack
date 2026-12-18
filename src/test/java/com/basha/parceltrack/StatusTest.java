package com.basha.parceltrack;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StatusTest {

    @Test
    void bookedCanMoveToPickedUp(){
        assertTrue(Status.BOOKED.canMoveTo(Status.PICKED_UP));
    }

    @Test
    void bookedCannotSkipToDelivered(){
        assertFalse(Status.BOOKED.canMoveTo(Status.DELIVERED));
    }

    @Test
    void failedDeliveryCanBeRetried(){
        assertTrue(Status.FAILED.canMoveTo(Status.OUT_FOR_DELIVERY));
    }

    @Test
    void deliveredIsFinal(){
        assertFalse(Status.DELIVERED.canMoveTo(Status.FAILED));
    }
}
