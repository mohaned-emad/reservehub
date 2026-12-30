package com.mohaned.reservehub.query;

import com.mohaned.reservehub.model.Resource;
import com.mohaned.reservehub.model.TimeSlot;
import com.mohaned.reservehub.repository.BookingRepository;
import com.mohaned.reservehub.repository.ResourceRepository;

import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public final class ResourceSearch {
    private final ResourceRepository resourceRepository;
    private final BookingRepository bookingRepository;

    public ResourceSearch(ResourceRepository resourceRepository, BookingRepository bookingRepository) {
        this.resourceRepository = Objects.requireNonNull(resourceRepository);
        this.bookingRepository = Objects.requireNonNull(bookingRepository);
    }

    public Optional<Resource> findBestAvailableResource(int attendees, TimeSlot requested) {
        Objects.requireNonNull(requested);

        if(attendees <= 0) {
            return Optional.empty();
        }

        Set<Long> blockedIds = bookingRepository.findAll().stream()
                .filter(booking -> booking.getStatus().blocksSlot())
                .filter(booking -> booking.getSlot().overlaps(requested))
                .map(booking -> booking.getResource().getId())
                .collect(Collectors.toSet());

        return resourceRepository.findSuitable(attendees)
                .stream()
                .filter(resource -> resource.canAccommodate(attendees))
                .filter(resource -> !blockedIds.contains(resource.getId()))
                .min(Comparator.comparingInt(Resource::getCapacity).thenComparingLong(Resource::getId));
    }
}
