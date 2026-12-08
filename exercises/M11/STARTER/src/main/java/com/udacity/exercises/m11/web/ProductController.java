package com.udacity.exercises.m11.web;

import com.udacity.exercises.m11.catalog.Product;
import com.udacity.exercises.m11.catalog.ProductRepository;

// LEARNER_TODO 1: Turn this plain class into a web controller and map the catalog
// listing so it shows every product.
// (a) Mark the class with the stereotype annotation that lets Spring MVC discover
//     it as a request-handling controller so its methods can answer HTTP requests.
// (b) Map the list() method below to handle GET requests for the catalog path
//     /products, and have it return the logical view name for the list page
//     ("products/list").
// (c) Give the method access to a Model, the object that carries data to the view,
//     then load every product from the repository and place that list under the
//     attribute name the template reads ("products"). The repository is already
//     injected through the constructor.
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // LEARNER_TODO 3: Filter the catalog by category from a query parameter.
    // Add a method parameter that binds the optional query-string value named
    // "category" off the request URL (mark the binding not-required, because
    // /products with no query string must still list everything). When a category is
    // supplied, load only the matching products (productRepository.findByCategory(...));
    // otherwise load them all. Also place the full category list
    // (productRepository.findCategories()) and the chosen category on the view under
    // the attribute names the template reads ("categories" and "selectedCategory") so
    // the filter drop-down can render and remember the selection.
    //
    // LEARNER_TODO 7: Confirm the model wiring and view resolution end to end.
    // This task adds no new method: it is where you verify the controller you built.
    // (a) Make sure every view-rendering handler method takes a Model and fills
    //     it with the attributes its template needs (the list here, the single
    //     product in detail(), the empty form object in newForm()).
    // (b) Confirm each method returns a logical view name (like "products/list") and
    //     that Spring resolves those names to the matching Thymeleaf templates under
    //     src/main/resources/templates.
    // (c) Run the app and walk every route, confirming each page renders with its
    //     model data filled in. The checkpoints in the instructions list what to
    //     expect at each URL.
    public String list() {
        // Stub: no request mapping and no products handed to the view yet, so the
        // page renders empty.
        return "products/list";
    }

    // LEARNER_TODO 4: Map the "new product" form.
    // Map this method to handle GET requests for the path /products/new and return
    // the form view name ("products/new"). Then, through a Model, place a fresh,
    // empty Product on the view (under the attribute name "product") so the form has
    // a blank object to bind its fields to when it renders.
    public String newForm() {
        // Stub: no request mapping and no empty form object supplied, so the form
        // cannot bind and the page fails to render until you wire this up.
        return "products/new";
    }

    // LEARNER_TODO 2: Add the product detail page.
    // (a) Map this method to handle GET requests for a single product whose id is
    //     part of the URL path, for example /products/3. Declare that id as a
    //     placeholder segment in the mapping's path, then bind that captured path
    //     segment onto the id parameter.
    // (b) Look the product up by that id from the repository (findById returns an
    //     Optional; fall back to null when nothing matches so the template can show
    //     its "not found" branch), and place it on the view (through a Model) under
    //     the attribute name "product".
    public String detail(Long id) {
        // Stub: no request mapping, no path binding, and nothing handed to the view.
        return "products/detail";
    }

    // LEARNER_TODO 5 and 6 both build out this create() method. Do 5 first, run it,
    // then layer 6 on top of the same method.
    //
    // LEARNER_TODO 5: Handle the create-product form submission.
    // Map this method to handle POST requests for the path /products. Let Spring
    // build a Product from the submitted form fields by binding the request's form
    // data onto the Product method parameter (the form inputs are named name,
    // category, and price), then save that product through the repository. At this
    // step, return the list view name "products/list" so the method compiles and
    // saves; LEARNER_TODO 6 changes this return into a redirect.
    //
    // LEARNER_TODO 6: Apply the post-redirect-get pattern after a create.
    // (a) Give this method access to the Spring helper that carries one-time flash
    //     attributes across a redirect, and use its flash-attribute facility to stash
    //     a short success message (for example: Added "<name>" to the catalog.) under
    //     the attribute name "message".
    // (b) Change the return from a plain view name to a redirect to the listing path
    //     /products, so the browser issues a fresh GET and re-submitting the form by
    //     reloading is impossible.
    // (c) The list template already shows a "message" paragraph when one is present,
    //     so no view change is needed: a successful create should bounce to the list
    //     and show the message exactly once, then nothing on the next refresh.
    public String create(Product product) {
        // Stub: no request mapping and no form binding, so nothing is saved yet.
        return "products/list";
    }
}
