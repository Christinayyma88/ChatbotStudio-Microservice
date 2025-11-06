package com.chatbot.microservice.exception;

public class CustomException extends RuntimeException {
    
    private String errorCode;
    private int statusCode;

    public CustomException(String message) {
        super(message);
        this.statusCode = 500;
    }

    public CustomException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
        this.statusCode = 500;
    }

    public CustomException(String message, String errorCode, int statusCode) {
        super(message);
        this.errorCode = errorCode;
        this.statusCode = statusCode;
    }

    public CustomException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = 500;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }
}
