package com.udacity.exercises.m17.exception;

// TODO 1
public class ProductNotFoundException extends ApplicationException {

    public ProductNotFoundException(long productId) {
        super("No product exists with id " + productId);
    }
}
