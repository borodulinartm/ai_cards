package com.demo.aitool.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Global exception handler
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorResponse {

    /**
     * Error code
     */
    private Integer code;

    /**
     * Error message
     */
    private String message;
}