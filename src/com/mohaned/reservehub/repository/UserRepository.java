package com.mohaned.reservehub.repository;

import com.mohaned.reservehub.model.User;

import java.util.*;

public final class UserRepository extends InMemoryRepository<User, Long> {
    public UserRepository() {
        super(User::getId);
    }

    private final Map<String, Long> userIdByEmail = new HashMap<>();

    public Optional<User> findByEmail(String email) {
        String key = Objects.requireNonNull(email).toLowerCase(Locale.ROOT).strip();

        Long id = userIdByEmail.get(key);

        if (id == null) {
            return Optional.empty();
        }
        return findById(id);
    }

    @Override
    public User save(User user) {
        Objects.requireNonNull(user);

        long id = user.getId();
        String email = user.getEmail();
        Long ownerId = userIdByEmail.get(email);

        if (ownerId != null && ownerId != id) {
            throw new IllegalArgumentException("Email already in use");
        }

        Optional<User> prev = findById(id);
        super.save(user);

        if (prev.isPresent() && !prev.get().getEmail().equals(email)) {
            userIdByEmail.remove(prev.get().getEmail());
        }

        userIdByEmail.put(email, id);

        return user;
    }

    @Override
    public boolean deleteById(Long id) {
        Optional<User> user = findById(id);

        if (user.isEmpty()) {
            return false;
        }
        super.deleteById(id);

        userIdByEmail.remove(user.get().getEmail());

        return true;
    }

    public List<User> findAllActive() {
        List<User> activeUsers = new ArrayList<>();

        for (User user : findAll()){
            if(user.isActive())
                activeUsers.add(user);
        }

        return List.copyOf(activeUsers);
    }
}