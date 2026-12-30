package com.mohaned.reservehub.repository;

import com.mohaned.reservehub.dto.BookingSummary;
import com.mohaned.reservehub.model.Booking;
import com.mohaned.reservehub.model.BookingStatus;
import com.mohaned.reservehub.model.TimeSlot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public final class BookingRepository extends InMemoryRepository<Booking, Long> {
    public BookingRepository() {
        super(Booking::getId);
    }

    public List<Booking> findByUserId(long userId) {
        return findAll().stream()
                .filter(booking -> booking.getUser().getId() == userId)
                .toList();
    }

    public Map<Long, List<Booking>> groupByUserId() {
        return Map.copyOf(findAll().stream()
                .collect(Collectors.groupingBy(
                        booking -> booking.getUser().getId(),
                        Collectors.toUnmodifiableList()
                )));
    }

    public Map<BookingStatus, Long> countByStatus() {
        return Map.copyOf(findAll().stream()
                .collect(Collectors.groupingBy(
                        Booking::getStatus,
                        Collectors.counting()
                )));
    }

    public long confirmedAttendees(long resourceId) {
        return findAll().stream()
                .filter(booking -> booking.getResource().getId() == resourceId)
                .filter(booking -> booking.getStatus() == BookingStatus.CONFIRMED)
                .mapToLong(Booking::getAttendees)
                .sum();
    }

    public List<BookingSummary> findSummariesByUserId(long userId) {
        return findByUserId(userId).stream()
                .map(this::toSummary)
                .toList();
    }

    private BookingSummary toSummary(Booking booking){
        return new BookingSummary(
                booking.getId(),
                booking.getResource().getName(),
                booking.getStatus(),
                booking.getSlot().duration().toMinutes()
        );
    }

    public Map<Long, Long> confirmedAttendeesByResource(){
        return Map.copyOf(
                findAll().stream()
                .filter(booking -> booking.getStatus() == BookingStatus.CONFIRMED)
                .collect(Collectors.groupingBy(
                        booking -> booking.getResource().getId(),
                        Collectors.summingLong(Booking::getAttendees)
                )));
    }

    // A read-only check. Atomic reservation enforcement comes later.
    public boolean hasConflict(long resourceId, TimeSlot requested) {
        Objects.requireNonNull(requested, "Requested time slot is required");
        return findAll().stream()
                .filter(booking -> booking.getResource().getId() == resourceId)
                .filter(booking -> booking.getStatus().blocksSlot())
                .anyMatch(booking -> booking.getSlot().overlaps(requested));
    }
}
