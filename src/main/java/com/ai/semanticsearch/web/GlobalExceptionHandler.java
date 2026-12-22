package com.ai.semanticsearch.web;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.ai.retry.TransientAiException;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.validation.method.ParameterErrors;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author yefrosiniya zinkovskaya
 * @since 13.12.2026
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(TransientAiException.class)
    public @Nullable ResponseEntity<Object> handleTransientAiException(final TransientAiException ex, final WebRequest request) {
        log.warn("Transient AI provider error: {}", ex.getMessage());

        return buildProblemResponse(
            ex,
            HttpStatus.SERVICE_UNAVAILABLE,
            HttpHeaders.EMPTY,
            "AI service is temporarily unavailable. Please try again later",
            request
        );
    }

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(
        final MethodArgumentNotValidException ex,
        final HttpHeaders headers,
        final HttpStatusCode status,
        final WebRequest request
    ) {
        log.warn("Validation failed for request: {}", ex.getMessage());

        final Map<String, List<String>> errors = ex.getBindingResult().getFieldErrors().stream()
            .collect(Collectors.groupingBy(
                FieldError::getField,
                LinkedHashMap::new,
                Collectors.mapping(
                    this::getDefaultErrorMessage,
                    Collectors.toList()
                )
            ));

        final ProblemDetail problemDetail = ex.getBody();
        problemDetail.setProperty("errors", errors);

        return super.handleExceptionInternal(ex, problemDetail, headers, status, request);
    }

    @Override
    protected @Nullable ResponseEntity<Object> handleHandlerMethodValidationException(
        final HandlerMethodValidationException ex,
        final HttpHeaders headers,
        final HttpStatusCode status,
        final WebRequest request
    ) {
        log.warn("Method validation failed for request: {}", ex.getMessage());

        final Map<String, List<String>> errors = ex.getParameterValidationResults().stream()
            .flatMap(result -> {
                if (result instanceof ParameterErrors fieldContainer) {
                    return fieldContainer.getFieldErrors().stream()
                        .map(error -> Map.entry(
                            error.getField(),
                            getDefaultErrorMessage(error)
                        ));
                }
                final String paramName = Objects.requireNonNullElse(
                    result.getMethodParameter().getParameterName(),
                    "parameter"
                );
                return result.getResolvableErrors().stream()
                    .map(error -> Map.entry(
                        paramName,
                        getDefaultErrorMessage(error)
                    ));
            })
            .collect(Collectors.groupingBy(
                Map.Entry::getKey,
                LinkedHashMap::new,
                Collectors.mapping(Map.Entry::getValue, Collectors.toList())
            ));

        final ProblemDetail problemDetail = ex.getBody();
        problemDetail.setProperty("errors", errors);

        return super.handleExceptionInternal(ex, problemDetail, headers, status, request);
    }

    @Override
    protected @Nullable ResponseEntity<Object> handleHttpMessageNotReadable(
        final HttpMessageNotReadableException ex,
        final HttpHeaders headers,
        final HttpStatusCode status,
        final WebRequest request
    ) {
        log.warn("Malformed or missing request body: {}", ex.getMessage());
        return super.handleHttpMessageNotReadable(ex, headers, status, request);
    }

    @ExceptionHandler(Exception.class)
    public @Nullable ResponseEntity<Object> handleUnexpectedException(final Exception ex, final WebRequest request) {
        log.error("Internal server error", ex);

        return buildProblemResponse(
            ex,
            HttpStatus.INTERNAL_SERVER_ERROR,
            HttpHeaders.EMPTY,
            "Internal server error. Please try again later",
            request
        );
    }

    private String getDefaultErrorMessage(final MessageSourceResolvable error) {
        return Objects.requireNonNullElse(error.getDefaultMessage(), "Invalid value");
    }

    private @Nullable ResponseEntity<Object> buildProblemResponse(
        final Exception ex,
        final HttpStatus status,
        final HttpHeaders headers,
        final String detail,
        final WebRequest request
    ) {
        final ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(status, detail);
        return super.handleExceptionInternal(ex, problemDetail, headers, status, request);
    }
}
