package com.Lanza.Vending.Machine.exception;

public class InsufficentFundsException extends RuntimeException {
    public InsufficentFundsException(String message) {
        super(message);
    }
}
