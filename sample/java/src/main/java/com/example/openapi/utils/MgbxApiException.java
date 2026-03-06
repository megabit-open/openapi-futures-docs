package com.example.openapi.utils;

/**
 * API 异常
 */
public class MgbxApiException extends RuntimeException {

    public MgbxApiException(String message) {
        super(message);
    }

    public MgbxApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
