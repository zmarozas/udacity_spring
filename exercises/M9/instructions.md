# Module 9 Exercise: A Validated Payment Service Configuration

## Scenario

A payments platform runs the same service in three very different places. On a developer laptop it talks to a local sandbox, retries almost nothing, and only needs to handle US dollars. In staging it points at a shared remote environment that stands in for the real thing, retries a little, and handles a few currencies. In production it talks to the live payment gateway, retries patiently, and supports the full currency list. None of those settings belong in the code: they change per environment, and a wrong value (a blank API key, a retry count of zero, a missing endpoint) should stop the service from starting at all rather than failing quietly on the first live payment.

Spring Boot handles this with type-safe configuration: you describe the shape of your settings as a plain Java class, let Boot bind external properties onto it, and attach validation rules so an invalid configuration fails fast at startup. In this exercise you will build a `PaymentServiceConfig` with nested credentials and a retry policy plus a list of supported currencies, validate every field, supply three profile-specific YAML files that vary the endpoint and retry settings, and prove that each profile binds the right values and that a bad value brings the application down on purpose.

## What you will build

A runnable Spring Boot application that binds a `payment.*` block of external configuration onto a strongly-typed `PaymentServiceConfig` object, with nested `Credentials` (endpoint and API key) and `RetryPolicy` (max attempts and backoff) groups and a list of supported currencies. Every field carries a validation rule, so the application refuses to start when the configuration is invalid. Three profiles drive the values: run under `dev` and it binds local-sandbox settings, run under `staging` and it binds shared-remote settings, run under `prod` and it binds live-gateway settings. A startup runner logs the active profile and the resolved configuration so the differences between environments are visible the moment the app boots.

## Before you start

- Run the app to see the unfinished starting point. There is no web server in this exercise, so the application boots, runs its startup logic, and returns you to the command prompt:
  ```
  mvn spring-boot:run
  ```
  Almost nothing is wired yet. The configuration class is a plain component, so no external properties are bound onto it, and the service has not been handed the configuration. Among the startup logs you will see the placeholder block:
  ```
  Active profile      : (default)
  === payment-service configuration ===
  TODO 3: configuration not wired yet
  =====================================
  ```
  That placeholder block is your baseline. As you complete the tasks it turns into a real report of the active profile's settings.

## LEARNER TODOs

1. **Declare the configuration-properties class.** Open `PaymentServiceConfig`. Right now it is a plain component so the application can start. Replace that placeholder role with the annotation that binds a group of external properties onto a typed class, and give it the prefix `payment` so every `payment.*` key from the YAML files lands on these fields. Leave the two nested static classes (`Credentials` and `RetryPolicy`) in place as the homes for the grouped sub-settings: the binder fills a nested object whenever a property key descends into it, for example `payment.credentials.endpoint`. The application class already turns on configuration-property scanning, so once this is a configuration-properties class it is picked up automatically.

2. **Add the validation rules.** Staying in `PaymentServiceConfig`, first add the class-level annotation that switches on validation for a configuration-properties class. Without it, broken values bind silently and the application starts anyway, which is exactly what you want to prevent. Then remove the stub default values on the nested fields and add the per-field constraints. (These constraints come from the standard Jakarta Bean Validation set; the validation starter that provides them is already on the classpath.)
   - (a) On `Credentials`: the `endpoint` must not be blank and must look like an http or https URL; the `apiKey` must not be blank and must be at least 8 characters. Also mark the `credentials` field on the outer class so validation cascades into the nested object.
   - (b) On `RetryPolicy`: `maxAttempts` must fall between 1 and 10, and `backoffMillis` must fall between 0 and 60000. Also mark the `retryPolicy` field on the outer class so validation cascades into that nested object.
   - (c) On the outer class: `supportedCurrencies` must not be empty, so at least one currency is always configured.

3. **Wire the configuration into the service.** Open `PaymentService`. Have the container hand this service the configuration-properties bean through its constructor (constructor injection), and hold onto it in a field. Then fill in `logActiveConfiguration()` so it reads the bound configuration off that field and logs the resolved values, replacing the placeholder line. Log the endpoint, the API key length (rather than the key itself), the retry max-attempts and backoff, and the supported-currencies list, so the active profile's settings are visible at startup.

4. **Create the dev profile values.** Open `application-dev.yml`. A profile-specific file like this one is one of Spring Boot's property sources: when its profile is active, its values are layered on top of the plain `application.yml`, which is why each environment can supply its own settings without touching the code. Under a top-level `payment` key, supply the values that bind to `PaymentServiceConfig`. Dev is the local-laptop profile, so use developer-friendly values: a `localhost` http endpoint, an API key of at least 8 characters, the smallest valid retry settings (a single attempt and zero backoff), and a single supported currency. Remember relaxed binding: a Java field named `maxAttempts` is written in kebab-case as `max-attempts` in YAML.

   *Checkpoint:* run the app under the dev profile. Running each profile explicitly is what makes the active-profile line report the profile by name:
   ```
   mvn spring-boot:run -Dspring-boot.run.profiles=dev
   ```
   The startup block now reports your dev settings (your endpoint and currency may differ; the shape is what matters):
   ```
   Active profile      : dev
   === payment-service configuration ===
   Endpoint            : http://localhost:8080/payments
   API key length      : 18
   Retry max attempts  : 1
   Retry backoff (ms)  : 0
   Supported currencies: [USD]
   =====================================
   ```

5. **Create the staging profile values.** Open `application-staging.yml`. Staging stands in for production, so give the `payment` block realistic shared-remote values that clearly differ from dev: a remote https endpoint, a higher but still valid retry count and a real backoff, and a few supported currencies.

   *Checkpoint:* run the app under the staging profile and confirm the report shows your staging values, distinct from dev (your exact endpoint, key, and currencies may differ; the shape is what matters):
   ```
   mvn spring-boot:run -Dspring-boot.run.profiles=staging
   ```
   ```
   Active profile      : staging
   === payment-service configuration ===
   Endpoint            : https://staging.payments.devsummit.com/v1
   API key length      : 20
   Retry max attempts  : 3
   Retry backoff (ms)  : 500
   Supported currencies: [USD, EUR, GBP]
   =====================================
   ```

6. **Create the prod profile values.** Open `application-prod.yml`. Prod is the live environment, so use production-grade values that differ from both dev and staging: the production https endpoint, the highest valid retry count and the longest backoff, and the fullest currency list.

   *Checkpoint:* run the app under the prod profile and confirm the report shows your prod values, distinct again:
   ```
   mvn spring-boot:run -Dspring-boot.run.profiles=prod
   ```
   ```
   Active profile      : prod
   === payment-service configuration ===
   Endpoint            : https://api.payments.devsummit.com/v1
   API key length      : 21
   Retry max attempts  : 5
   Retry backoff (ms)  : 2000
   Supported currencies: [USD, EUR, GBP, JPY, AUD]
   =====================================
   ```

## Check your work

Run the app under each profile one final time and confirm the three reports differ by endpoint, retry settings, and currency list:

```
mvn spring-boot:run -Dspring-boot.run.profiles=dev
mvn spring-boot:run -Dspring-boot.run.profiles=staging
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

Under `dev` the report shows the local-sandbox values, under `staging` the shared-remote values, and under `prod` the live-gateway values, with the active profile named on the first line each time.

Then prove the validation fails fast. You do not need to break a YAML file: override a single property on the command line so it violates its rule. Command-line arguments sit at the top of Spring Boot's property-source precedence, above every property file, so a value passed with `--` overrides the same key from the active profile's YAML. Push `max-attempts` below its allowed minimum of 1:
```
mvn spring-boot:run -Dspring-boot.run.profiles=dev -Dspring-boot.run.arguments=--payment.retry-policy.max-attempts=0
```
Instead of the startup block, the application stops during startup and prints the offending property:
```
***************************
APPLICATION FAILED TO START
***************************

...

Property: payment.retryPolicy.maxAttempts
Value: "0"
Reason: must be greater than or equal to 1
```
The `Started PaymentServiceApp` line never appears, which is the whole point: a misconfigured payment service does not come up at all. Try a blank API key the same way (`--payment.credentials.api-key=`) and the nested-object rules fire, proving the cascade from task 2 is working.

When each profile binds its own values and an invalid value stops the application at startup, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| `@ConfigurationProperties` | Binds a group of external settings onto a typed Java object by prefix |
| Relaxed binding | Maps kebab-case property names such as `max-attempts` onto camelCase Java fields such as `maxAttempts` |
| Nested configuration | Groups related settings in nested objects while keeping one type-safe root configuration class |
| `@Validated` | Runs Jakarta Bean Validation rules after configuration values bind and fails startup when they are invalid |
| Cascaded validation | Uses `@Valid` so constraints inside nested configuration objects also run |
| Profile-specific YAML | Supplies a different set of values for each active environment without changing Java code |

## Hints

- Keep the configuration prefix as `payment`; the nested field names complete the property path automatically.
- Remove the starter defaults before relying on validation, or a missing property may be hidden by a valid Java value.
- Add `@Valid` to both nested-object fields so their own constraints take part in startup validation.
- Test one invalid override at a time. The failure report names the exact property, rejected value, and validation reason.
