package com.session02.ex05.exception;

public class ForbiddenWishException extends RuntimeException {
    public ForbiddenWishException(String message) {
        super(message);
    }
}