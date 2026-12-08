# Module 23 Exercise: SpEL for a Document Vault

## Scenario

You maintain a document vault: a small service that stores files for users and lets them read and delete those files. Three things about it need to stay flexible without rewriting Java. First, the storage path is assembled from two separate settings (a base folder and an application name) that operations may change per environment. Second, reads should be cached so a popular document is not loaded from the backing store on every request, but a very large document should never sit in the cache and eat memory. Third, only the person who owns a document, or an administrator, may delete it.

You could hard-code all of this, but the path would be brittle, the cache key and size rule would be buried in method bodies, and the delete check would be an `if` statement repeated wherever delete is called. Spring lets you express these concerns through small expressions evaluated at the right moments: one computes the path from properties, two control the cache key and oversized-entry veto, and one decides who is allowed to delete. In this exercise you wire all four across three contexts.

## What you will build

A runnable Spring Boot application with a `DocumentService` whose behavior is driven by four expressions across three contexts. A computed storage path is injected by combining two properties into the single value `/storage/documents`. Reads of `getDocument(id)` are cached under a key built from the id, except that any document larger than a configurable byte threshold is loaded fresh every time and never cached. Deletes are guarded so that only the document owner or a user holding the ADMIN role may proceed; anyone else is refused. A startup runner exercises all three behaviors and prints the results, so the moment the app boots you can see the path, watch which reads hit the store, and watch which users are allowed to delete.

## Before you start

- Run the app to see the unfinished starting point. There is no web server in this exercise, so the application boots, runs its startup logic, and returns you to the command prompt:
  ```
  mvn spring-boot:run
  ```
  A `DemoRunner` runs on boot and tries to drive all three behaviors, but almost nothing is wired yet. The storage path is not injected, the lookup returns nothing so there is no document to cache or delete, and method security is off. You will see a baseline like this:
  ```
  DemoRunner: --- document vault demo ---
  DemoRunner: Computed storage path: null
  DemoRunner: Documents over 0 bytes are never cached
  DemoRunner: Reading doc-1 twice (small, cacheable):
  DemoRunner: Reading doc-3 twice (large, not cacheable):
  DemoRunner: (skipping the delete demo: implement getDocument first so there is a document to delete)
  DemoRunner: --- demo complete ---
  ```
  The path reads `null` because nothing was injected, the threshold reads `0` because that field is unset, no `STORE LOAD` line appears because the lookup returns nothing, and the delete demo is skipped for the same reason. As you complete the tasks, this output fills in.

## How the pieces fit together

The starter contains every file you need. You work across a small set of them, each marked with a `LEARNER_TODO N` comment. The tasks below are in the same order and use the same numbers. A few tasks span two spots or two files (the same idea applied in more than one place); those are called out as part a and part b.

Provided for you (you do not change these):

- `DocumentVaultApp.java` is the application entry point.
- `Document.java` is a simple record with an id, a name, an owner, and a size in bytes.
- `DemoRunner.java` drives all three behaviors on startup so you can run the app and watch the console after each task. It reads the computed path, reads a small document twice and a large document twice, then tries the same delete as three different users. You do not edit it.
- `config/CachingConfig.java` already switches on the caching machinery, so once you mark a method as cacheable it takes effect. There is nothing to add here.
- `application.properties` already defines the two path properties (`storage.base-path=/storage`, `storage.app-name=documents`) and the cache size threshold (`cache.max-cacheable-bytes=1024000`). You read these from your expressions; you do not change the file.
- The three test users in `config/SecurityConfig.java` (a plain user `alice`, an `admin`, and a non-owner `mallory`) are defined for you. You add one switch to that class in task 5.

You complete these:

- `service/DocumentService.java` holds the computed path, the cached lookup, and the guarded delete (tasks 1, 2, 3, 4, and 6).
- `config/SecurityConfig.java` gets the one switch that turns on method-level authorization (task 5, part b).

## LEARNER TODOs

1. **Inject the computed storage path.** In `DocumentService`, the `defaultStoragePath` field should hold `/storage/documents`, assembled at startup from two separate properties rather than written as a literal. Use the same value-injection annotation you would use to pull a single property into a field, but give it a SpEL expression instead of a plain placeholder. Write one expression that reads the `storage.base-path` property and the `storage.app-name` property, places a `/` between them, and concatenates the three parts. Property placeholders are resolved first, then the surrounding expression joins the resulting strings.

2. **Implement the lookup.** Still in `DocumentService`, fill in `getDocument(String id)` so it returns the document stored under that id in the in-memory `backingStore` map. Before returning, log an info line such as `STORE LOAD: reading <id> from the backing store`, passing the id. That line is your visible proof that a real load happened rather than the value coming back from a cache.

   *Checkpoint:* run the app. The path line now shows the computed value, and because the lookup works the runner prints a `STORE LOAD` line each time it reads. Since caching is not in place yet, the small document is loaded on every read, so you see two `STORE LOAD` lines for `doc-1`:
   ```
   DemoRunner: Computed storage path: /storage/documents
   DemoRunner: Reading doc-1 twice (small, cacheable):
   DocumentService: STORE LOAD: reading doc-1 from the backing store
   DocumentService: STORE LOAD: reading doc-1 from the backing store
   ```

3. **Cache the lookup under an expression key.** Add the method-level caching annotation that stores a method's return value in a named cache so a repeated read of the same id is served from the cache instead of running the method again. Name the cache `documents`, and build the cache key from the method argument as an expression that produces `document:` followed by the id value (for example `document:doc-1`). Refer to the id argument by name inside the key expression. The caching machinery is already enabled for you, so this annotation takes effect on its own.

   *Checkpoint:* run the app. The small document is now loaded once and served from the cache on the second read, so `doc-1` produces only one `STORE LOAD` line instead of two:
   ```
   DemoRunner: Reading doc-1 twice (small, cacheable):
   DocumentService: STORE LOAD: reading doc-1 from the backing store
   ```

4. **Never cache an oversized document.** Two parts, both about the size threshold.
   - (a) Inject the threshold into the `maxCacheableBytes` field by reading the `cache.max-cacheable-bytes` property. This is a plain property read, not a computed expression.
   - (b) Extend that same caching annotation so a document larger than that threshold is never cached. The caching annotation has two veto attributes: one evaluated *before* the method runs (so it sees only the arguments) and one evaluated *after* the method returns (so it can also see the returned value). Because the size lives on the returned document and not in an argument, you need the post-method veto attribute. Use it to skip caching when the result is missing or when the returned document's size in bytes is greater than the `maxCacheableBytes` field. Inside that expression, reach the returned object through the result reference and reach this bean's own field through the root-object's target.

   *Checkpoint:* run the app. The large document `doc-3` is over the threshold, so it is loaded fresh on both reads and produces two `STORE LOAD` lines, while the small `doc-1` still produces only one. The threshold line also reports the configured value now:
   ```
   DemoRunner: Documents over 1024000 bytes are never cached
   DemoRunner: Reading doc-1 twice (small, cacheable):
   DocumentService: STORE LOAD: reading doc-1 from the backing store
   DemoRunner: Reading doc-3 twice (large, not cacheable):
   DocumentService: STORE LOAD: reading doc-3 from the backing store
   DocumentService: STORE LOAD: reading doc-3 from the backing store
   ```

5. **Turn on method-level authorization.** Two parts.
   - (a) In `DocumentService`, the `deleteDocument(Document document)` method is the one you will protect. Its body is already written (it removes the document from the store and logs a line); leave the body as-is for now.
   - (b) In `SecurityConfig`, add the class-level annotation (on that `@Configuration` class) that enables method-level security checks across the application. Without it, an authorization rule placed on a method is ignored and every caller gets through. The three test users are already defined for you; you only add this one annotation.

6. **Guard delete with an owner-or-admin rule.** Back in `DocumentService`, add the method-level annotation that checks an authorization expression *before* `deleteDocument` runs. Write the expression to allow the call when EITHER the current user holds the ADMIN role OR the current user's name equals the owner field of the document argument, joined with an `or`. For the role half, use the built-in role-check helper that takes the role name (it adds the `ROLE_` prefix for you). For the owner half, refer to the method argument by name using the leading-hash form to reach its `owner` field, and read the signed-in user's name from the `authentication` object exposed inside the expression. When the rule is not satisfied, Spring blocks the call by throwing an access-denied exception instead of running the method.

   *Checkpoint:* run the app. With the lookup now returning a real document, the runner stops skipping the delete demo and tries the same delete as three users. `alice` owns `doc-1` and is allowed, `admin` holds the ADMIN role and is allowed, and `mallory` is neither the owner nor an admin and is denied:
   ```
   DemoRunner: alice (ROLE_USER) was ALLOWED to delete doc-1
   DemoRunner: admin (ROLE_ADMIN) was ALLOWED to delete doc-1
   DemoRunner: mallory (ROLE_USER) was DENIED deleting doc-1
   ```

## Check your work

Run the app one final time:

```
mvn spring-boot:run
```

Between the two `DemoRunner` bracket lines you should see:

- The computed storage path printed as `/storage/documents`, assembled from the two properties rather than written as a literal.
- One `STORE LOAD` line for the small `doc-1` (loaded once, then served from the cache on the second read).
- Two `STORE LOAD` lines for the large `doc-3` (loaded on every read because it is over the threshold and never cached).
- `alice` ALLOWED, `admin` ALLOWED, and `mallory` DENIED on the delete, proving only the owner or an ADMIN may delete.

When your output matches, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---|---|
| `@Value` with `#{...}` | Evaluates a SpEL expression while Spring creates the bean; nested `${...}` placeholders resolve first |
| `@Cacheable` key | Evaluates an expression against the current method call to decide where a result is cached |
| `unless` | Evaluates after the method returns and can veto caching by inspecting `#result` |
| `#root.target` | Refers to the target bean inside a cache expression, including its configured fields |
| `@PreAuthorize` | Evaluates an authorization expression before a protected method runs |
| `@EnableMethodSecurity` | Activates method-level authorization annotations in the application context |

## Hints

- The `#{...}` wrapper belongs around the computed `@Value` expression. The `key`, `unless`, and authorization attributes already expect SpEL, so their values do not need that wrapper.
- If the second small-document read still prints `STORE LOAD`, check that the cache name and argument-based key are both present on the lookup method.
- Use the post-return cache veto when your decision depends on the document returned by the method. A pre-invocation condition cannot inspect `#result`.
- In the delete rule, keep the role check and ownership check as two alternatives. The role helper adds the `ROLE_` prefix automatically, while the ownership side reads the method argument by name.
