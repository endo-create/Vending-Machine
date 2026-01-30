package com.Lanza.Vending.Machine.exception;

public class WrongQuantityException extends RuntimeException {
    public WrongQuantityException(String message) {
        super(message);
    }
}
