package com.affan.advice;

import com.affan.exception.ServiceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ServicingErrorHandler {

    @ExceptionHandler(ServiceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleServiceNotFoundException(ServiceNotFoundException exception) {

        ErrorDetails details = new ErrorDetails();

        details.setMessage(exception.getMessage());
        details.setStatusCode(404);
        details.setTimeStamp(LocalDateTime.now());

        return new ResponseEntity<>(details, HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleException(Exception exception) {
        ErrorDetails details = new ErrorDetails();
        details.setMessage(exception.getMessage());
        details.setStatusCode(400);
        details.setTimeStamp(LocalDateTime.now());

        return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);
    }

}
