package com.example.todoboard.exception;

public class UserException extends RuntimeException {
    public UserException(Integer id) {
        super("User " + "[" + id + "] not found.");
    }
}
