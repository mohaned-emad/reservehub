package com.mohaned.reservehub.exception;

import com.mohaned.reservehub.model.BookingStatus;

public class InvalidBookingStateException extends IllegalStateException {
    private static final long serialVersionUID = 1L;

    public InvalidBookingStateException(BookingStatus from, BookingStatus to) {
        super("Cannot change booking from " + from + " to " + to);
    }
}
