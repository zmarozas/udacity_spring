# Module 21 Exercise: Logging and Performance Aspects

## Scenario

You run an e-commerce service whose business logic lives in a service layer: a `ProductService` that looks up the catalog and an `OrderService` that places orders and totals them up. The code works, but it is a black box at runtime. When something is slow or a call returns an unexpected value, there is no record of which method ran, what was passed in, or how long it took. The obvious fix is to sprinkle logging and timing statements into every method, but that buries the business logic under boilerplate and you would have to repeat it in every new service.

Cross-cutting concerns like logging and performance monitoring are exactly what aspect-oriented programming exists to handle. Instead of editing each service, you write the behavior once, in an aspect, and point it at the methods you care about. The service code stays clean and the observability lives in one place.

## What you will build

Two aspects that add observability to the service layer without touching its business logic. A `LoggingAspect` logs an entry line (method name plus the arguments the caller passed) before every service method runs, and an exit line (with the returned value) after each one returns successfully. A `PerformanceAspect` wraps any method you have marked with a custom `@Timed` annotation, measures how long it takes, and logs a warning only when the method runs longer than the threshold that annotation carries. When the exercise is done, running the app drives a handful of service calls on startup and you watch both aspects fire in the console: logging on every service method, performance warnings on just the slow marked ones.

## Before you start

- The starter compiles, but it will not boot yet, and that is expected. The two services are not Spring-managed beans until you mark them (task 6), so the `DemoRunner` that depends on them has nothing to receive and the application context cannot start. You run the app for the first time at the checkpoint in task 8, once the wiring is in place.
- Here is the starting point you are working from: the `@Timed` annotation is a bare marker the aspect cannot find, both aspects are empty stubs that log nothing, the services are not yet managed beans, and the runner does not call any service methods. Your job across the tasks below is to wire all of that up, so that running the app drives the service calls and both aspects observe them.

## How the pieces fit together

The starter contains every file you need. You work across a small set of them, each marked with a `LEARNER_TODO N` comment. The tasks below are in the same order and use the same numbers. Some tasks span two files (the same idea applied to both the logging aspect and the performance aspect, or to both services); those are called out as part a and part b.

Provided for you (you do not change the business logic):

- `StorefrontApp.java` is the application entry point.
- `service/ProductService.java` and `service/OrderService.java` already hold their catalog lookups and order logic, including the constructor injection of `ProductService` into `OrderService`. The `listAll()` and `calculateTotal(..)` methods are deliberately slow. You only add markers to these classes, not logic.
- `service/Product.java` and `service/Order.java` are simple record types the services return.
- The AOP starter is already on the classpath, so Spring Boot turns on aspect proxying for you. There is no annotation to switch it on.

You complete these:

- `observability/Timed.java` is the custom annotation you finish (task 1).
- `observability/LoggingAspect.java` holds the entry and exit logging advice (tasks 2, 3, and the aspect markers in task 7).
- `observability/PerformanceAspect.java` holds the timing advice (tasks 4, 5, and the aspect markers in task 7).
- `service/ProductService.java` and `service/OrderService.java` get the service and timing markers (task 6).
- `DemoRunner.java` is where you drive the service calls that trigger the aspects (task 8).

## LEARNER TODOs

1. **Turn `@Timed` into a runtime method marker.** In `Timed.java`, the annotation is declared but bare, so the performance aspect cannot find it on a method while the program runs. Restrict it so it can only be placed on a method, and make it survive into the running program so an aspect can read it by reflection at runtime (the default keeps annotations out of the running program, which would make the marker invisible). The `thresholdMillis` member is already provided; leave it as-is.

2. **Log entry and exit for every service method.** In `LoggingAspect.java`, add two pieces of advice that share one pointcut: a method that runs *before* every method declared on a service-stereotyped bean, and a method that runs *after* such a method returns successfully.
   - (a) For the before advice, give the method a pointcut expression that matches any method on a class carrying the service stereotype, and a parameter that hands you the details of the call being intercepted (the parameter the advice framework supplies for this purpose). Log the method name; a short signature of the call reads well.
   - (b) For the after-returning advice, use the same service-bean pointcut, bind the returned value into a parameter, and log that the call completed along with what it returned.

3. **Include the call arguments in the entry log.** Still in `LoggingAspect.java`, use the call-details parameter from the before advice to pull out the arguments the caller passed, and add them to the same entry line so the reader can see what data went in.

4. **Wrap every `@Timed` method so you can time it.** In `PerformanceAspect.java`, add the advice type that surrounds a method call (the one that runs code both before and after the call and controls whether the target runs at all). Its pointcut should match methods annotated with the `@Timed` marker and bind that annotation instance into a method parameter so you can read its threshold. Because the wrapped call may throw any checked exception, declare the method so those exceptions can propagate, and have it return the value the wrapped call produces.

5. **Time the call and warn over the threshold.** Inside that surrounding advice, run the wrapped target through the handle the framework gives you (the one whose `proceed` call executes the real method and returns its result). Measure how long that call takes, compare the elapsed time against the threshold carried by the `@Timed` instance, and log a warning when the elapsed time exceeds it. Return the wrapped call's result either way.

6. **Mark the service layer.** Add the markers that put both services under observation.
   - (a) In `ProductService.java`, mark the class with the service stereotype so Spring manages it as a bean and the logging aspect's service-bean pointcut matches its methods. Mark the slow `listAll()` method with the timing marker and set a threshold (in milliseconds) low enough that this method trips the warning.
   - (b) In `OrderService.java`, apply the same service stereotype to the class, then mark the slow `calculateTotal(..)` method with the timing marker and a threshold low enough to trip it. Leave `placeOrder(..)` unmarked so you can confirm the performance aspect ignores methods without the marker.

7. **Register both aspects with Spring.** Each aspect needs two markers so the framework picks it up and applies its advice.
   - (a) In `LoggingAspect.java`, mark the class as an aspect and as a Spring-managed component.
   - (b) In `PerformanceAspect.java`, add the same two markers.

8. **Drive the service layer on startup, then run and verify.** In `DemoRunner.java`, the `run` method already prints its two bracketing lines but calls nothing in between.
   - (a) Using the two injected services, call a mix of methods: at least one plain unmarked method (for example a product lookup by SKU) and both of the slow marked methods (`listAll()` and `calculateTotal(..)`). Also place an order, which makes a cross-bean call into `ProductService`. The runner already starts on boot, so these calls are what trigger the aspects.
   - (b) Build and run the app with `mvn spring-boot:run`. Confirm the logging aspect prints an entry and exit line (with arguments and return value) for every service method you call, and that the performance aspect prints a warning only for the two slow marked methods, never for the unmarked ones. Spring Boot enables aspect proxying once the AOP starter is on the classpath, so there is nothing extra to switch on.

   *Checkpoint:* run the app. Between the two `DemoRunner` bracket lines you should now see logging for every service call and a `SLOW` warning for each slow marked method. The block below shows every `ENTER` and `EXIT` line you should expect; the timing values and the exact position of each `SLOW` line are the only things that vary from run to run (see the note after the block):
   ```
   DemoRunner: --- exercising the service layer ---
   LoggingAspect: ENTER ProductService.findBySku(..) with arguments [SKU-100]
   LoggingAspect: EXIT  ProductService.findBySku(..) returned Product[sku=SKU-100, name=Mechanical Keyboard, price=89.99]
   LoggingAspect: ENTER ProductService.listAll() with arguments []
   PerformanceAspect: SLOW  ProductService.listAll() took ~124 ms (threshold 50 ms)
   LoggingAspect: EXIT  ProductService.listAll() returned [Product[sku=SKU-100, name=Mechanical Keyboard, price=89.99], Product[sku=SKU-200, name=USB-C Hub, price=39.5], Product[sku=SKU-300, name=Laptop Stand, price=24.0]]
   LoggingAspect: ENTER OrderService.placeOrder(..) with arguments [SKU-200, 2]
   LoggingAspect: ENTER ProductService.findBySku(..) with arguments [SKU-200]
   LoggingAspect: EXIT  ProductService.findBySku(..) returned Product[sku=SKU-200, name=USB-C Hub, price=39.5]
   LoggingAspect: EXIT  OrderService.placeOrder(..) returned Order[orderId=ORD-SKU-200, sku=SKU-200, quantity=2]
   LoggingAspect: ENTER OrderService.calculateTotal(..) with arguments [SKU-200, 2]
   LoggingAspect: ENTER ProductService.findBySku(..) with arguments [SKU-200]
   LoggingAspect: EXIT  ProductService.findBySku(..) returned Product[sku=SKU-200, name=USB-C Hub, price=39.5]
   PerformanceAspect: SLOW  OrderService.calculateTotal(..) took ~256 ms (threshold 200 ms)
   LoggingAspect: EXIT  OrderService.calculateTotal(..) returned 79.0
   DemoRunner: --- service layer exercise complete ---
   ```
   The timing values shown (124 ms, 256 ms) are illustrative; yours will differ. The two aspects run independently and Spring does not guarantee an order between them, so each `SLOW` line may land just before or just after its method's `EXIT` line. What is fixed is the rest: you see one `ENTER` and one matching `EXIT` for every service method called, and a `SLOW` warning only for the two marked methods. Each nested `findBySku` line (one inside `placeOrder`, one inside `calculateTotal`) is a cross-bean call going through the proxy, which is why it gets its own `ENTER` and `EXIT` just like any other service method. `findBySku` and `placeOrder` carry no timing marker, so they produce no `SLOW` line; only `listAll()` and `calculateTotal(..)` do. That selectivity is the proof the `@Timed` pointcut works.

## Check your work

Run the app one final time:

```
mvn spring-boot:run
```

You should see, between the two `DemoRunner` bracket lines:

- A matching `ENTER` and `EXIT` line from `LoggingAspect` for every service method called, with the call arguments on the enter line and the returned value on the exit line.
- A `SLOW` warning from `PerformanceAspect` for `ProductService.listAll()` and for `OrderService.calculateTotal(..)`, each showing the measured time and the threshold it crossed.
- No `SLOW` warning for `findBySku(..)` or `placeOrder(..)`, because neither carries the timing marker.
- A matching `ENTER` and `EXIT` pair for each `findBySku` call made from inside another service method (once inside `placeOrder`, once inside `calculateTotal`), showing those cross-bean calls are intercepted through the proxy.

When your output matches, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| Runtime method annotation | Makes a custom marker such as `@Timed` visible to an aspect while the program runs |
| `@Before` | Runs advice immediately before every method matched by its pointcut |
| `@AfterReturning` | Runs after a matched method completes successfully and can bind its returned value |
| `JoinPoint` | Exposes the intercepted method signature and call arguments to advice |
| `@Around` | Wraps a matched call and controls when the real method runs through `proceed()` |
| Pointcut expression | Selects which method executions receive an aspect's cross-cutting behavior |
| Spring AOP proxy | Intercepts calls that pass through a Spring-managed service proxy, including calls from one service bean to another |

## Hints

- Declare the custom marker for `METHOD` use and `RUNTIME` retention.
- Reuse the same service-bean pointcut for the entry and successful-exit advice.
- Always return the value produced by `proceed()` from the timing advice.
- Add only the service and timing annotations to the service classes; leave their method bodies and business logic unchanged.
- A cross-bean service call passes through another proxy and is intercepted. A call to another method through `this` would bypass that proxy.
