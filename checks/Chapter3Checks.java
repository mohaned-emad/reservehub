import com.mohaned.reservehub.exception.*;
import com.mohaned.reservehub.model.*;
import com.mohaned.reservehub.repository.*;
import java.time.*;
import java.util.*;

public class Chapter3Checks {
    private static int passed;
    private static final Instant BASE = Instant.parse("2030-01-15T08:00:00Z");

    private static TimeSlot slot(int startMinute, int endMinute) {
        return new TimeSlot(BASE.plusSeconds(startMinute * 60L), BASE.plusSeconds(endMinute * 60L));
    }

    private static void check(String label, boolean ok) {
        if (!ok) throw new AssertionError(label);
        System.out.println("PASS " + (++passed) + "  " + label);
    }

    private static void expect(String label, Class<? extends RuntimeException> error, Runnable task) {
        try {
            task.run();
        } catch (RuntimeException ex) {
            if (!error.isInstance(ex)) throw ex;
            check(label, true);
            return;
        }
        throw new AssertionError(label + " expected " + error.getSimpleName());
    }

    public static void main(String[] args) {
        UserRepository users = new UserRepository();
        User mo = users.save(new User(1000, "Mohaned", "mo@example.com"));
        User ali = users.save(new User(2000, "Ali", "ali@example.com"));
        ali.deactivate();
        check("active users only", users.findAllActive().equals(List.of(mo)));
        check("index still finds inactive users", users.findByEmail(" ALI@EXAMPLE.COM ").orElseThrow() == ali);
        ali.activate();

        ResourceRepository rooms = new ResourceRepository();
        Category labs = new Category(1000, "Labs");
        Resource a = rooms.save(new Resource(1, "Lab A", 24, labs));
        Resource b = rooms.save(new Resource(2, "Lab B", 12, new Category(2000,"Study")));
        check("category filter", rooms.findByCategoryId(1000).equals(List.of(a)));
        check("capacity sort", rooms.findSuitable(10).equals(List.of(b,a)));
        check("required resource exists", rooms.getRequired(1) == a);
        expect("specific missing resource exception", ResourceNotFoundException.class, () -> rooms.getRequired(3));

        TimeSlot hour = slot(0,60);
        expect("zero duration", IllegalArgumentException.class, () -> slot(5,5));
        expect("backwards interval", IllegalArgumentException.class, () -> slot(60,0));
        expect("missing end", NullPointerException.class, () -> new TimeSlot(BASE,null));
        check("duration", hour.duration().equals(Duration.ofHours(1)));
        check("equal slots", hour.equals(slot(0,60)) && hour.overlaps(slot(0,60)));
        check("partial overlap in both directions", hour.overlaps(slot(45,75)) && slot(45,75).overlaps(hour));
        check("contained and enclosing", hour.overlaps(slot(10,20)) && hour.overlaps(slot(-5,70)));
        check("adjacent slots", !hour.overlaps(slot(60,75)) && !hour.overlaps(slot(-15,0)));
        check("gap", !hour.overlaps(slot(75,90)));

        BookingRepository bookings = new BookingRepository();
        check("empty schedule", !bookings.hasConflict(1,hour) && bookings.countByStatus().isEmpty());
        Booking first = bookings.save(new Booking(1,mo,a,5,hour));
        check("pending holds room", first.getStatus() == BookingStatus.PENDING && bookings.hasConflict(1,slot(10,20)));
        check("rooms independent", !bookings.hasConflict(2,hour));
        check("back-to-back allowed", !bookings.hasConflict(1,slot(60,90)));
        expect("pending cannot complete", InvalidBookingStateException.class, first::complete);
        first.confirm();
        check("confirmed holds room", bookings.hasConflict(1,slot(-10,10)));
        expect("no double confirmation", InvalidBookingStateException.class, first::confirm);
        Booking second = bookings.save(new Booking(2,ali,b,3,hour));
        second.confirm();
        Booking third = bookings.save(new Booking(3,mo,a,7,slot(60,90)));
        third.confirm();
        Booking fourth = bookings.save(new Booking(4,ali,a,9,slot(90,120)));
        check("sum only confirmed for this room", bookings.confirmedAttendees(1)==12);
        check("grouping retains history order", bookings.groupByUserId().equals(Map.of(1000L,List.of(first,third),2000L,List.of(second,fourth))));
        check("typed status counts", bookings.countByStatus().equals(Map.of(BookingStatus.CONFIRMED,3L,BookingStatus.PENDING,1L)));
        first.cancel();
        check("cancelled releases room", !bookings.hasConflict(1,hour));
        expect("cancelled cannot confirm", InvalidBookingStateException.class, first::confirm);
        third.complete();
        check("completed releases room", !bookings.hasConflict(1,slot(60,90)));
        expect("completed cannot cancel", InvalidBookingStateException.class, third::cancel);
        check("zero confirmed after changes", bookings.confirmedAttendees(1)==0);
        check("history still includes closed bookings", bookings.findByUserId(1000).equals(List.of(first, third)));
        System.out.println("All " + passed + " Chapter 3 checks passed.");
    }
}
