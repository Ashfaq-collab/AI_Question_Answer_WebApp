
package com.aiapp.ai_question_answer.exception;

import com.aiapp.ai_question_answer.dto.ApiError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Handles DTO validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationException(
            MethodArgumentNotValidException ex
    ) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("Invalid request data.");

        ApiError error = new ApiError(
                400,
                message
        );

        return ResponseEntity
                .badRequest()
                .body(error);
    }

    // Handles invalid JSON and invalid enum values
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleInvalidRequest(
            HttpMessageNotReadableException ex
    ) {

        ApiError error = new ApiError(
                400,
                "Invalid request body. Check your JSON and provider value."
        );

        return ResponseEntity
                .badRequest()
                .body(error);
    }

    // Handles HTTP errors returned by AI providers
    @ExceptionHandler(RestClientResponseException.class)
    public ResponseEntity<ApiError> handleAIProviderHttpException(
            RestClientResponseException ex
    ) {

        logger.error(
                "AI provider returned HTTP status: {}",
                ex.getStatusCode()
        );

        ApiError error = new ApiError(
                502,
                "AI service returned an error. Please try again."
        );

        return ResponseEntity
                .status(HttpStatus.BAD_GATEWAY)
                .body(error);
    }

    // Handles other RestClient communication errors
    @ExceptionHandler(RestClientException.class)
    public ResponseEntity<ApiError> handleRestClientException(
            RestClientException ex
    ) {

        logger.error("AI provider communication failed.", ex);

        ApiError error = new ApiError(
                502,
                "Unable to communicate with the AI service."
        );

        return ResponseEntity
                .status(HttpStatus.BAD_GATEWAY)
                .body(error);
    }

    // Handles unexpected errors
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneralException(
            Exception ex
    ) {

        logger.error("Unexpected application error.", ex);

        ApiError error = new ApiError(
                500,
                "Something went wrong. Please try again."
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }
}
