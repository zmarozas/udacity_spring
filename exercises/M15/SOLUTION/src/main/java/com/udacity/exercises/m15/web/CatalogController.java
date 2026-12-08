package com.udacity.exercises.m15.web;

import com.udacity.exercises.m15.catalog.Product;
import com.udacity.exercises.m15.catalog.ProductRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class CatalogController {

    private final ProductRepository productRepository;

    public CatalogController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    public String list(Model model) {
        model.addAttribute("pageTitle", "Products");
        model.addAttribute("activeNav", "products");
        model.addAttribute("products", productRepository.findAll());
        return "list";
    }

    @GetMapping("/products/{id}")
    public String detail(@PathVariable long id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No product with id " + id));
        model.addAttribute("pageTitle", product.name());
        model.addAttribute("activeNav", "products");
        model.addAttribute("product", product);
        return "detail";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("pageTitle", "About");
        model.addAttribute("activeNav", "about");
        return "about";
    }
}
