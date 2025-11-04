package com.T2T.TRANSLATE.constants;

public class ErrorMessage {
    // Validation Errors
    public static final String VALIDATION_ERROR = "Validation failed. Please check your input.";
    // API Request Errors
    public static final String INVALID_REQUEST_BODY = "Invalid request body.";
    public static final String METHOD_NOT_ALLOWED = "Request method not allowed.";
    public static final String MISSING_REQUEST_PARAMETER = "Missing required parameter.";
    public static final String INVALID_REQUEST_PARAMETER = "Invalid request parameter.";
    public static final String NOT_FOUND = "Requested resource not found.";
    public static final String DATABASE_CONSTRAINT_VIOLATION = "Request could not be processed due to database rules.";
    public static final String MISSING_REQUEST = "Missing request part.";
    public static final String INVALID_MEDIA_TYPE = "Unsupported media type.";
    public static final String INTERNAL_SERVER_ERROR = "Something went wrong. Please try again later.";

    private ErrorMessage() {

    }
}
