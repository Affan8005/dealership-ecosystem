package com.affan.advice;

import java.time.LocalDateTime;

public class ErrorDetails {

    private String message;

    private Integer statusCode;

    private LocalDateTime timeStamp;

    public ErrorDetails(String error, String message, LocalDateTime now) {
        // FOR NOW NO USE BUT WHO KNOW WHAT FUTURE HOLDS
    }

    public ErrorDetails() {

    }

    public String getMessage() {

        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
