package com.mohaned.reservehub.model;

public enum BookingStatus {
    PENDING, CONFIRMED, CANCELLED, COMPLETED;

    public boolean blocksSlot() {
        return switch (this) {
            case PENDING, CONFIRMED -> true;
            case CANCELLED, COMPLETED -> false;
        };
    }
}
