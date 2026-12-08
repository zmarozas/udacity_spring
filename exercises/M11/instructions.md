# Module 11 Exercise: A Product Catalog Web App

## Scenario

A small online shop needs a web page to manage its product catalog. The team wants the simplest thing that works: a page that lists every product, a way to narrow the list down to one category, a detail page for a single product, and a form for adding a new one. When someone adds a product, they should land back on the list with a short "added" confirmation. Reloading that page must not resubmit the form or create a duplicate product.

Spring MVC is built for exactly this. A controller is a plain Spring bean whose methods answer HTTP requests: one method per route, each returning the name of a view to render and handing data to that view through a model object. In this exercise you build a `ProductController` that maps four routes (a list, a detail page, a new-product form, and a create action), reads a category from the query string, captures a product id from the URL path, binds submitted form fields onto a `Product`, and uses the post-redirect-get pattern so a successful create bounces the browser to a fresh listing with a one-time flash message.

## What you will build

A runnable Spring Boot web application that serves a product catalog over HTTP. Browsing to `/products` lists every product in a table; adding `?category=...` narrows the list to one category and remembers the choice in a drop-down. Each row links to `/products/{id}`, a detail page that renders the single product or a "not found" message when no product has that id. `/products/new` serves a form, and submitting it POSTs to `/products`, saves the product, and redirects the browser back to the listing where a green "added" message appears exactly once. An in-memory repository is seeded with five products and the Thymeleaf templates are already written, so your work is entirely in the controller: mapping the routes and filling the model.

## Before you start

- Run the app to see the unfinished starting point. This exercise runs a web server, so the application stays up until you stop it with Ctrl+C:
  ```
  mvn spring-boot:run
  ```
  Watch for the startup banner in the logs. It always prints, because the repository and its seed data are already wired:
  ```
  === product-catalog started ===
  Seeded products : 5
  Categories      : [Accessories, Displays, Peripherals]
  Browse the list : http://localhost:8080/products
  Add a product   : http://localhost:8080/products/new
  ===============================
  ```
  Now open http://localhost:8080/products in a browser. The controller is still a plain class with no request mappings, so Spring MVC does not connect any URL to it yet and you get a 404 (Whitelabel Error Page) at every catalog route. That 404 is your baseline. As you map the routes and fill the model, each page comes to life.

## LEARNER TODOs

All of your work is in `ProductController` (under `src/main/java/.../web`). The repository, the `Product` class, and the three Thymeleaf templates are done; do not change them.

1. **Turn the class into a controller and map the listing.** Open `ProductController`. Mark the class with the stereotype annotation that lets Spring MVC discover it as a request-handling controller. Then map the `list()` method to handle GET requests for the path `/products`, give it access to a `Model` (the object that carries data to the view), load every product from the repository, and place that list on the view under the attribute name the template reads (`products`). Keep returning the logical view name `products/list`.

   *Checkpoint:* restart the app and open http://localhost:8080/products. The page now shows a table of all five seeded products: Mechanical Keyboard, Wireless Mouse, 27-inch Monitor, USB-C Hub, and Laptop Stand.

2. **Add the product detail page.** Map the `detail()` method to handle GET requests for a single product whose id is part of the URL path, for example `/products/3`. Declare that id as a placeholder segment in the mapping's path, then capture that path segment and bind it to the `id` parameter. Look the product up by id (the repository's `findById` returns an `Optional`; fall back to `null` when nothing matches so the template can show its "not found" branch), and place the result on the view (through a `Model`) under the attribute name `product`. Keep returning `products/detail`.

   *Checkpoint:* open http://localhost:8080/products/3. You should see the detail for the 27-inch Monitor (category Displays, price 249.99). Now open http://localhost:8080/products/999; because no product has that id, the page shows "Product not found" instead.

3. **Filter the listing by category.** Back in `list()`, add a method parameter that binds an optional query-string value named `category` off the request URL. Mark the binding not-required, because `/products` with no query string must still list everything. When a category is supplied, load only the matching products with the repository's `findByCategory(...)`; otherwise load them all. Then place two more things on the view so the filter drop-down can render and remember the selection: the full category list (`findCategories()`) under the attribute name `categories`, and the chosen category under the attribute name `selectedCategory`.

   *Checkpoint:* open http://localhost:8080/products?category=Peripherals. The table now shows exactly two rows, the Mechanical Keyboard and the Wireless Mouse, and the drop-down shows Peripherals as the selected category. Removing the query string (plain `/products`) lists all five again.

4. **Serve the new-product form.** Map the `newForm()` method to handle GET requests for the path `/products/new` and return the form view name `products/new`. Through a `Model`, place a fresh, empty `Product` on the view under the attribute name `product` so the form has a blank object to bind its fields to when it renders.

   *Checkpoint:* open http://localhost:8080/products/new. The form renders with empty Name, Category, and Price fields and a Create product button.

5. **Handle the create-product submission.** Map the `create()` method to handle POST requests for the path `/products`. Let Spring build a `Product` from the submitted form fields by binding the request's form data onto the `Product` method parameter (the form inputs are named `name`, `category`, and `price`), then save that product through the repository. At this step, return the list view name `products/list` so the method compiles and saves; task 6 refines this same method to use a redirect.

6. **Apply the post-redirect-get pattern after a create.** Refine the same `create()` method so that submitting the form leaves the browser on a fresh listing with a one-time confirmation.
   - (a) Give the method access to the Spring helper for one-time flash attributes, and use its flash-attribute facility to stash a short success message under the attribute name `message`. A good message names the product, for example: `Added "Webcam" to the catalog.`
   - (b) Change the return from a plain view name to a redirect to the listing path `/products`, so the browser issues a brand-new GET and reloading the resulting page cannot resubmit the form.
   - (c) The list template already shows a `message` paragraph when one is present, so no template change is needed.

   *Checkpoint:* open http://localhost:8080/products/new, add a product (for example Name `Webcam`, Category `Peripherals`, Price `64.00`), and submit. The browser lands on `/products` (note the address bar reads `/products`, not `/products/new`), the new product appears in the table, and a green message reads `Added "Webcam" to the catalog.` Reload the listing once: the message is gone, because a flash attribute survives exactly one redirect and is then discarded.

7. **Confirm the model wiring and view resolution end to end.** This task adds no new method; it is where you verify the controller you built.
   - (a) Make sure every view-rendering handler method takes a `Model` and fills it with the attributes its template needs: the product list in `list()`, the single product in `detail()`, and the empty form object in `newForm()`.
   - (b) Confirm each method returns a logical view name like `products/list`, and that Spring resolves those names to the matching Thymeleaf templates under `src/main/resources/templates`.
   - (c) Run the app and walk every route, confirming each page renders with its model data filled in.

## Check your work

Restart the app one final time:

```
mvn spring-boot:run
```

Then walk all four routes in a browser:

- `http://localhost:8080/products` lists all five seeded products in a table.
- `http://localhost:8080/products?category=Peripherals` narrows the table to the two Peripherals products and keeps Peripherals selected in the drop-down.
- `http://localhost:8080/products/3` shows the 27-inch Monitor detail; `http://localhost:8080/products/999` shows the "not found" message.
- `http://localhost:8080/products/new` serves the form; submitting it redirects to `/products`, lists the product you just added, and shows its green confirmation message once, with the message gone after a reload.

When every route behaves as described and a create redirects to the list with a one-time message, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| `@GetMapping` and `@PostMapping` | Route different HTTP methods and paths to controller methods |
| `Model` | Carries named values from a controller into the selected view template |
| `@PathVariable` | Reads a value embedded in the request path, such as a product id |
| `@RequestParam` | Reads an optional query-string value, such as a category filter |
| Form binding | Builds a Java object from request fields whose names match its properties |
| Post-redirect-get | Redirects after a successful POST so refreshing the destination does not submit the form again |
| Flash attribute | Carries a value through one redirect and removes it after the following request |

## Hints

- Keep logical view names relative to the templates directory, for example `products/list`.
- Use the same model attribute names that the supplied templates expect: `products`, `product`, `categories`, `selectedCategory`, and `message`.
- Treat `/products/new` as the fixed path and `/products/{id}` as the variable path; their mapping annotations make the distinction explicit.
- Save the bound product before redirecting, then add the confirmation message as a flash attribute rather than a query parameter.
