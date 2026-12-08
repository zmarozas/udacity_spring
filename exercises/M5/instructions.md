# Module 5 Exercise: Bean Lifecycle and Scopes

## Scenario

A small checkout application needs three Spring beans that behave very differently from one another, and the team keeps getting them wrong. The database connection pool should be built once when the application boots and torn down once when it stops, yet someone keeps creating a fresh pool on every use. The shopping cart should be brand new for every customer, yet two customers keep sharing one cart and one customer sees the other's items. The per-request user context should be unique to each incoming web request, yet a single value keeps leaking across every request.

Every one of these problems is really a scope and lifecycle question. You will give each bean the scope that matches how long it should live, attach initialization and cleanup logic to the pool, and then read the logs to prove that each bean behaves the way its scope promises.

## What you will build

A runnable Spring Boot checkout application with three beans, each in a different scope. A singleton `DatabaseConnectionPool` logs a line when it opens and another when it closes. A prototype `ShoppingCart` is created fresh on every checkout, so two checkouts produce two carts with separate item counts. A request-scoped `UserContext` carries a correlation id that is unique to each web request, reached through a `GET /user` endpoint. A startup runner drives two checkouts so you can watch the carts, and the web server stays up so you can fire requests at the endpoint. Reading the logs from start to shutdown tells the whole lifecycle story.

## Before you start

- Run the app to see the unfinished starting point:
  ```
  mvn spring-boot:run
  ```
  The app starts and the web server comes up, but the lifecycle story is missing. The pool prints nothing when it opens or closes, the startup runner drives no checkouts at all, and the `/user` endpoint is not mapped yet, so a request to it returns a 404. Among the framework startup lines you will see only a single `ShoppingCart` creation and a single `UserContext` creation, because both beans are plain shared singletons in the starter:
  ```
  INFO  CheckoutApp - Starting CheckoutApp ...
  INFO  ShoppingCart - ShoppingCart #1: created (empty)
  INFO  UserContext - UserContext: created for request, correlationId=441f90d0
  INFO  CheckoutApp - Started CheckoutApp in 0.6 seconds ...
  ```
  That shared-singleton behavior is your baseline. Press Ctrl+C to stop it.

## LEARNER TODOs

1. **Give the connection pool init and cleanup logic.** Open `DatabaseConnectionPool` in the `pool` package. It is already a singleton, so the container builds exactly one. Add two lifecycle callbacks: one that runs after the bean is fully constructed and dependency-injected, and one that runs just before the bean is destroyed. Have the first log that the pool is opening and the second log that the pool is closing. Use the lifecycle annotations from the standard `jakarta.annotation` package, not framework-specific interfaces.

   *Checkpoint:* run the app with `mvn spring-boot:run`, then stop it with Ctrl+C. Near the top of the startup logs and again near the end of the application logs you should see the pool's two lines exactly once each (each console line begins with its log level, so the pool lines start with `INFO`):
   ```
   INFO  DatabaseConnectionPool - DatabaseConnectionPool: opening pool with 5 connections
   ...
   INFO  DatabaseConnectionPool - DatabaseConnectionPool: closing pool and releasing 5 connections
   ```

2. **Make the shopping cart a prototype.** Open `ShoppingCart` in the `cart` package. Mark it with the scope that hands out a brand new instance every time the bean is requested, rather than sharing one instance. The class already assigns itself an instance number on construction and logs each item it receives, so once the scope is right, each new cart will announce itself with the next number and start its item count at zero.

3. **Hand the service a fresh cart per checkout.** Open `CheckoutService` in the `checkout` package. A prototype bean injected directly into a singleton service is resolved only once, so the service would keep reusing the very first cart, which is the bug from the scenario. Instead, give this service a constructor that receives a Spring lookup helper (a factory-like object) that fetches a fresh cart on demand. Look for Spring's provider or factory helper from the `org.springframework.beans.factory` package. In the `checkout` method, ask that helper for a cart at the start of each call, so every checkout gets its own. Add the items to that cart, then log the cart's instance number and final item count.

4. **Make the user context request-scoped.** Open `UserContext` in the `user` package. Mark the bean with the scope that creates one fresh instance per HTTP request. Because this short-lived bean is injected into a longer-lived singleton controller, also set the proxy mode to the class-based option so Spring injects it through a proxy that resolves the real instance per request. The class already generates a short correlation id and logs its own creation, so each request will produce a new id.

5. **Expose the user context through an endpoint.** Open `UserController` in the `user` package. Declare a field for the `UserContext` and let Spring supply it through the controller's constructor, then add a `GET /user` handler that returns a short string containing the current request's correlation id.

6. **Drive the demo, then read the logs.** Open `CheckoutRunner` and fill in the `run` method. The code is short: borrow a connection from the injected singleton pool and log it, then run two checkouts through the already-injected service, one customer with two items and another with one. Pass any customer names and items you like.

   That is the only code in this task. Everything below is just running the app and reading the logs to confirm each scope behaves:
   - **Singleton:** the pool's opening line appears once at startup, and its closing line appears once when you stop the app with Ctrl+C. The init and cleanup callbacks fire exactly once, because there is only one instance.
   - **Prototype:** the two checkouts report two different cart instance numbers, each with its own item count, so every checkout got a fresh cart.
   - **Request:** with the server still running, request `http://localhost:8080/user` twice (open the URL twice in a browser, or run `curl http://localhost:8080/user` twice). Each response carries a different correlation id, with a matching `UserContext: created` line in the logs, so each request got its own instance.

   *Checkpoint:* the startup logs show one pool-opening line, then two checkouts using cart `#1` and cart `#2` with item counts of 2 and 1.

## Check your work

Run the app one final time:

```
mvn spring-boot:run
```

During startup you should see the pool open once, the connection borrowed, and two separate carts handle the two checkouts (cart `#1` ends with 2 items, cart `#2` ends with 1 item):

```
INFO  DatabaseConnectionPool - DatabaseConnectionPool: opening pool with 5 connections
INFO  CheckoutRunner - CheckoutRunner: borrowed a connection from a pool of 5
INFO  ShoppingCart - ShoppingCart #1: created (empty)
INFO  CheckoutService - CheckoutService: 'Ada' shopping with cart #1
INFO  ShoppingCart - ShoppingCart #1: added 'Keyboard', now holding 1 item(s)
INFO  ShoppingCart - ShoppingCart #1: added 'Mouse', now holding 2 item(s)
INFO  CheckoutService - CheckoutService: 'Ada' checked out cart #1 with 2 item(s)
INFO  ShoppingCart - ShoppingCart #2: created (empty)
INFO  CheckoutService - CheckoutService: 'Grace' shopping with cart #2
INFO  ShoppingCart - ShoppingCart #2: added 'Monitor', now holding 1 item(s)
INFO  CheckoutService - CheckoutService: 'Grace' checked out cart #2 with 1 item(s)
INFO  CheckoutRunner - CheckoutRunner: startup demo done; server is up, try GET http://localhost:8080/user
```

With the server up, request `http://localhost:8080/user` twice. Each response carries a different correlation id. The two responses (the text the browser or `curl` shows you) look like this:

```
Handling request for correlationId=857a5437
Handling request for correlationId=4079acfc
```

Back in the console where the app is running, a fresh `UserContext` creation line appears for each request, and its id matches the response above:

```
INFO  UserContext - UserContext: created for request, correlationId=857a5437
INFO  UserContext - UserContext: created for request, correlationId=4079acfc
```

Finally, stop the app with Ctrl+C. The singleton pool logs its cleanup line exactly once:

```
INFO  DatabaseConnectionPool - DatabaseConnectionPool: closing pool and releasing 5 connections
```

The correlation ids are random, so yours will differ from the ones shown. What matters is the pattern: one pool open and one pool close for the whole run, a fresh cart number per checkout, and a fresh correlation id per request. When your output matches, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| `@PostConstruct` and `@PreDestroy` | Run lifecycle callbacks after dependency injection and before a managed bean is destroyed |
| Singleton scope | Shares one bean instance for the application context |
| Prototype scope | Creates a new bean instance each time the container receives a lookup request |
| `ObjectProvider<T>` | Lets a singleton ask the container for a fresh dependency when it is needed |
| Request scope | Keeps one target bean instance for each HTTP request that accesses it |
| Scoped proxy | Gives a singleton a stable proxy that resolves the current request-scoped target |

## Hints

- Import the lifecycle annotations from `jakarta.annotation`.
- Ask the provider for a cart inside each call to `checkout`; injecting a cart directly into the singleton service would resolve it only once.
- Because the controller is a singleton, configure the request-scoped user context with the class-based proxy mode.
- Cart numbers and correlation ids are generated at run time. Compare whether they differ in the expected places rather than matching the sample values exactly.
