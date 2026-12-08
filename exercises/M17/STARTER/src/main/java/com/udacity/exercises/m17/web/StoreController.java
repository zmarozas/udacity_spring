package com.udacity.exercises.m17.web;

import java.util.Map;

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
        // LEARNER_TODO 7: Make this endpoint throw your business exceptions so the handler runs.
        // Look up the requested product id in STOCK to find how many units are available.
        //   - If the id is not in STOCK (no such product), throw your product-not-found
        //     exception, passing the id.
        //   - Otherwise, if the requested quantity is greater than the available units, throw
        //     your insufficient-stock exception, passing the id, the requested quantity, and the
        //     available units.
        // When neither problem occurs, leave the success path below as-is. You do not catch
        // these exceptions here: they bubble up to your global handler, which renders the page.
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
