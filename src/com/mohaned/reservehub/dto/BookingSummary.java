package com.mohaned.reservehub.dto;

import com.mohaned.reservehub.model.BookingStatus;

public record BookingSummary(
        long bookingId,
        String resourceName,
        BookingStatus status,
        long durationMinutes
) {
}
