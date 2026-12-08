package com.udacity.exercises.m5.checkout;

import com.udacity.exercises.m5.cart.ShoppingCart;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private static final Logger log = LoggerFactory.getLogger(CheckoutService.class);

    private final ObjectProvider<ShoppingCart> cartProvider;

    // TODO 3
    public CheckoutService(ObjectProvider<ShoppingCart> cartProvider) {
        this.cartProvider = cartProvider;
    }

    // TODO 3
    public void checkout(String customer, String... items) {
        ShoppingCart cart = cartProvider.getObject();
        log.info("CheckoutService: '{}' shopping with cart #{}", customer, cart.getInstanceId());
        for (String item : items) {
            cart.addItem(item);
        }
        log.info("CheckoutService: '{}' checked out cart #{} with {} item(s)",
                customer, cart.getInstanceId(), cart.getItemCount());
    }
}
