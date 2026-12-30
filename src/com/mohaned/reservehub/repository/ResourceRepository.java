package com.mohaned.reservehub.repository;

import com.mohaned.reservehub.exception.ResourceNotFoundException;
import com.mohaned.reservehub.model.Resource;
import com.mohaned.reservehub.model.TimeSlot;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class ResourceRepository extends InMemoryRepository<Resource, Long> {
    public ResourceRepository() {
        super(Resource::getId);
    }

    public List<Resource> findSuitable(int attendees) {
        return findAll().stream()
                .filter(resource -> resource.canAccommodate(attendees))
                .sorted(Comparator.comparingInt(Resource::getCapacity).thenComparingLong(Resource::getId))
                .toList();
    }

    public List<Resource> findByCategoryId(long categoryId) {
        return findAll().stream()
                .filter(resource -> resource.getCategory().getId() == categoryId)
                .toList();
    }

    public Optional<Resource> findLargestResource() {
        return findAll().stream()
                .filter(resource -> resource.isActive() && resource.getCategory().isActive())
                .max(Comparator.comparingInt(Resource::getCapacity));
    }

    public Resource getRequired(long id) {
        return findById(id).orElseThrow(() -> new ResourceNotFoundException(id));
    }
}
