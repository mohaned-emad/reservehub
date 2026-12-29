package com.mohaned.reservehub.repository;

import com.mohaned.reservehub.model.Resource;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class ResourceRepository extends InMemoryRepository<Resource, Long> {
    public ResourceRepository() {
        super(Resource::getId);
    }

    public List<Resource> findSuitable(int attendees) {
        List<Resource> matches = new ArrayList<>();

        if (attendees <= 0)
            return List.of();

        for (Resource resource : findAll()) {
            if (resource.canAccommodate(attendees))
                matches.add(resource);
        }
        matches.sort(Comparator.comparingInt(Resource::getCapacity).thenComparingLong(Resource::getId));
        return List.copyOf(matches);
    }

    public List<Resource> findByCategoryId(long categoryId) {
        List<Resource> matches = new ArrayList<>();
        for (Resource resource : findAll()){
            if (resource.getCategory().getId() == categoryId)
                matches.add(resource);
        }
        return List.copyOf(matches);
    }
}
