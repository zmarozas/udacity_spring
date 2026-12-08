# Module 17 Exercise: A Global Exception Handler with Correlation IDs

## Scenario

You are working on the checkout flow of an e-commerce store. Right now, when something goes wrong during a purchase, the customer sees the framework's raw default error page, and the logs give you almost nothing to trace what happened. Two kinds of failure matter here. The first is an expected business problem: the product does not exist, or there is not enough stock to fill the order. The second is the unexpected kind: a payment gateway drops its connection, a bug throws, anything you did not plan for. Both currently surface the same ugly, unhelpful way.

In this exercise you build one centralized place that catches everything thrown anywhere in the app and turns it into a clean, branded response. Known business problems render a friendly page that tells the customer what went wrong, shows the page they were on, and gives them a reference id to quote to support. Unexpected failures render a calm, branded "500" page that admits nothing sensitive. Behind the scenes, every handled failure is logged with that same reference id, so when a customer quotes it you can find the exact request in your logs in seconds. The id that the customer sees and the id in your logs are one and the same.

## What you will build

A working `order-store` web app with a single global exception handler. When the exercise is done, a valid purchase such as `http://localhost:8080/products/1/buy?quantity=2` confirms the order. A purchase of a product that does not exist (`http://localhost:8080/products/99/buy`) renders a friendly error page showing the message, the original URL, and a reference id, and returns HTTP 400. An order larger than the available stock (`http://localhost:8080/products/2/buy?quantity=3`) does the same. An unexpected failure (`http://localhost:8080/boom`) renders a branded 500 page showing only a reference id, and returns HTTP 500. Every one of those handled failures writes a log line tagged with the same reference id shown on the page, and the internal detail of an unexpected failure stays in the logs and never reaches the screen.

## Before you start

- Run the app to see the unfinished starting point:
  ```
  mvn spring-boot:run
  ```
  On boot, the startup banner prints a menu of URLs to try:
  ```
  Order store is ready. Try these to exercise the global exception handler:
    Home page:              http://localhost:8080/
    Successful purchase:    http://localhost:8080/products/1/buy?quantity=2
    Product not found:      http://localhost:8080/products/99/buy
    Insufficient stock:     http://localhost:8080/products/2/buy?quantity=3
    Unexpected server error: http://localhost:8080/boom
  ```
  Open `http://localhost:8080/` in a browser to see the store and its links. The home page and a successful purchase already work. But the failure links do not behave yet: the purchase endpoint never rejects a bad order (so "product not found" and "out of stock" still report success), and `http://localhost:8080/boom` falls back to the framework's raw default error page with no branding and no reference id. Stop the app with Ctrl+C when you are ready to start.

## How the pieces fit together

The starter contains every file you need. You work across a small set of them.

Provided for you (you do not change these):

- `OrderStoreApp.java` is the application entry point, and `StartupRunner.java` prints the URL menu on boot.
- `web/StoreController.java` serves the store. Its home and successful-purchase paths are complete. Its `/boom` endpoint is provided to deliberately throw an unexpected runtime failure so you can test your catch-all handler.
- `application.properties` already configures the log line format so that a per-request reference id, when present, is printed on every console log line right after the level. You do not edit this; you just rely on it.
- `templates/index.html` and `templates/purchase-confirmed.html` are finished pages.

You complete these:

- `exception/ApplicationException.java`, `ProductNotFoundException.java`, and `InsufficientStockException.java` are the custom exception types you design.
- `web/GlobalExceptionHandler.java` is the centralized handler you build. It also contains one provided, unmarked 404 handler that keeps routine missing routes and static-resource probes out of the unexpected-failure path; leave that helper in place and complete the marked methods around it.
- `web/StoreController.java` has one spot inside its purchase endpoint where you make it reject bad orders.
- `templates/error.html` and `templates/error-500.html` are the two error pages you finish binding.

Each spot is marked in the starter with a `LEARNER_TODO N` comment. The tasks below are in the same order and use the same numbers. When a task spans more than one file, every file involved carries the matching marker.

## LEARNER TODOs

1. **Design a custom exception hierarchy.** In the `exception` package, build three related exception types so a single handler can later catch the whole family by one base type.
   - In `ApplicationException.java`, make the class an unchecked exception (one callers do not have to declare or catch) by extending the standard unchecked-exception base class, and give it a constructor that takes a message and passes it up to the base class.
   - In `ProductNotFoundException.java`, extend your base exception and add a constructor that takes the product id and builds a clear "no such product" message.
   - In `InsufficientStockException.java`, extend your base exception and add a constructor that takes the product id, the requested quantity, and the available quantity, and builds a clear "not enough stock" message.

2. **Make the handler class apply to the whole app.** In `GlobalExceptionHandler.java`, add the class-level annotation that tells Spring this class holds handler methods that apply across every controller, not just one. With it in place, the methods inside are consulted whenever any request handler throws.

3. **Handle known business exceptions with the friendly page.** Still in `GlobalExceptionHandler.java`, finish the `handleBusinessException` method so it runs whenever a request throws your base business exception (use that base type as the trigger, so the one method covers the whole family). Mark the method so the HTTP response carries a client-error status (a 400-style code) while still rendering the view the method returns. Put that status marker on the handler method itself, and do not give it a human-readable reason text: a reason (or marking the exception class instead of the method) makes the server commit its own error page and discard your view. Inside the method, read the original request path from the incoming request (its description, without client detail), write a WARNING log line recording that path and the exception message, put the exception message, the path, and the reference id (from task 4) on the model under the names the page reads (`message`, `path`, `correlationId`), and return the view name `error`.

4. **Add a correlation id and make it flow through the logs.** Inside `handleBusinessException`, generate a fresh, universally-unique identifier as text for this single failure. Place it into the logging library's per-thread diagnostic context under the `correlationId` key before you log, so the warning emitted inside this handler is tagged with it (the log format is already set up to print it). Always remove that key once handling is finished, even if something fails, so the value can never bleed into an unrelated request that later reuses the same thread. Pass the same id to the page so it can show it as a reference.

5. **Handle every unexpected exception with the branded 500 page.** Still in `GlobalExceptionHandler.java`, finish the `handleUnexpectedException` method as the catch-all for unexpected throwables that do not match your business handler or the provided no-resource 404 handler. Mark it so the response carries a server-error status (a 500-style code) while still rendering its view, again putting the status marker on the method with no reason text so your branded page is the one that shows. Inside, generate and route a reference id through the diagnostic context exactly as in task 4 (generate, store under the key, always remove when done). Read the request path and write an ERROR log line that records the path and the full exception, passing the exception itself so its stack trace is captured for your own diagnosis. Put only the reference id on the model under `correlationId`, and return the view name `error-500`. Do not put the raw exception text on the model: the internal detail belongs in the logs alone.

6. **Show the live values on both error pages.** Bind the model values into the two templates using Thymeleaf's text attribute, replacing the static placeholders.
   - In `error.html`, bind `message` into the paragraph with class `message`, `path` into the first `<code>` element (the "Page" row), and `correlationId` into the second `<code>` element (the "Reference" row).
   - In `error-500.html`, bind `correlationId` into the `<code>` element. This page shows no message and no path on purpose, so the internal detail stays out of the customer's view.

7. **Make the purchase endpoint reject bad orders.** In `StoreController.java`, inside the marked spot in the purchase endpoint, look up the requested product id in the in-memory `STOCK` map. If the id is not present, throw your product-not-found exception with the id. Otherwise, if the requested quantity exceeds the available units, throw your insufficient-stock exception with the id, the requested quantity, and the available units. Do not catch these here: let them bubble up to your global handler.

   *Checkpoint:* restart the app and try the links. `http://localhost:8080/products/1/buy?quantity=2` still confirms the order. `http://localhost:8080/products/99/buy` now returns HTTP 400 and renders the friendly page, showing the message "No product exists with id 99", the page "uri=/products/99/buy", and a reference id. `http://localhost:8080/products/2/buy?quantity=3` does the same with "Cannot buy 3 of product 2: only 0 in stock". In the console you see a matching WARNING line, for example:
   ```
   WARN  [correlationId=<id>] ... : Business error at uri=/products/99/buy: No product exists with id 99
   ```
   and the `<id>` in the log is the same one shown on the page.

8. **Trigger every path and confirm traceability.** Run the app and exercise each outcome end to end to prove the handler and the logging work together.
   - (a) Open `http://localhost:8080/products/99/buy` and `http://localhost:8080/products/2/buy?quantity=3`. Confirm each renders the friendly page with the right message, the original URL, and a reference id, and that a matching WARNING line with the same id appears in the console.
   - (b) Open `http://localhost:8080/boom`. Confirm it returns HTTP 500 and renders the branded 500 page showing a reference id, and that the page does not show the internal failure text.
   - (c) Find the ERROR line for that request in the console and confirm its `correlationId` is exactly the reference id shown on the 500 page, with the full stack trace logged below it. That match is the whole point: a customer quotes the reference, and you land on the exact request in your logs.

## Check your work

Run the app one final time:

```
mvn spring-boot:run
```

You should see:

- `http://localhost:8080/products/1/buy?quantity=2` returns HTTP 200 and confirms the purchase.
- `http://localhost:8080/products/99/buy` returns HTTP 400 and renders the friendly error page with the message "No product exists with id 99", the page "uri=/products/99/buy", and a reference id. The console shows a WARNING line carrying the same id.
- `http://localhost:8080/products/2/buy?quantity=3` returns HTTP 400 and renders the friendly error page with the message "Cannot buy 3 of product 2: only 0 in stock" and a reference id, with a matching WARNING line in the console.
- `http://localhost:8080/boom` returns HTTP 500 and renders the branded 500 page showing only a reference id. The console shows an ERROR line carrying that same id followed by the full stack trace, and the internal failure text never appears on the page.

When your app behaves this way, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| Custom exception hierarchy | Gives related business failures a shared unchecked base type while preserving specific subclasses |
| `@ControllerAdvice` | Applies exception-handling methods across all controllers in the application |
| `@ExceptionHandler` | Selects a handler by exception type, with the most specific compatible handler winning |
| Method-level `@ResponseStatus` | Sets the HTTP status for a handler while allowing its custom view to render when no reason is supplied |
| MDC correlation id | Adds a request-specific reference to log lines so a user-visible error can be traced in the console |
| Safe error model | Shows useful public information while keeping unexpected exception details and stack traces in the logs |

## Hints

- A handler for the base business exception can cover every subclass that does not have a more specific handler.
- Do not catch the custom exceptions in the controller. Let them reach the global advice.
- Put the correlation id into the MDC before logging and remove it in a `finally` block so it cannot leak into a later request.
- Pass the unexpected throwable itself to the ERROR logger so the stack trace is preserved, but never add its raw message to the 500-page model.
