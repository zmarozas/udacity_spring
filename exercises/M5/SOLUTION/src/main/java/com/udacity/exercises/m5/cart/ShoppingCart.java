package com.udacity.exercises.m5.cart;

import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

// TODO 2
@Component
@Scope("prototype")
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
