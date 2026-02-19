package com.rest.example.exception;

public enum ExceptionResponse {

    BOOK_NOT_FOUND("Book not found");

    private final String message;

    ExceptionResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
