package com.mohaned.reservehub.model;

public class Resource {
    private final long id;
    private String name;
    private int capacity;
    private Category category;
    private boolean active;

    public Resource(long id, String name, int capacity, Category category) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid User ID");
        }

        this.id = id;
        setName(name);
        setCapacity(capacity);
        changeCategory(category);
        this.active = true;
    }

    public void setName(String name) {
        if(name == null || name.isBlank())
            throw new IllegalArgumentException("Name is required");
        this.name = name.strip();
    }

    public void setCapacity(int capacity) {
        if(capacity <= 0)
            throw new IllegalArgumentException("Invalid Capacity");

        this.capacity = capacity;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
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

    public Category getCategory() {
        return category;
    }

    public void changeCategory(Category category) {
        if (category == null || !category.isActive())
            throw new IllegalArgumentException("Category cannot be null");
        this.category = category;
    }

    public boolean canAccommodate(int attendees) {

        return active
                && attendees > 0
                && attendees <= capacity;
    }

    @Override
    public String toString() {
        return "Resource{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", capacity=" + capacity +
                ", active=" + active +
                '}';
    }
}
