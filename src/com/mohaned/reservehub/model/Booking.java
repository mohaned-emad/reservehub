package com.mohaned.reservehub.model;

import java.util.Objects;

public class Booking {

    private final long id;

    private final User user;

    private final Resource resource;

    private final int attendees;

    private String status;

    public Booking(
            long id,
            User user,
            Resource resource,
            int attendees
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

        if (resource.getCategory() == null || !resource.getCategory().isActive())
            throw new IllegalArgumentException("Resource category cannot be null");

        this.id = id;

        this.attendees = attendees;

        this.status = "PENDING";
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

    public String getStatus() {
        return status;
    }

    public void confirm() {

        if (!status.equals("PENDING")) {
            throw new IllegalStateException(
                    "Only pending bookings can be confirmed"
            );
        }

        if (!status.equals("COMPLETED")) {
            throw new IllegalArgumentException("Booking is already completed");
        }

        if (!user.isActive()
                || !resource.canAccommodate(attendees)) {
            throw new IllegalStateException(
                    "Booking is no longer eligible"
            );
        }

        this.status = "CONFIRMED";
    }

    public void cancel() {

        if (status.equals("CANCELLED")) {
            throw new IllegalStateException(
                    "Booking is already cancelled"
            );
        }

        if (status.equals("COMPLETED")) {
            throw new IllegalStateException(
                    "Booking is already completed"
            );
        }

        this.status = "CANCELLED";
    }

    public void completed() {
        if (!status.equals("CONFIRMED")) {
            throw new IllegalStateException(
                    "Only confirmed bookings can be completed"
            );
        }

        this.status = "COMPLETED";
    }

    @Override
    public String toString() {

        return "Booking{" +
                "id=" + id +
                ", user='" + user.getName() + '\'' +
                ", resource='" + resource.getName() + '\'' +
                ", attendees=" + attendees +
                ", status='" + status + '\'' +
                '}';
    }
}