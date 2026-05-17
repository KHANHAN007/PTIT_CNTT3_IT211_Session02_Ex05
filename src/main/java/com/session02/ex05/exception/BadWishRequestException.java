package com.session02.ex05.exception;

public class BadWishRequestException extends RuntimeException {
    public BadWishRequestException(String message) {
        super(message);
    }
}