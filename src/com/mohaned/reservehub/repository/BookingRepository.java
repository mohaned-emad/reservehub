package com.mohaned.reservehub.repository;

import com.mohaned.reservehub.model.Booking;

import java.util.ArrayList;
import java.util.List;

public final class BookingRepository extends InMemoryRepository<Booking, Long> {
    public BookingRepository(){
        super(Booking::getId);
    }

    public List<Booking> findByUserId(long userId){
        List<Booking> bookings = new ArrayList<>();
        for (Booking booking : findAll()){
            if(booking.getUser().getId() == userId)
                bookings.add(booking);
        }
        return List.copyOf(bookings);
    }
}
