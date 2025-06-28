package com.sametkeskin.movie_reservation_api.exception;

public class NotAuthorizedException extends RuntimeException {
    public NotAuthorizedException(String message) {
        super(message, null, false, false);
    }
}