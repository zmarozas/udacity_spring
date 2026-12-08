# Module 15 Exercise: A Dynamic Product Catalog with Thymeleaf

## Scenario

You have inherited a small online shop for Trailhead Outfitters, a fictional gear store. The site has three pages: a product list, a single-product detail page, and an about page. Right now each page is hand-written static HTML. The header, the navigation bar, and the footer are copied and pasted into all three files, so a single wording change means editing the same block three times. The product list shows one fake product that never changes, prices are placeholders, and every link is a hard-coded address. None of it reflects the real catalog sitting in the application's data.

In this exercise you turn that static site into a dynamic, data-driven one using Thymeleaf. You define the header, navigation, and footer once as reusable fragments and pull them into every page. You render the real product list by looping over the catalog, show a "Sale" badge only on the products that are actually discounted, and build every link so it always points at the right place. By the end, changing the footer once changes it everywhere, and adding a product to the catalog makes it appear on the page with no template edits at all.

## What you will build

A working `product-catalog` web app. When the exercise is done, `http://localhost:8080/products` lists every product from the catalog, each row numbered, each name linking to its own detail page, with a "Sale" badge and a struck-through original price on the discounted items only. `http://localhost:8080/products/1` shows a single product's full detail, and an unknown id such as `/products/999` returns a clean 404. `http://localhost:8080/about` shows static copy. All three pages share one header, one nav bar, and one footer, defined a single time, and the nav bar underlines whichever section you are currently on.

## Before you start

- Run the app to see the unfinished starting point:
  ```
  mvn spring-boot:run
  ```
  On boot you will see a startup banner:
  ```
  === product-catalog started ===
  Products loaded : 4
  On sale         : 2
  Browse catalog  : http://localhost:8080/products
  About page      : http://localhost:8080/about
  ===============================
  ```
  The banner tells you the catalog already holds four products and two of them are on sale, but the pages do not show any of that yet. The controller and the in-memory catalog are already wired for you, so every route responds; the templates are what is unfinished. Open `http://localhost:8080/products` in a browser: the page loads, but it shows a single hard-coded "Product name" row with placeholder `$0` prices, and the header reads "Page" instead of a real title. `http://localhost:8080/about` loads with the same placeholder header. `http://localhost:8080/products/1` resolves too, but its detail page still shows placeholder text, while an unknown id such as `http://localhost:8080/products/999` already returns a clean 404. Each page also carries its own copied-and-pasted header, nav, and footer. Stop the app with Ctrl+C when you are ready to start.

## How the pieces fit together

The starter already contains every file you need, with the dynamic parts removed from the templates. The Java side is complete and provided; you work entirely in the Thymeleaf templates.

Provided (you do not change these):

- `web/CatalogController.java` serves the three pages and places the data each one needs on the model.
- `catalog/Product.java` is a record for one product. It exposes an `onSale()` flag (true when the product has a sale price) and a `currentPrice()` helper.
- `catalog/ProductRepository.java` holds the four products in memory and offers `findAll()` and `findById(...)`.

You edit these (the templates):

- `resources/templates/fragments/header.html`, `nav.html`, and `footer.html` are the shared building blocks you turn into fragments.
- `resources/templates/list.html`, `detail.html`, and `about.html` are the three pages that pull those fragments in and render the data.

Every page receives two model attributes from the controller: `pageTitle` (the title shown in the header) and `activeNav` (the name of the current section, either `products` or `about`). The list page also receives the product collection under `products`, and the detail page receives a single `product`. All of the CSS, including the `.active`, `.badge`, and `.was` styles, is already in place; you only add Thymeleaf attributes.

## LEARNER TODOs

1. **Make the header a reusable fragment with a title.** In `fragments/header.html`, mark the `<header>` element as a named Thymeleaf fragment called `header` that accepts one parameter for the page name (name the parameter `title`). Then make the page-name span show that passed-in `title` value instead of the static word "Page", using Thymeleaf's text attribute. This lets any page reuse the header and hand it its own title.

2. **Declare the nav and footer fragments.** Name the two remaining shared blocks so pages can pull them in.
   - In `fragments/nav.html`, mark the `<nav>` element as a named fragment called `nav` that accepts one parameter for the current section (name it `active`); you use that parameter in task 6.
   - In `fragments/footer.html`, mark the `<footer>` element as a named fragment called `footer` (no parameters).

3. **Pull the three fragments into every page.** In each of `list.html`, `detail.html`, and `about.html`, replace the three inline placeholder blocks (the copied header and nav near the top, and the footer near the bottom) with fragment insertions that bring in the `header`, `nav`, and `footer` fragments you just named. Pass `pageTitle` to the header fragment and `activeNav` to the nav fragment. Use the insertion style that swaps the host element out for the fragment, so no leftover wrapper tag remains. The same three insertions repeat on all three pages.

4. **Render one row per product by looping the catalog.** In `list.html`, replace the single hard-coded product row with a row that repeats once for every product in the `products` collection, using Thymeleaf's iteration attribute. Capture an iteration status value alongside the loop variable so you can show the row number: display the running one-based count followed by a full stop in the `.row-num` span.

5. **Show the "Sale" badge and was-price only on discounted products.** In both `list.html` and `detail.html`, make the "Sale" badge appear only when the current product is on sale (the product exposes an on-sale flag for exactly this), using Thymeleaf's conditional attribute. On those same on-sale products, also show the original price struck through in the `.was` span; products that are not on sale show only their current price.

   *Checkpoint:* restart the app and open `http://localhost:8080/products`. The shared header now shows the real title "Products", and the list shows all four products, numbered 1 to 4. The "Sale" badge and a struck-through original price appear on `Trail Runner Backpack` (was `$119.00`, now `$89.00`) and `Merino Hiking Socks` (was `$24.00`, now `$18.00`), and on no others. The product names are not links yet, and the nav bar is not highlighted yet; you wire both in task 6.

6. **Build the detail view and wire every navigation link.** This task has three parts. Each part is marked in the starter with the matching `LEARNER_TODO 6(a)`, `6(b)`, or `6(c)` comment; note that part (b) appears in two files.
   - (a) In `detail.html`, bind the single `product` into the page: its name into the heading, its description into the paragraph, and its prices into the `.price` block (current price in the `.now` span), each using Thymeleaf's text attribute in place of the static placeholders.
   - (b) Build the links with Thymeleaf's URL-building attribute instead of hand-written addresses: on `list.html`, make each product name link to `/products` with that product's id as a path segment, writing the segment as a named placeholder in the path (a name in curly braces) and supplying its value from the current product in the attribute's parenthesized binding list; on `detail.html`, point the two back-links at `/products` and `/about`.
   - (c) In `fragments/nav.html`, point both nav links at their routes with the URL-building attribute, and highlight the current one: add the CSS class `active` to a link only when the fragment's `active` parameter matches that link's section name. Use Thymeleaf's class-appending attribute (the one that adds to a link's existing `class` value rather than overwriting it), driven by a single-branch conditional expression (a condition followed by the class name, with no else), so nothing is added when it does not match.

## Check your work

Run the app one final time:

```
mvn spring-boot:run
```

Then visit the pages in a browser. You should see:

- `http://localhost:8080/products` lists all four products, numbered 1 to 4. The "Sale" badge and a struck-through original price appear on the first product (`Trail Runner Backpack`, was `$119.00`, now `$89.00`) and the third (`Merino Hiking Socks`, was `$24.00`, now `$18.00`), and on no others. The Products link in the nav bar is highlighted.
- `http://localhost:8080/products/1` shows the `Trail Runner Backpack` detail page with its description, the "Sale" badge, the was-price `$119.00`, and the current price `$89.00`. Its back-links return you to the product list and the about page.
- `http://localhost:8080/products/2` shows the `Insulated Water Bottle` detail page with no badge and no was-price (it is not on sale), and a current price of `$34.00`.
- `http://localhost:8080/products/999`, or any id with no matching product, returns an HTTP 404.
- `http://localhost:8080/about` shows the static about copy, reusing the very same header, nav bar, and footer, with the About link highlighted.

When your pages behave this way, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| `th:fragment` | Names a reusable template block and can declare values that callers must pass |
| `th:replace` | Replaces the host element with the selected fragment so no extra wrapper remains |
| `th:each` | Repeats an element for every item in a collection and can expose iteration status |
| `th:if` | Renders an element only when its condition is true |
| Link expressions | Build context-aware application URLs with the `@{...}` syntax |
| `th:classappend` | Adds a CSS class conditionally without overwriting an element's existing classes |

## Hints

- Use wrapped fragment expressions: `~{template :: fragment}` when there are no parameters, or `~{template :: fragment(value)}` when passing one.
- Pass `pageTitle` into the header and `activeNav` into the nav on all three pages.
- The iteration status `count` is one-based, which matches the row numbers the page needs.
- Apply the same sale condition to both the badge and the original price so non-sale products show neither.
- Build the detail link with a named path placeholder and supply the current product id in the expression's binding list.
