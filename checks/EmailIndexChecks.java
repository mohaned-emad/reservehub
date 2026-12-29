import com.mohaned.reservehub.model.User;
import com.mohaned.reservehub.repository.UserRepository;

public class EmailIndexChecks {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        System.out.println("PASS " + (++passed) + "  " + name);
    }

    public static void main(String[] args) {
        UserRepository users = new UserRepository();
        User original = new User(1000L, "Mo", " Mo@example.com ");
        users.save(original);
        check("normalized lookup", users.findByEmail(" MO@EXAMPLE.COM ").orElseThrow() == original);

        User updated = new User(1000L, "Mohaned", "mo@example.com");
        users.save(updated);
        check("same ID and email return latest object", users.findByEmail("mo@example.com").orElseThrow() == updated);

        User moved = new User(1000L, "Mohaned", "new@example.com");
        users.save(moved);
        check("old key removed", users.findByEmail("mo@example.com").isEmpty());
        check("replacement indexed", users.findByEmail("new@example.com").orElseThrow() == moved && users.count() == 1);

        User other = new User(2000L, "Ali", "mo@example.com");
        users.save(other);
        check("another ID can claim released address", users.findByEmail("mo@example.com").orElseThrow() == other);
        try {
            users.save(new User(1000L, "Mo", " MO@example.com "));
            throw new AssertionError("Duplicate email accepted");
        } catch (IllegalArgumentException expected) {
            check("failed replacement preserves both mappings",
                    users.findByEmail("new@example.com").orElseThrow() == moved
                    && users.findByEmail("mo@example.com").orElseThrow() == other);
        }
        check("delete existing user", users.deleteById(1000L));
        check("repeat delete returns false", !users.deleteById(1000L));
        check("deleted email no longer finds a user", users.findByEmail("new@example.com").isEmpty());
        User third = new User(3000L, "Salma", "new@example.com");
        users.save(third);
        check("email reusable after deletion", users.findByEmail("new@example.com").orElseThrow() == third);
        System.out.println("All " + passed + " email index checks passed.");
    }
}
