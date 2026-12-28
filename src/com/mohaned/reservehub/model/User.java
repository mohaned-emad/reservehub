package com.mohaned.reservehub.model;

import java.util.Locale;

public class User {
    private final long id;
    private String name;
    private final String email;
    private boolean active;

    public User(long id, String name, String email){
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid User ID");
        }
        if (email == null || email.isBlank()){
            throw new IllegalArgumentException("Email is required");
        }

        this.id = id;
        setName(name);
        this.email = email.strip().toLowerCase(Locale.ROOT);
        this.active = true;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name is required");
        this.name = name.strip();
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    public void activate(){
        this.active = true;
    }

    public void deactivate(){
        this.active = false;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", active=" + active +
                '}';
    }
}
