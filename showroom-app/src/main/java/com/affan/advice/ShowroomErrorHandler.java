package com.affan.advice;

import com.affan.exception.CarNotfoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ShowroomErrorHandler {

    @ExceptionHandler(CarNotfoundException.class)
    public ResponseEntity<ErrorDetails> handleCarNotfoundException(CarNotfoundException exception) {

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
