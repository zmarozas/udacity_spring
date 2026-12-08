package com.udacity.exercises.m17.web;

import com.udacity.exercises.m17.exception.ApplicationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.resource.NoResourceFoundException;

// LEARNER_TODO 2: Turn this class into a single, application-wide exception handler.
// Add the class-level annotation that tells Spring this class holds handler methods that
// apply across every controller, not just one. With it in place, the methods below are
// consulted whenever any request handler throws.
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // The key under which each request's reference id is tagged onto its log lines.
    private static final String CORRELATION_ID = "correlationId";

    // LEARNER_TODO 3: Handle known business exceptions by rendering the friendly error page.
    // Register this method so it runs whenever a request throws your base business exception,
    // so the one method covers the whole business family. Mark it so the HTTP response carries
    // a client-error status while still rendering the view this method returns. Inside:
    //   - read the requested path from the incoming request so you can show it and log it,
    //   - write a WARNING log line recording the path and the exception message,
    //   - place the exception message, the path, and the reference id (see LEARNER_TODO 4) on
    //     the model under the names the error view reads: "message", "path", "correlationId",
    //   - return the view name "error".
    // The instructions explain where the status marker goes and why a reason text breaks the view.
    public String handleBusinessException(ApplicationException ex, WebRequest request, Model model) {
        // LEARNER_TODO 4: Add a reference id and make it flow through the logs.
        // Generate a unique reference id for this single failure, and arrange for the matching
        // warning line emitted inside this handler to carry it (the log format is already set
        // up to print it). Clean the id up once handling finishes, even if something fails, so
        // it can never bleed onto a later request that reuses the same thread. Pass the same id
        // to the view so the page can show it as a reference. See the instructions for the
        // mechanism to make logs carry it and the cleanup to guarantee it.
        return "error"; // stub: renders the page, but it is not wired as a handler yet
    }

    // LEARNER_TODO 5: Handle unexpected exceptions with a branded 500 page.
    // Register this method as the catch-all for unexpected throwables not matched by the
    // business handler or the provided no-resource handler. Mark it so the response carries
    // a server-error status while still rendering the view this method returns. Inside:
    //   - generate and route a reference id exactly as in LEARNER_TODO 4 (and clean it up),
    //   - read the requested path and write an ERROR log line recording the path and the full
    //     exception so its stack trace is captured for your own diagnosis,
    //   - place only the reference id on the model under "correlationId",
    //   - return the view name "error-500".
    // Do not put the raw exception text on the model: the internal detail stays in the logs only.
    public String handleUnexpectedException(Throwable ex, WebRequest request, Model model) {
        return "error-500"; // stub: renders the page, but it is not wired as a handler yet
    }

    // Provided infrastructure: keep routine missing routes and static-resource probes out of
    // the learner-built Throwable catch-all. This method adds no learner TODO.
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Void> handleNoResource() {
        return ResponseEntity.notFound().build();
    }
}
