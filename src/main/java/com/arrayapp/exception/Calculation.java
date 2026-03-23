package com.arrayapp.exception;

public class Calculation extends Exception {
    public Calculation(String message) {
        super(message);
    }

    public Calculation(String message, Throwable cause) {
        super(message, cause);
    }
}