package com.T2T.TRANSLATE.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class CustomException extends RuntimeException {

    private final String errorCode;
    private final HttpStatus status;

    public CustomException(String message, String errorCode, HttpStatus status) {
        super(message);
        this.errorCode = errorCode;
        this.status = status;
    }

    public CustomException(String message, String errorCode, HttpStatus status, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.status = status;
    }

    // Factory methods for common cases

    public static CustomException resourceNotFoundException(String reason) {
        return new CustomException(
                reason,
                "NOT_FOUND",
                HttpStatus.NOT_FOUND
        );
    }


    public static CustomException resourceAlreadyExistsException(String reason) {
        return new CustomException(
                reason,
                "ALREADY_EXISTS",
                HttpStatus.BAD_REQUEST
        );
    }


    public static CustomException wrongArgumentException(String reason) {
        return new CustomException(
                reason,
                "BAD_REQUEST",
                HttpStatus.BAD_REQUEST
        );
    }
}
