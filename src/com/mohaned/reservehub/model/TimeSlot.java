package com.mohaned.reservehub.model;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

public record TimeSlot(Instant start, Instant end) {
    public TimeSlot {
        Objects.requireNonNull(start, "Start time is required");
        Objects.requireNonNull(end, "End timme is required");

        if(!start.isBefore(end))
            throw new IllegalArgumentException("Start time must be before end time");
    }

    public Duration duration() {
        return Duration.between(start, end);
    }

    // A slot includes its start and excludes its end.
    public boolean overlaps(TimeSlot other) {
        Objects.requireNonNull(other, "A time slot is required");
        return start.isBefore(other.end) && other.start.isBefore(end);
    }
}
