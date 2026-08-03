package com.affan.advice;

import com.affan.controller.SparePartController;
import com.affan.exception.SparePartNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice(basePackageClasses = SparePartController.class)
public class SparePartErrorController {

    @ExceptionHandler(SparePartNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleSparePartNotFoundException(SparePartNotFoundException exception) {

        ErrorDetails details = new ErrorDetails();
        details.setMessage(exception.getMessage());
        details.setStatusCode(404);
        details.setTimeStamp(LocalDateTime.now());

        return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleException(Exception exception) {
        ErrorDetails details = new ErrorDetails();
        details.setMessage(exception.getMessage());
        details.setStatusCode(404);
        details.setTimeStamp(LocalDateTime.now());

        return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);
    }


}
