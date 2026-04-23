package com.hng.internship.profile_intelligence.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

public class BadQueryException extends RuntimeException {
    public BadQueryException(String message) {
        super(message);
    }
}
