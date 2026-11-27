package com.aiapp.ai_question_answer.exception;


import com.aiapp.ai_question_answer.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handles DTO validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationException(
            MethodArgumentNotValidException ex
    ) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        ApiError error = new ApiError(
                400,
                message
        );

        return ResponseEntity
                .badRequest()
                .body(error);
    }

    // Handles HTTP errors returned by Gemini
    @ExceptionHandler(RestClientResponseException.class)
    public ResponseEntity<ApiError> handleGeminiHttpException(
            RestClientResponseException ex
    ) {
        System.out.println("Gemini HTTP Status: " + ex.getStatusCode());

        System.out.println("Gemini Error: " + ex.getResponseBodyAsString());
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

        ApiError error = new ApiError(
                500,
                "Something went wrong. Please try again."
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }
}
