package com.basha.parceltrack;

import java.util.Set;

public enum Status {
    BOOKED, PICKED_UP, IN_TRANSIT, OUT_FOR_DELIVERY, DELIVERED, FAILED;

    public boolean canMoveTo(Status next) {
        Set<Status> allowed = switch (this) {
            case BOOKED -> Set.of(PICKED_UP);
            case PICKED_UP -> Set.of(IN_TRANSIT);
            case IN_TRANSIT -> Set.of(OUT_FOR_DELIVERY);
            case OUT_FOR_DELIVERY -> Set.of(DELIVERED, FAILED);
            case FAILED -> Set.of(OUT_FOR_DELIVERY);
            case DELIVERED -> Set.of();
        };
        return allowed.contains(next);
    }
}
