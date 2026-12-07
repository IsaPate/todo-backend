package com.example.todoboard.exception;

public class MissingException extends RuntimeException {
    public MissingException(String item, Integer id) {
        super(item + " " + "[" + id + "] not found.");
    }
}
