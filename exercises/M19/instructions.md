# Module 19 Exercise: A Secured Actuator Monitoring Dashboard

## Scenario

You run an inventory service in production, and the operations team needs a window into how it is doing without you having to add logging endpoints by hand. They want to know the app is alive, what build is deployed, and whether the external systems it depends on are reachable. Spring Boot Actuator gives you exactly that surface: a set of ready-made endpoints for health, build info, metrics, and configuration. But the same endpoints that help your operators would also hand sensitive runtime detail to anyone who asked, so they cannot sit open on the internet.

In this exercise you turn a plain Spring Boot service into one that is ready to monitor. You expose a curated set of Actuator endpoints over HTTP, then lock the whole monitoring surface behind a username and password so only an operator can read it. You also teach Actuator about this app specifically: a custom health check that reports on a flaky external inventory gateway (so the health endpoint goes red the moment that dependency drops), and a custom contributor that stamps the build's identity onto the info endpoint. The payoff is a dashboard a monitoring system could poll, that tells the truth about the app's dependencies, and that strangers cannot read.

## What you will build

A working `inventory-service` app whose Actuator endpoints are exposed, secured, and aware of the app's own dependencies. When the exercise is done, the `/actuator/health` endpoint returns HTTP 401 with no credentials and HTTP 200 with the operator's credentials, showing an overall status plus a per-component breakdown that includes a custom `inventoryGateway` component. The `/actuator/info` endpoint returns a `build` block carrying the app's name, version, build timestamp, and owning team. The metrics and environment endpoints are reachable with credentials too, while any endpoint you did not expose stays unreachable. Best of all, when you restart the app with the simulated gateway turned off, the `inventoryGateway` component flips to DOWN, the overall health flips to DOWN, and the endpoint returns HTTP 503: the dashboard reflects the real state of the dependency.

## Before you start

Run the app to see the unfinished starting point:

```
mvn spring-boot:run
```

On boot, the startup banner prints a menu of the monitoring endpoints and the operator credentials. It reports that the inventory service is ready and its monitoring surface is secured with HTTP Basic, gives the operator credentials (username `operator`, password `monitor-me`, role `ACTUATOR`), confirms the simulated inventory gateway is available, and lists the commands to try — one denied call with no credentials, and four allowed calls with the operator credentials:

Denied (no credentials):

- curl -i http://localhost:8080/actuator/health

Allowed (operator credentials):

- curl -u operator:monitor-me http://localhost:8080/actuator/health
- curl -u operator:monitor-me http://localhost:8080/actuator/info
- curl -u operator:monitor-me http://localhost:8080/actuator/metrics
- curl -u operator:monitor-me http://localhost:8080/actuator/env

Right now those commands do not behave as the menu promises. The starter only serves `/actuator/health` (the lone endpoint Boot exposes by default), and it shows a single aggregated status line with no component detail. The custom gateway check and the build-info block are not wired in. And the security configuration is a stub: the filter chain protects nothing and there are no users defined, so the operator credentials in the menu do not authenticate. Your job is to make every line of that menu true. Stop the app with Ctrl+C when you are ready to start.

## How the pieces fit together

The starter contains every file you need. You work across a small set of them, each marked with a `LEARNER_TODO N` comment. The tasks below are in the same order and use the same numbers.

**Provided for you (you do not change these):**

- `InventoryServiceApp.java` is the application entry point, and `StartupRunner.java` prints the endpoint-and-credentials menu on boot.
- The Actuator, Spring Security, and web starters are already on the classpath, so the endpoints and the security machinery are available; you just have to configure them.
- A property named `inventory.gateway.available` (default `true`) acts as the toggle for the simulated external gateway. The health check and the startup banner both read it, so you can flip the dependency on and off from the command line and watch the health status follow.

**You complete these:**

- `application.properties` is where you open up the endpoints and turn on the health detail (tasks 1 and 2).
- `health/InventoryGatewayHealthIndicator.java` is the custom health check you finish (task 3).
- `info/BuildMetadataInfoContributor.java` is the custom info contributor you finish (task 4).
- `config/ActuatorSecurityConfig.java` is where you secure the endpoints and define the operator user (tasks 5, 6, and 7).

## LEARNER TODOs

**1. Expose the monitoring endpoints over HTTP.** In `application.properties`, set the management exposure-include property to the comma-separated list of endpoint ids you want reachable over HTTP: the health, info, metrics, and environment endpoints. Use exactly `health,info,metrics,env` (the environment endpoint's id is `env`, not `environment`). Out of the box Boot only serves the health endpoint, so this is what opens the rest of the surface.

**2. Show the per-component health breakdown.** Still in `application.properties`, set the health show-details property to `always`. By default the health endpoint reports only the single aggregated status line; this makes it list each contributing component (including the custom gateway check you are about to write) along with its details.

**3. Write a custom health check for the external gateway.** In `InventoryGatewayHealthIndicator.java`, build a health check that reports on the simulated inventory gateway so its state appears as its own component under the health endpoint.

- (a) Make the class implement Actuator's health-contributor contract: the single-method interface whose method returns a health result. Implement that method.
- (b) Inside it, call the provided `probeGateway()` helper. When the probe succeeds, return a health result whose status is up; when it fails, return one whose status is down. Attach a couple of descriptive details to each result (for example the gateway URL already declared in the class, and a short human-readable message) so they show up in the endpoint.

Because the class is a Spring component, Actuator discovers it automatically and folds its status into the overall health. One down component pulls the whole app's status down.

**4. Surface build metadata through the info endpoint.** In `BuildMetadataInfoContributor.java`, write a custom info contributor that stamps this build's identity onto the info endpoint.

- (a) Make the class implement Actuator's info-contributor contract: the single-method interface that receives an info builder to populate. Implement that method.
- (b) Inside it, attach a single `build` entry holding these four key/value pairs: application `inventory-service`, version `1.0.0`, buildTimestamp `2026-06-02T09:00:00Z`, and team `fulfillment-platform`.

This component is discovered automatically too, and Actuator merges what you add into the info endpoint's response.

**5. Switch on HTTP Basic authentication.** In `ActuatorSecurityConfig.java`, inside the filter-chain bean, turn on HTTP Basic so a client can present a username and password on each request. Use the framework's default Basic setup. Without this, there is no way for the operator to supply credentials.

**6. Scope the filter chain to the Actuator endpoints and require the role.** Still in `ActuatorSecurityConfig.java`, make the security configuration take effect and protect only the monitoring surface.

- (a) Add an annotation to the configuration class that switches on Spring Security's web filter chain. The class is already a `@Configuration`; this is a separate annotation you add alongside it.
- (b) In the same filter-chain bean, scope the chain to the Actuator URL space (the `/actuator/**` path) so it governs the monitoring endpoints and leaves anything else alone.
- (c) Authorize every request into that space by requiring the caller to hold the `ACTUATOR` role (authorize by role rather than permitting all requests).

**7. Define the operator user.** Still in `ActuatorSecurityConfig.java`, replace the stub user-details service with one backed by a single in-memory user that HTTP Basic can authenticate against. Give the user the username `operator` and the password `monitor-me`, and grant the `ACTUATOR` role. For this teaching exercise you can store the password with the `{noop}` prefix so no password encoder is required.

**Checkpoint:** restart the app with `mvn spring-boot:run`. The simulated gateway is available by default. Try these commands:

- curl -i http://localhost:8080/actuator/health
- curl -i -u operator:wrong-password http://localhost:8080/actuator/health
- curl -u operator:monitor-me http://localhost:8080/actuator/health
- curl -u operator:monitor-me http://localhost:8080/actuator/info

You should see:

- With no credentials, the health endpoint returns HTTP 401.
- With the operator credentials, the health endpoint returns HTTP 200 with an overall status UP, and among the components an `inventoryGateway` entry with status UP and your details (the gateway URL and the "responded to the ping check" message), alongside Boot's own components such as diskSpace, ping, and ssl.
- With the operator credentials, the info endpoint returns the `build` block with application `inventory-service`, version `1.0.0`, buildTimestamp `2026-06-02T09:00:00Z`, and team `fulfillment-platform`.
- A wrong password returns HTTP 401.

**8. Verify the surface is secured, the dependency drives health, and only the exposed endpoints answer.** This task is verification only; there is no code marker for it. Run the app and confirm each behavior end to end.

**(a) Confirm the lock holds.** With no credentials the health endpoint returns HTTP 401, with the operator credentials it returns HTTP 200, and a wrong password returns HTTP 401:

- curl -i http://localhost:8080/actuator/health
- curl -i -u operator:wrong-password http://localhost:8080/actuator/health
- curl -u operator:monitor-me http://localhost:8080/actuator/health

**(b) Confirm the other exposed endpoints answer with credentials.** Each of these returns HTTP 200:

- curl -u operator:monitor-me http://localhost:8080/actuator/env
- curl -u operator:monitor-me http://localhost:8080/actuator/metrics

**(c) Confirm exposure is selective.** This returns HTTP 404, because `beans` was never added to the include list. Even valid credentials cannot reach an endpoint you did not expose:

- curl -u operator:monitor-me http://localhost:8080/actuator/beans

**(d) Confirm the dependency drives the health status.** Stop the app and restart it with the gateway turned off:

```
mvn spring-boot:run -Dspring-boot.run.arguments=--inventory.gateway.available=false
```

Now check the health endpoint with the operator credentials:

- curl -u operator:monitor-me http://localhost:8080/actuator/health

It returns HTTP 503, the `inventoryGateway` component reads status DOWN with the "did not respond" message, and the overall status is DOWN. One unhealthy component pulls the whole app's status down: that aggregation is what a monitoring system reacts to.

## Check your work

Run the app one final time (gateway available, the default):

```
mvn spring-boot:run
```

You should see:

- The health endpoint returns HTTP 401 with no credentials; with the operator credentials it returns HTTP 200, overall status UP, and an `inventoryGateway` component reporting UP with its details.
- The info endpoint returns the `build` block with the application name, version, build timestamp, and owning team.
- The environment and metrics endpoints return HTTP 200 with credentials, while the beans endpoint returns HTTP 404.
- Restarting with the gateway turned off (`--inventory.gateway.available=false`) flips the `inventoryGateway` component and the overall status to DOWN, and the health endpoint returns HTTP 503.

When your app behaves this way, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| Endpoint exposure | Selects which Actuator endpoint ids are available over HTTP |
| Health details | Controls whether the health response includes the individual contributing components and their details |
| `HealthIndicator` | Contributes one dependency-specific status to the aggregate application health |
| `InfoContributor` | Adds a named block of application metadata to the info endpoint |
| Security filter-chain scope | Applies one authorization policy only to requests that match the Actuator URL space |
| Role-based authorization | Requires an authenticated user to hold the `ACTUATOR` role before reaching a management endpoint |
| Health status mapping | Returns HTTP 503 when a DOWN component makes the aggregate application health DOWN |

## Hints

- Exposure and authorization solve different problems. An endpoint must be exposed before valid credentials can reach it.
- In Boot 4, import the health contributor types from `org.springframework.boot.health.contributor`.
- Scope the filter chain with `/actuator/**`, then require the role for every request handled by that chain.
- `.roles("ACTUATOR")` creates the authority that `hasRole("ACTUATOR")` expects.
- Test the 401, 200, 404, and 503 paths separately so each result proves one part of the configuration.
