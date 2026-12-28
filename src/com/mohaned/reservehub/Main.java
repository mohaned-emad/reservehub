package com.mohaned.reservehub;

import com.mohaned.reservehub.model.Booking;
import com.mohaned.reservehub.model.Resource;
import com.mohaned.reservehub.model.User;
import com.mohaned.reservehub.model.Category;

public class Main {

    public static void main(String[] args) {

        User user = new User(
                1L,
                "Mohaned Emad",
                "  Mohaned@Example.COM "
        );

        Category category = new Category(
                1L,
                "Laboratories",
                "University laboratories"
        );

        Resource resource = new Resource(
                1L,
                "Computer Laboratory",
                30,
                category
        );

        Booking booking = new Booking(
                1L,
                user,
                resource,
                15
        );

        System.out.println(user);

        System.out.println(resource);

        System.out.println(booking);

        booking.confirm();

        System.out.println(booking);

        booking.cancel();

        System.out.println(booking);
    }
}