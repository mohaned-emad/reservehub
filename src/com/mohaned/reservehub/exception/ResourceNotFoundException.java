package com.mohaned.reservehub.exception;

public class ResourceNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ResourceNotFoundException(long id) {
        super("Resource " + id + " was not found");
    }
}
