package com.basha.parceltrack;

import jakarta.persistence.*;
import java.time.Instant;

@Embeddable
public record StatusEvent(@Enumerated(EnumType.STRING) Status status, Instant time) {}