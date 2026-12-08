package com.udacity.exercises.m11.web;

import java.util.List;

import com.udacity.exercises.m11.catalog.Product;
import com.udacity.exercises.m11.catalog.ProductRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// TODO 1
@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // TODO 1
    // TODO 3
    // TODO 7
    @GetMapping("/products")
    public String list(@RequestParam(required = false) String category, Model model) {
        List<Product> products;
        if (category != null && !category.isBlank()) {
            products = productRepository.findByCategory(category);
        } else {
            products = productRepository.findAll();
        }
        model.addAttribute("products", products);
        model.addAttribute("categories", productRepository.findCategories());
        model.addAttribute("selectedCategory", category);
        return "products/list";
    }

    // TODO 4
    @GetMapping("/products/new")
    public String newForm(Model model) {
        model.addAttribute("product", new Product());
        return "products/new";
    }

    // TODO 2
    @GetMapping("/products/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id).orElse(null);
        model.addAttribute("product", product);
        return "products/detail";
    }

    // TODO 5
    @PostMapping("/products")
    public String create(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        Product saved = productRepository.save(product);
        // TODO 6
        redirectAttributes.addFlashAttribute("message", "Added \"" + saved.getName() + "\" to the catalog.");
        return "redirect:/products";
    }
}
