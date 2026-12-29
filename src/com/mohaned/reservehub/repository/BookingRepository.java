package com.mohaned.reservehub.repository;

import com.mohaned.reservehub.model.Booking;

import java.util.*;

public final class BookingRepository extends InMemoryRepository<Booking, Long> {
    public BookingRepository() {
        super(Booking::getId);
    }

    public List<Booking> findByUserId(long userId) {
        List<Booking> bookings = new ArrayList<>();
        for (Booking booking : findAll()) {
            if (booking.getUser().getId() == userId)
                bookings.add(booking);
        }
        return List.copyOf(bookings);
    }

    public Map<Long, List<Booking>> groupByUserId() {
        Map<Long, List<Booking>> groups = new HashMap<>();
        for (Booking booking : findAll()) {
            if (booking == null || booking.getUser() == null)
                continue;
            Long id = booking.getUser().getId();
            groups.computeIfAbsent(id, k -> new ArrayList<>()).add(booking);
        }
        return groups;
    }

    public Map<String, Integer> countByStatus() {
        Map<String, Integer> counts = new HashMap<>();
        for (Booking booking : findAll()) {
            String status = booking.getStatus();
            counts.put(status, counts.getOrDefault(status, 0) + 1);
        }
        return counts;
    }
}
