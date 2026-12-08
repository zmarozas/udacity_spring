# Module 3 Exercise: Refactor a Notification Service with Dependency Injection

## Scenario

A small notification feature has grown into a maintenance problem. The `NotificationService` builds its own `EmailSender` and `SmsSender` with `new`, so the senders are welded to the service. You cannot swap an implementation, you cannot reuse a sender elsewhere, and you cannot test the service in isolation. Every change to a sender ripples back into the service.

You will hand that wiring over to Spring. Instead of constructing its own collaborators, the service will declare what it needs and let the container supply it. Along the way you will register three senders, tell Spring which one is the default, ask for a specific one by name, and gate a third sender so it only appears when a named environment is active.

## What you will build

A loosely coupled `NotificationService` that receives its senders through its constructor rather than creating them. Three senders (`EmailSender`, `SmsSender`, `SlackSender`) are discovered by component scanning. The email sender is the default for any unqualified `Sender` dependency, the SMS sender is requested by name, and the Slack sender only joins the application when a `slack` environment is switched on. A small runner prints which senders were registered and shows the service routing messages to the right one.

## Before you start

- Run the app to see the unfinished starting point:
  ```
  mvn spring-boot:run
  ```
  The app starts and exits immediately with no notification output. None of the senders are registered as beans yet, the service has no constructor to receive them, and the runner does nothing. That blank result is your baseline.

## LEARNER TODOs

1. **Register the three senders as Spring-managed beans.** Open `EmailSender`, `SmsSender`, and `SlackSender` in the `sender` package. Mark each class with the stereotype that lets component scanning discover it and register it as a bean. In each one, finish the `send` method so it prints the message with its channel prefix: `[EMAIL] `, `[SMS] `, and `[SLACK] ` respectively.

2. **Refactor `NotificationService` to use constructor injection.** Remove the idea that the service creates its own senders. Add a constructor that accepts two `Sender` values as parameters and assigns them to the existing fields, so Spring supplies the collaborators instead of the service building them.

3. **Make the email sender the default `Sender`.** In `EmailSender`, mark the bean as the preferred choice so that an unqualified `Sender` dependency resolves to it when more than one `Sender` bean exists. This is what the first constructor parameter of the service will receive.

4. **Request the SMS sender by name.** Back in `NotificationService`, restrict the second constructor parameter so Spring selects the bean whose name matches the SMS implementation, rather than the default. The first parameter still resolves to the default sender from task 3, and the second now targets the SMS sender specifically.

5. **Gate the Slack sender behind a named environment.** The Slack sender should not join every run. In `SlackSender`:
   - (a) Restrict the bean so it is only registered when the environment named `slack` is active.
   - (b) Activate that environment at run time from the command line (no code change): `mvn spring-boot:run -Dspring-boot.run.profiles=slack`.
   - (c) Read the registered-sender count in the console and confirm it changes when the `slack` environment is on versus off.

6. **Write the runner that demonstrates the wired design.** Open `NotificationRunner` and fill in the `run` method:
   - (a) Print how many `Sender` beans were registered, then print the simple class name of each sender in the injected list.
   - (b) Ask the service to send one default notification and one SMS notification, passing any message text you like.
   - (c) Run the app and read the console to confirm which concrete sender handled each call, and watch the registered count change once the `slack` environment is switched on.

   *Checkpoint:* run the app with `mvn spring-boot:run` and verify the output matches the expected format below, confirming both routes are wired correctly. Email handles the default notification and SMS handles the SMS notification, even though both fields are typed as `Sender`.

## Check your work

Run the app with the default environment:

```
mvn spring-boot:run
```

You should see two senders registered and each notification routed to the right channel (the message text reflects whatever you passed in task 6):

```
Registered senders: 2
 - EmailSender
 - SmsSender
[EMAIL] Your talk has been accepted
[SMS] Reminder: your session starts at 10am
```

Now run with the `slack` environment active:

```
mvn spring-boot:run -Dspring-boot.run.profiles=slack
```

The Slack sender now appears in the registered list, so the count rises to three. The default notification still goes to email and the SMS notification still goes to SMS, because the default bean and the named bean have not changed:

```
Registered senders: 3
 - EmailSender
 - SlackSender
 - SmsSender
[EMAIL] Your talk has been accepted
[SMS] Reminder: your session starts at 10am
```

When your output matches, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| `@Component` | Makes a class eligible for component scanning so Spring can register it as a bean |
| Constructor injection | Supplies a class's required collaborators through its constructor |
| `@Primary` | Marks the preferred bean for a single unqualified dependency when several beans share one type |
| `@Qualifier` | Narrows the matching beans for a particular injection point |
| `@Profile` | Registers a bean only when a named Spring profile is active |
| Collection injection | Supplies every active bean of a matching type, such as all active `Sender` beans in a list |

## Hints

- Work through the `LEARNER_TODO` markers in numerical order because the service wiring depends on the sender beans being registered first.
- If Spring reports that the first `Sender` parameter has more than one candidate, check that the email sender is marked as the preferred bean.
- If the SMS route still uses email, check that the second constructor parameter narrows the candidates using `smsSender`, the generated bean name used by this exercise.
- Activating the `slack` profile should change the number of registered senders, but it should not change the default or SMS routes.
