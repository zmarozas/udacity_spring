package com.udacity.exercises.m17.web;

import java.util.Map;

import com.udacity.exercises.m17.exception.InsufficientStockException;
import com.udacity.exercises.m17.exception.ProductNotFoundException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StoreController {

    // A tiny in-memory inventory: product id -> units available.
    private static final Map<Long, Integer> STOCK = Map.of(
            1L, 5,
            2L, 0
    );

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("stock", STOCK);
        return "index";
    }

    @GetMapping("/products/{id}/buy")
    public String buy(@PathVariable long id, @RequestParam(defaultValue = "1") int quantity, Model model) {
        // TODO 7
        Integer available = STOCK.get(id);
        if (available == null) {
            throw new ProductNotFoundException(id);
        }
        if (quantity > available) {
            throw new InsufficientStockException(id, quantity, available);
        }
        model.addAttribute("id", id);
        model.addAttribute("quantity", quantity);
        return "purchase-confirmed";
    }

    @GetMapping("/boom")
    public String boom() {
        // Provided to test the catch-all handler: this throws an unexpected runtime error.
        throw new IllegalStateException("Payment gateway connection dropped");
    }
}
