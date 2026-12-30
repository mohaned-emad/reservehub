package com.mohaned.reservehub.model;

import com.mohaned.reservehub.exception.InvalidBookingStateException;
import java.util.Objects;

public class Booking {

    private final long id;

    private final User user;

    private final Resource resource;

    private final int attendees;

    private final TimeSlot slot;
    private BookingStatus status;

    public Booking(
            long id,
            User user,
            Resource resource,
            int attendees,
            TimeSlot slot
    ) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Invalid booking ID"
            );
        }

        this.user = Objects.requireNonNull(user);

        this.resource = Objects.requireNonNull(resource);

        if (!user.isActive()) {
            throw new IllegalStateException(
                    "Inactive user cannot create bookings"
            );
        }

        if (!resource.canAccommodate(attendees)) {
            throw new IllegalArgumentException(
                    "Resource cannot accommodate this booking"
            );
        }

        this.id = id;

        this.attendees = attendees;

        this.slot = Objects.requireNonNull(slot);
        this.status = BookingStatus.PENDING;
    }

    public long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Resource getResource() {
        return resource;
    }

    public int getAttendees() {
        return attendees;
    }

    public TimeSlot getSlot() {
        return slot;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void confirm() {

        if (status != BookingStatus.PENDING) {
            throw new InvalidBookingStateException(status, BookingStatus.CONFIRMED);
        }
        if (!user.isActive() || !resource.canAccommodate(attendees)) {
            throw new IllegalStateException("Booking is no longer eligible");
        }
        status = BookingStatus.CONFIRMED;
    }

    public void cancel() {
        if (status != BookingStatus.PENDING && status != BookingStatus.CONFIRMED) {
            throw new InvalidBookingStateException(status, BookingStatus.CANCELLED);
        }
        status = BookingStatus.CANCELLED;
    }

    public void complete() {
        if (status != BookingStatus.CONFIRMED) {
            throw new InvalidBookingStateException(status, BookingStatus.COMPLETED);
        }
        status = BookingStatus.COMPLETED;
    }

    @Override
    public String toString() {

        return "Booking{" +
                "id=" + id +
                ", user='" + user.getName() + '\'' +
                ", resource='" + resource.getName() + '\'' +
                ", slot=" + slot +
                ", attendees=" + attendees +
                ", status='" + status + '\'' +
                '}';
    }
}
