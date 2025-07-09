package com.sametkeskin.movie_reservation_api.exception;

public class NotAvailableException extends RuntimeException {
    public NotAvailableException(String message) {
        super(message, null, false, false);
    }

}
