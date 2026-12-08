package com.udacity.exercises.m17.exception;

// TODO 1
public class InsufficientStockException extends ApplicationException {

    public InsufficientStockException(long productId, int requested, int available) {
        super("Cannot buy " + requested + " of product " + productId
                + ": only " + available + " in stock");
    }
}
