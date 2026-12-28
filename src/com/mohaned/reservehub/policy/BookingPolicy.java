package com.mohaned.reservehub.policy;

import com.mohaned.reservehub.model.Resource;
import com.mohaned.reservehub.model.User;

public class BookingPolicy {
    public static final int MAX_ATTENDEES = 50;

    public boolean canCreateBooking(
            User user,
            Resource resource,
            int attendees
    ) {
        return isUserEligible(user)
                && attendees <= MAX_ATTENDEES
                && isResourceEligible(resource, attendees);
    }

    private boolean isUserEligible(User user) {
        return user != null && user.isActive();
    }

    private boolean isResourceEligible(Resource resource, int attendees) {
        return resource != null && resource.canAccommodate(attendees);
    }
}
