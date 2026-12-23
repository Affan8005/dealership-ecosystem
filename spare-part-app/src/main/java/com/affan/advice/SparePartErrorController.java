package com.affan.advice;

import com.affan.exception.SparePartNotFoundException;
import com.affan.exception.UserNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class SparePartErrorController {

    private static final Logger log = LoggerFactory.getLogger(SparePartErrorController.class);

    @ExceptionHandler(SparePartNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleSparePartNotFoundException(SparePartNotFoundException exception) {

        ErrorDetails details = new ErrorDetails();

        details.setMessage(exception.getMessage());

        details.setStatusCode(404);

        details.setTimeStamp(LocalDateTime.now());

        log.debug("Spare part lookup failed");

        return new ResponseEntity<>(details, HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDetails> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {

//        details.setMessage("Invalid Input");
//        FieldError fieldError = exception.getBindingResult().getFieldError(); // for single field extraction

        ErrorDetails details = new ErrorDetails();

        Map<String, String> beanErrors = new HashMap<>();

        List<FieldError> fieldErrors =
                exception.getBindingResult().getFieldErrors(); // for all fields

        for(FieldError fieldError : fieldErrors) {
            beanErrors.put(fieldError.getField(), fieldError.getDefaultMessage());

        }

        details.setBeanError(beanErrors);

        details.setMessage("Invalid Bean Sent");

        details.setStatusCode(400);

        details.setTimeStamp(LocalDateTime.now());

        log.warn("Request validation failed for fields: {}", beanErrors.keySet());

        return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleUserNotFoundException(UserNotFoundException exception) {

        ErrorDetails details = new ErrorDetails();

        details.setMessage(exception.getMessage());

        details.setStatusCode(404);

        details.setTimeStamp(LocalDateTime.now());

        log.debug("User lookup failed");

        return new ResponseEntity<>(details, HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorDetails> handleBadCredentials(BadCredentialsException exception) {

        ErrorDetails details = new ErrorDetails();

        details.setMessage("Invalid username or password");

        details.setStatusCode(401);

        details.setTimeStamp(LocalDateTime.now());

        log.warn("User authentication failed");

        return new ResponseEntity<>(details, HttpStatus.UNAUTHORIZED);

    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorDetails> handleAccessDenied(
            AccessDeniedException exception) {

        ErrorDetails details = new ErrorDetails();

        details.setMessage(exception.getMessage());

        details.setStatusCode(403);

        details.setTimeStamp(LocalDateTime.now());

        log.warn("Access denied");

        return new ResponseEntity<>(details, HttpStatus.FORBIDDEN);

    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorDetails> handleNoResourceFound(NoResourceFoundException exception) {

        ErrorDetails details = new ErrorDetails();

        details.setMessage("Endpoint not found");

        details.setStatusCode(404);

        details.setTimeStamp(LocalDateTime.now());

        log.debug("Endpoint not found");

        return new ResponseEntity<>(details, HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleException(Exception exception) {

        ErrorDetails details = new ErrorDetails();

        details.setMessage("An unexpected error occurred");

        details.setStatusCode(500);

        details.setTimeStamp(LocalDateTime.now());

        log.error("Unexpected application error ", exception);

        return new ResponseEntity<>(details, HttpStatus.INTERNAL_SERVER_ERROR);

    }

}
