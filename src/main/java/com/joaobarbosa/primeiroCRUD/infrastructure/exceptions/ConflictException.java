package com.joaobarbosa.primeiroCRUD.infrastructure.exceptions;

public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }

    public ConflictException(String message, Throwable Throwable) {
        super(message, Throwable);
    }
}
