package com.udacity.exercises.m17.web;

import java.util.UUID;

import com.udacity.exercises.m17.exception.ApplicationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.resource.NoResourceFoundException;

// TODO 2
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private static final String CORRELATION_ID = "correlationId";

    // TODO 3
    @ExceptionHandler(ApplicationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleBusinessException(ApplicationException ex, WebRequest request, Model model) {
        // TODO 4
        String correlationId = UUID.randomUUID().toString();
        MDC.put(CORRELATION_ID, correlationId);
        try {
            String path = request.getDescription(false);
            log.warn("Business error at {}: {}", path, ex.getMessage());

            model.addAttribute("message", ex.getMessage());
            model.addAttribute("path", path);
            model.addAttribute("correlationId", correlationId);
            return "error";
        } finally {
            MDC.remove(CORRELATION_ID);
        }
    }

    // TODO 5
    @ExceptionHandler(Throwable.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleUnexpectedException(Throwable ex, WebRequest request, Model model) {
        String correlationId = UUID.randomUUID().toString();
        MDC.put(CORRELATION_ID, correlationId);
        try {
            String path = request.getDescription(false);
            log.error("Unexpected error at {}", path, ex);

            model.addAttribute("correlationId", correlationId);
            return "error-500";
        } finally {
            MDC.remove(CORRELATION_ID);
        }
    }

    // Provided infrastructure: keep routine missing routes and static-resource probes out of
    // the learner-built Throwable catch-all. This method adds no learner TODO.
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Void> handleNoResource() {
        return ResponseEntity.notFound().build();
    }
}
