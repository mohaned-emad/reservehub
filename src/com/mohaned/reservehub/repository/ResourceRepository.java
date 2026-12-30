package com.mohaned.reservehub.repository;

import com.mohaned.reservehub.exception.ResourceNotFoundException;
import com.mohaned.reservehub.model.Resource;
import java.util.Comparator;
import java.util.List;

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

    public Resource getRequired(long id) {
        return findById(id).orElseThrow(() -> new ResourceNotFoundException(id));
    }
}
