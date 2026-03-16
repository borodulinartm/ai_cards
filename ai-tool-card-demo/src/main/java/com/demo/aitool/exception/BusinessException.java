package com.demo.aitool.exception;

/**
 * Business exception for AI Tool Card application
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
public class BusinessException extends RuntimeException {

    /**
     * Constructs a new BusinessException with the specified message
     *
     * @param message the detail message
     */
    public BusinessException(String message) {
        super(message);
    }

    /**
     * Constructs a new BusinessException with the specified message and cause
     *
     * @param message the detail message
     * @param cause   the cause of the exception
     */
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}