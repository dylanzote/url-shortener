package com.portagecybertech.urlshortenerservice.exceptions;


import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@Slf4j
@RestControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(value = FunctionalError.class)
    @ResponseStatus(BAD_REQUEST)
    public ErrorMessage badRequestException(final FunctionalError e) {
        return new ErrorMessage(BAD_REQUEST.value(), e.getMessage());
    }

}
