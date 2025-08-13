package org.example.exception;

public class LetterWasAlreadyOpenException extends Exception {
    public LetterWasAlreadyOpenException(String message) {
        super(message);
    }
}
