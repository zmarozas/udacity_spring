package com.udacity.exercises.m21;

import com.udacity.exercises.m21.service.OrderService;
import com.udacity.exercises.m21.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoRunner.class);

    private final ProductService productService;
    private final OrderService orderService;

    public DemoRunner(ProductService productService, OrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
    }

    // LEARNER_TODO 8: Exercise the service layer on startup so both aspects fire,
    // then run the app and read the console.
    // (a) Using the two injected services, call a mix of methods: at least one
    //     plain (unmarked) service method and both of the slow methods that carry
    //     the timing marker. This runner already starts on boot, so the calls you
    //     add here are what trigger the aspects.
    // (b) Build and run the app. Confirm the logging aspect prints an entry and exit
    //     line (with arguments) for EVERY service method you call, and that the
    //     performance aspect prints a warning ONLY for the two slow marked methods,
    //     never for the unmarked ones. Spring Boot enables aspect proxying for you
    //     once the aspect starter is on the classpath, so there is nothing extra to
    //     switch on.
    @Override
    public void run(String... args) {
        log.info("--- exercising the service layer ---");
        // Stub: no service methods are called yet, so neither aspect has anything to
        // observe. Add the calls described above.
        log.info("--- service layer exercise complete ---");
    }
}
