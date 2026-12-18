package com.basha.parceltrack;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Version
    private long version;
    @Column(nullable = false, unique = true)
    private String trackingNumber;
    private String receiverName;
    private String address;
    @Enumerated(EnumType.STRING)
    private Status status;

    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn
    private List<StatusEvent> history = new ArrayList<>();

    public Shipment(String receiverName, String address) {
        this.trackingNumber = "PKG" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.receiverName = receiverName;
        this.address = address;
        record(Status.BOOKED);
    }
    public void moveTo(Status next) {
        if (!status.canMoveTo(next)) {
            throw new IllegalStateException("Cannot move from " + status + " to " + next);
        }
        record(next);
    }
    private void record(Status next) {
        status = next;
        history.add(new StatusEvent(next, Instant.now()));
    }
}