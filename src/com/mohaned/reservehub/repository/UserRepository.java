package com.mohaned.reservehub.repository;

import com.mohaned.reservehub.model.User;

import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

public final class UserRepository extends InMemoryRepository<User, Long>{
    public UserRepository(){
        super(User::getId);
    }

    public Optional<User> findByEmail(String email){
        String key = Objects.requireNonNull(email).toLowerCase(Locale.ROOT).strip();
        for (User user : findAll()){
            if(user.getEmail().equals(key)){
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    @Override
    public User save(User user){
        Optional<User> newUser = findByEmail(user.getEmail());
        if(newUser.isPresent() && newUser.get().getId() != user.getId()){
            throw new IllegalArgumentException("Email already in use");
        }
        return super.save(user);
    }
}