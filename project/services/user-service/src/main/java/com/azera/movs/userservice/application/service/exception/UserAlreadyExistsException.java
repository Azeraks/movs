package com.azera.movs.userservice.application.service.exception;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String discordId) {
        super("User already exists: " + discordId);
    }
}
