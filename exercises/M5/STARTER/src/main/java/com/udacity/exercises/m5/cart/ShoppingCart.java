package com.udacity.exercises.m5.cart;

import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// LEARNER_TODO 2: This bean is registered for component scanning, but right now
// it has no scope of its own, so the container shares a single instance of it.
// Add the scope that makes the container hand out a brand new instance every
// time the bean is requested, instead of sharing one. The class already numbers
// each instance on construction and logs every item it receives, so once the
// scope is right, each fresh request produces the next number and an item count
// that starts at zero.
@Component
public class ShoppingCart {

    private static final Logger log = LoggerFactory.getLogger(ShoppingCart.class);

    private static final AtomicInteger INSTANCE_COUNTER = new AtomicInteger();

    private final int instanceId;
    private int itemCount;

    public ShoppingCart() {
        this.instanceId = INSTANCE_COUNTER.incrementAndGet();
        log.info("ShoppingCart #{}: created (empty)", instanceId);
    }

    public void addItem(String item) {
        itemCount++;
        log.info("ShoppingCart #{}: added '{}', now holding {} item(s)", instanceId, item, itemCount);
    }

    public int getInstanceId() {
        return instanceId;
    }

    public int getItemCount() {
        return itemCount;
    }
}
