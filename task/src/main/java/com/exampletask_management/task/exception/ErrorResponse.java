package com.exampletask_management.task.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter

public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;

    private Map<String, String> errors;
    public ErrorResponse() {
    }

    // Constructor for normal exceptions
    public ErrorResponse(LocalDateTime timestamp, int status,
                         String error, String message) {

        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
    }

    // Constructor for validation exceptions
    public ErrorResponse(LocalDateTime timestamp, int status,
                         String error, String message,
                         Map<String, String> errors) {

        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.errors = errors;
    }

}
