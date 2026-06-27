package com.musicapi.core.exceptions;

public class MusicNotFoundException extends RuntimeException {
    public MusicNotFoundException(String message) {
        super(message);
    }
    public MusicNotFoundException(Long id) {
        super("Music not found with id: " + id);
    }
}
