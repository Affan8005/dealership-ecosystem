package com.affan.advice;

import java.time.LocalDateTime;
import java.util.Map;

public class ErrorDetails {

    private String message;

    private Integer statusCode;

    private LocalDateTime timeStamp;

    private Map<String, String> beanError;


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

    public Map<String, String> getBeanError() {
        return beanError;
    }

    public void setBeanError(Map<String, String> beanError) {
        this.beanError = beanError;
    }
}
