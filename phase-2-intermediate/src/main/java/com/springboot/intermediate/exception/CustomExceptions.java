package com.springboot.intermediate.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception classes for demonstrating exception handling
 */

/**
 * Exception thrown when a requested resource is not found
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {
    private String resourceName;
    private String fieldName;
    private Object fieldValue;

    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s not found with %s : '%s'", resourceName, fieldName, fieldValue));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

    public String getResourceName() { return resourceName; }
    public String getFieldName() { return fieldName; }
    public Object getFieldValue() { return fieldValue; }
}

/**
 * Exception thrown when there's a conflict with the current state of a resource
 */
@ResponseStatus(value = HttpStatus.CONFLICT)
class ResourceConflictException extends RuntimeException {
    private String resourceName;
    private String message;

    public ResourceConflictException(String resourceName, String message) {
        super(String.format("Conflict with %s: %s", resourceName, message));
        this.resourceName = resourceName;
        this.message = message;
    }

    public String getResourceName() { return resourceName; }
    @Override
    public String getMessage() { return message; }
}

/**
 * Exception thrown when there's a business logic validation error
 */
@ResponseStatus(value = HttpStatus.BAD_REQUEST)
class BusinessValidationException extends RuntimeException {
    private String errorCode;
    private String details;

    public BusinessValidationException(String message) {
        super(message);
    }

    public BusinessValidationException(String message, String errorCode, String details) {
        super(message);
        this.errorCode = errorCode;
        this.details = details;
    }

    public String getErrorCode() { return errorCode; }
    public String getDetails() { return details; }
}

/**
 * Exception thrown when user is not authorized to access a resource
 */
@ResponseStatus(value = HttpStatus.FORBIDDEN)
class UnauthorizedException extends RuntimeException {
    private String action;
    private String resource;

    public UnauthorizedException(String message) {
        super(message);
    }

    public UnauthorizedException(String action, String resource) {
        super(String.format("Not authorized to %s %s", action, resource));
        this.action = action;
        this.resource = resource;
    }

    public String getAction() { return action; }
    public String getResource() { return resource; }
}

/**
 * Exception thrown when external service is unavailable
 */
@ResponseStatus(value = HttpStatus.SERVICE_UNAVAILABLE)
class ServiceUnavailableException extends RuntimeException {
    private String serviceName;

    public ServiceUnavailableException(String serviceName, String message) {
        super(String.format("Service %s is unavailable: %s", serviceName, message));
        this.serviceName = serviceName;
    }

    public String getServiceName() { return serviceName; }
}