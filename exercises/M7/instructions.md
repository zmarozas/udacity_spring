# Module 7 Exercise: A Configurable Bookmark Service

## Scenario

A small startup is standing up the backend for its new bookmark service, and it needs to run the same application in two very different places. On a developer laptop it should run on a convenient port, print plenty of detail to the console so problems are easy to chase down, and write to a throwaway database. In production it should run on a different port, stay quiet so the logs are not flooded, and write to its own separate database. Before anyone writes a single bookmark feature, the team wants the service coming up cleanly in both worlds, with no second copy of the code and no pile of hand-edited config every time it moves between them.

Spring Boot solves this with profiles: one application that reads a different slice of configuration depending on which profile is active. In this exercise you will assemble a Boot 4 application from modular starters, give it a web endpoint that reports which environment it is running in and a custom startup banner, and wire up `dev` and `prod` profiles that differ by server port, logging level, and datasource. Then you will prove the differences are real by reading the startup logs and asking the application's own Actuator endpoints which profile won.

## What you will build

A runnable Spring Boot application assembled from the Boot 4 modular starters (web MVC, Actuator, and Data JPA) plus an embedded, file-backed H2 database. It serves a `GET /hello` greeting that names the environment it is running in, prints a custom startup banner, and exposes a handful of Actuator endpoints over HTTP. Two profiles drive its behavior: run it under `dev` and it comes up on one port with verbose logging and a development database file; run it under `prod` and it comes up on a different port, stays quiet, and uses a separate production database file. A startup runner logs the active profile, port, and datasource so the contrast is visible the moment the app boots.

## Before you start

- Run the app to see the unfinished starting point:
  ```
  mvn spring-boot:run
  ```
  Almost nothing is wired yet. The application boots, prints a placeholder banner, logs a line like `Started BookmarksApp in 1.2 seconds`, and then exits right back to the command prompt a moment later. Two things explain that quick exit. There is no web server yet (the web MVC starter is task 1), so nothing keeps the application running and a request to `http://localhost:8080/hello` is refused. And the application class is not yet a component-scanning Boot application (task 2), so the startup runner that reports the active profile, port, and datasource has not been registered and prints nothing yet. That bare, exits-immediately state is your baseline. Once you finish task 1 the embedded web server keeps the app running, and you stop it with Ctrl+C.

## LEARNER TODOs

1. **Add the modular starters and a database driver to the pom.** Open `pom.xml`. The core Boot starter is already there; leave it in place and add four more dependencies. Three of them sit under the `org.springframework.boot` group: the servlet web MVC starter, the Actuator starter, and the Data JPA starter. Boot 4 splits the web stack by name, so reach for the blocking MVC starter rather than the older unqualified web one. The fourth is the H2 database driver from the `com.h2database` group at runtime scope.

   *Checkpoint:* run `mvn -q -DskipTests compile` again. It should still succeed, and you should see the new dependencies download (or resolve from your local cache).

2. **Make the application class the Boot entry point.** Open `BookmarksApp`. It has a `main` method that already hands the class to the Boot launcher, but the launcher has nothing to act on yet. Add the single composed Spring Boot annotation that bundles configuration, component scanning, and auto-configuration together so the container bootstraps from this class.

3. **Turn the controller into a web endpoint that reports the environment.** Open `HelloController` in the `web` package. Mark it as a REST-style controller so the container registers its methods as HTTP handlers that write their return value straight to the response body. Have Spring supply the application's `Environment` through the constructor, the same way `StartupRunner` already does, and use it to read the active profile (the solution also reads the `spring.application.name` value). Map the `hello()` method to an HTTP GET at the path `/hello`, and return a short greeting that names the active environment. Add the matching imports.

   *Checkpoint:* run `mvn spring-boot:run`, then in another terminal run `curl http://localhost:8080/hello`. With no profile active, the greeting names the default environment:
   ```
   Hello from bookmark-service, running in the default environment.
   ```
   Stop the app with Ctrl+C.

4. **Give each profile its own port and logging level.** Open `application-dev.yml` and `application-prod.yml`. In each file set the embedded-server port with the `server.port` property and the root logging level with the `logging.level.root` property. (In YAML these nest, so for example `server.port` is written as a `port:` key under a top-level `server:` key.) Use these exact values so the two profiles clearly differ:
   - `dev`: port `8081`, root logging level `DEBUG` (chatty, prints far more than the default).
   - `prod`: port `9090`, root logging level `WARN` (quiet, only surfaces warnings and errors).

5. **Point each profile at its own H2 database.** Staying in the same two files, set the datasource URL with the `spring.datasource.url` property so each profile writes to its own H2 file, and tell the JPA layer to create or update the schema on startup with the `spring.jpa.hibernate.ddl-auto` property set to `update`. (These nest in YAML the same way: `spring.datasource.url` becomes a `url:` key under `datasource:` under a top-level `spring:` key.) Use these exact URLs:
   - `dev`: `jdbc:h2:file:./data/devdb`
   - `prod`: `jdbc:h2:file:./data/proddb`

   *Checkpoint:* run the app under each profile and watch the startup runner's block change.
   ```
   mvn spring-boot:run -Dspring-boot.run.profiles=dev
   ```
   Among the logs (which are now very chatty at `DEBUG`) the runner reports the dev settings:
   ```
   INFO  StartupRunner - Active profile : dev
   INFO  StartupRunner - Server port    : 8081
   INFO  StartupRunner - Datasource URL : jdbc:h2:file:./data/devdb
   ```
   Stop it, then run under `prod`:
   ```
   mvn spring-boot:run -Dspring-boot.run.profiles=prod
   ```
   The app now comes up on port `9090`. At `WARN` level the runner's `INFO` lines are suppressed, so the console is much quieter. You can confirm the prod settings through the Actuator endpoints in task 8. A `./data/devdb.mv.db` (or `proddb`) file appears on disk once the datasource is in use. Stop the app with Ctrl+C.

6. **Add a custom startup banner.** Open `banner.txt` in `src/main/resources`. A placeholder is already there (it carries the `LEARNER_TODO 6` note); replace its contents with your own. Spring Boot picks this file up automatically and prints it instead of the default banner. Put whatever you like in it; a couple of clean, informative lines work well. To make it informative, you can reference Boot's built-in placeholders, which Spring resolves at startup: `${spring.application.name}` for the app name, `${spring-boot.version}` for the running Boot version, and `${spring.profiles.active:default}` for the active profile (the part after the colon is the fallback when no profile is set).

   *Checkpoint:* run `mvn spring-boot:run -Dspring-boot.run.profiles=dev`. Your banner prints at the very top of the startup output, with any placeholders filled in. The solution's banner shows:
   ```
   bookmark-service  ::  Spring Boot 4.0.6
   active profile: dev
   ```
   Stop the app with Ctrl+C.

7. **Add Spring Boot DevTools for live restart.** This task wires up the developer-experience tooling that restarts the app automatically when you change code.
   - (a) In `pom.xml`, add the Boot developer-tools dependency under the `org.springframework.boot` group, and mark it optional so it never leaks onto the classpath of anything that depends on this app. DevTools is a plain dependency, not a starter, so it has no `-starter-` in its name.
   - (b) Leave the restart feature on. It is enabled by default, so simply do not switch it off anywhere in `application.yml`.
   - (c) Confirm it works the way DevTools is meant to be used: from an IDE running the application, change the greeting string in `HelloController` and save. DevTools watches the build output and triggers a quick automatic restart, so the next request returns the new greeting without you stopping and restarting by hand. (When the app is launched from the IDE, saving a recompiled file is what trips the restart; a one-off `mvn spring-boot:run` from the terminal will not restart on save the same way.)

   Note: DevTools is usually already in your local Maven cache, so a normal build resolves it. In the rare case it is missing and your build is offline, fetch it once while online (for example `mvn dependency:get -Dartifact=org.springframework.boot:spring-boot-devtools:4.0.6`), then build again.

8. **Expose the Actuator endpoints and confirm the active profile.** Open `application.yml`. Most Actuator endpoints stay off the web by default, so expose the ones this exercise checks by setting the `management.endpoints.web.exposure.include` property. List `health`, `env`, and `info` (the endpoint ids) as its value (a comma-separated list). Note that the environment endpoint's id is the abbreviated `env`, which is also why its URL is `/actuator/env`.

   *Checkpoint:* run the app under a profile and ask Actuator what is going on.
   ```
   mvn spring-boot:run -Dspring-boot.run.profiles=prod
   ```
   - Health is now reachable. `curl http://localhost:9090/actuator/health` returns a status of `UP`:
     ```
     {"groups":["liveness","readiness"],"status":"UP"}
     ```
   - The environment endpoint reports the active profile. `curl http://localhost:9090/actuator/env` shows `"activeProfiles":["prod"]`, and tracing `server.port` back through `curl http://localhost:9090/actuator/env/server.port` shows it came from `application-prod.yml`.
   - Run the same app with `-Dspring-boot.run.profiles=dev` (on port `8081`) and the env endpoint reports `"activeProfiles":["dev"]` instead, with `server.port` sourced from `application-dev.yml`.

   To watch the auto-configuration decisions Spring Boot makes for you, start the app with the debug flag and read the report it prints near the top of the logs:
   ```
   mvn spring-boot:run -Dspring-boot.run.profiles=dev -Dspring-boot.run.arguments=--debug
   ```
   You will see a CONDITIONS EVALUATION REPORT listing which auto-configurations matched (positive matches) and which were skipped (negative matches). Stop the app with Ctrl+C.

## Check your work

The payoff of this exercise is the contrast between the two profiles, so run it both ways.

Under `dev`:

```
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

The custom banner prints with `active profile: dev`, the app comes up on port `8081`, the logs are verbose at `DEBUG`, and the startup runner reports the dev datasource:

```
INFO  StartupRunner - Active profile : dev
INFO  StartupRunner - Server port    : 8081
INFO  StartupRunner - Datasource URL : jdbc:h2:file:./data/devdb
```

`curl http://localhost:8081/hello` returns your greeting, and `curl http://localhost:8081/actuator/env` reports `"activeProfiles":["dev"]`. Stop the app with Ctrl+C.

Under `prod`:

```
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

The banner prints with `active profile: prod`, the app comes up on port `9090`, and the logs are quiet at `WARN` (the runner's `INFO` block is suppressed). `curl http://localhost:9090/hello` still returns your greeting, `curl http://localhost:9090/actuator/health` returns status `UP`, and `curl http://localhost:9090/actuator/env` reports `"activeProfiles":["prod"]` with `server.port` sourced from `application-prod.yml`. A separate `./data/proddb.mv.db` file is created on disk. Stop the app with Ctrl+C.

When the two runs differ by port, log level, and datasource exactly as above, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| Modular starters | Add focused Boot 4 capabilities such as Web MVC, Actuator, and Data JPA to the application |
| `@SpringBootApplication` | Combines application configuration, component scanning, and auto-configuration at the entry point |
| Profile-specific configuration | Lets `application-dev.yml` and `application-prod.yml` override common settings for different environments |
| File-backed H2 database | Stores each profile's embedded database in its own file instead of keeping it only in memory |
| Spring Boot DevTools | Restarts the application after the IDE recompiles a changed class during development |
| Actuator exposure | Controls which management endpoint ids are reachable over HTTP |

## Hints

- Use `spring-boot-starter-webmvc` for the servlet MVC application. The older `spring-boot-starter-web` name is deprecated in Boot 4.
- Keep shared settings in `application.yml`; place only the environment-specific overrides in the profile files.
- DevTools watches the compiled classpath. Run the app from the IDE, then save a changed class so the IDE recompiles it and triggers the restart.
- Actuator uses the endpoint id `env`, so both the exposure list and the request path use that abbreviation.
