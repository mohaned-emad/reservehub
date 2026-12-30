import java.time.Instant;
import com.mohaned.reservehub.model.*;
import com.mohaned.reservehub.policy.BookingPolicy;
import com.mohaned.reservehub.repository.*;
import java.util.*;

public class Chapter2Checks {
    static int passed;
    static void check(String label, boolean ok) {
        if (!ok) throw new AssertionError(label);
        System.out.println("PASS " + (++passed) + "  " + label);
    }
    static void expect(String label, Class<? extends RuntimeException> error, Runnable action) {
        try { action.run(); }
        catch (RuntimeException e) {
            if (!error.isInstance(e)) throw e;
            check(label, true);
            return;
        }
        throw new AssertionError(label + " should throw " + error.getSimpleName());
    }

    public static void main(String[] args) {
        Repository<Category, Long> categories = new CategoryRepository();
        Category lab = new Category(9, "Lab");
        Category hall = new Category(2, "Hall");
        check("empty repository", categories.count() == 0);
        check("absent ID", categories.findById(55L).isEmpty());
        check("return saved object", categories.save(lab) == lab);
        List<Category> snapshot = categories.findAll();
        categories.save(hall);
        check("snapshot size stays fixed", snapshot.size() == 1);
        check("insertion order", categories.findAll().equals(List.of(lab, hall)));
        expect("unmodifiable snapshot", UnsupportedOperationException.class, snapshot::clear);
        Category updated = new Category(9, "New lab");
        categories.save(updated);
        check("replace by ID", categories.count() == 2 && categories.findById(9L).orElseThrow() == updated);
        check("replacement retains position", categories.findAll().getFirst() == updated);
        check("delete existing", categories.deleteById(2L));
        check("delete missing", !categories.deleteById(2L) && categories.count() == 1);
        expect("null entity", NullPointerException.class, () -> categories.save(null));
        expect("null ID", NullPointerException.class, () -> categories.findById(null));

        UserRepository users = new UserRepository();
        User mo = new User(1, "Mo", "mo@example.com");
        User ali = new User(2, "Ali", "ali@example.com");
        users.save(mo);
        users.save(ali);
        check("normalized lookup", users.findByEmail(" MO@Example.com ").orElseThrow() == mo);
        check("missing email", users.findByEmail("other@example.com").isEmpty());
        users.save(mo);
        check("same user can save again", users.count() == 2);
        expect("duplicate email", IllegalArgumentException.class,
                () -> users.save(new User(3, "Other", " MO@example.com ")));
        expect("replacement cannot steal email", IllegalArgumentException.class,
                () -> users.save(new User(2, "Ali", "mo@example.com")));
        check("failed write leaves data intact", users.count() == 2 && users.findById(2L).orElseThrow() == ali);

        ResourceRepository rooms = new ResourceRepository();
        Resource big = new Resource(3, "Big", 100, hall);
        Resource b = new Resource(2, "B", 20, lab);
        Resource a = new Resource(1, "A", 20, lab);
        rooms.save(big);
        rooms.save(b);
        rooms.save(a);
        check("capacity then ID", rooms.findSuitable(20).equals(List.of(a,b,big)));
        check("invalid attendance", rooms.findSuitable(0).isEmpty());
        check("search keeps original order", rooms.findAll().equals(List.of(big,b,a)));
        BookingPolicy policy = new BookingPolicy();
        check("capacity and policy are distinct", rooms.findSuitable(51).equals(List.of(big))
                && !policy.canCreateBooking(mo,big,51));
        lab.deactivate();
        check("inactive category", rooms.findSuitable(10).equals(List.of(big)));
        lab.activate();
        big.deactivate();
        check("inactive resource", rooms.findSuitable(21).isEmpty());
        big.activate();

        BookingRepository bookings = new BookingRepository();
        Instant start = Instant.parse("2030-01-15T08:00:00Z");
        TimeSlot morning = new TimeSlot(start, start.plusSeconds(3600));
        TimeSlot next = new TimeSlot(morning.end(), morning.end().plusSeconds(3600));
        Booking first = new Booking(1, mo, a, 5, morning);
        Booking second = new Booking(2, ali, a, 8, next);
        Booking third = new Booking(3, mo, big, 10, next);
        bookings.save(first);
        bookings.save(second);
        bookings.save(third);
        first.cancel();
        check("history includes cancelled", bookings.findByUserId(1).equals(List.of(first,third)));
        check("other user isolated", bookings.findByUserId(2).equals(List.of(second)));
        check("unknown user", bookings.findByUserId(99).isEmpty());
        System.out.println("All " + passed + " checks passed.");
    }
}
