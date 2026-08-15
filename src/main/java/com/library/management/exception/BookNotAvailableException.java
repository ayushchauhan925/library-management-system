package com.library.management.exception;

public class BookNotAvailableException extends RuntimeException {

    public BookNotAvailableException(String message) {
        super(message);
    }

    public static BookNotAvailableException forBook(String title) {
        return new BookNotAvailableException("No available copies of \"" + title + "\" at this time");
    }
}