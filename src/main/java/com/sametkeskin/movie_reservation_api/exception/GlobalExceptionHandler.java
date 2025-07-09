package com.sametkeskin.movie_reservation_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public AlreadyExistsException handleAlreadyExistsException(AlreadyExistsException exception) {
        return exception;
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public NotFoundException handleNotFoundException(NotFoundException exception) {
        return exception;
    }

    @ExceptionHandler(NotAuthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public NotAuthorizedException handleNotAuthorizedException(NotAuthorizedException exception) {
        return exception;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public IllegalArgumentException handleIllegalArgumentException(IllegalArgumentException exception) {
        return exception;
    }

    @ExceptionHandler(ConflictException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ConflictException handleConflictException(ConflictException exception) {
        return exception;
    }

    @ExceptionHandler(NotNullException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public NotNullException handleNotNullException(NotNullException exception) {
        return exception;
    }

    @ExceptionHandler(LogicException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public LogicException handleLogicException(LogicException exception) {
        return exception;
    }

    @ExceptionHandler(NotAvailableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public NotAvailableException handleNotAvailableException(NotAvailableException exception) {
        return exception;
    }

}