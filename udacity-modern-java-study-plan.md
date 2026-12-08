# Study Plan: Udacity Modern Java Web Development

| | |
|---|---|
| **Enrolled** | Dec 2026 |
| **Curriculum updated** | 22 Nov 2026 |
| **Stack** | Spring Boot 4 · Hibernate 7 · Spring Security 7 · JDK 25 |

## Contents

- [Until Dec 26: holiday plan](#until-dec-26-holiday-plan)
- [Purpose](#purpose)
- [Ground rules](#ground-rules)
- [Priority by course](#priority-by-course)
- [Walk pairing (audiobooks)](#walk-pairing-audiobooks)
- [Personal build (the portfolio piece)](#personal-build-the-portfolio-piece)
- [Readiness check (after course 3)](#readiness-check-after-course-3)
- [Using Claude while studying](#using-claude-while-studying)
- [Checkpoints](#checkpoints)
- [Billing](#billing)
- [Now redundant](#now-redundant)

---

## Until Dec 26: holiday plan

Paid month ends **Dec 26**. Goal: finish the "do properly" part of course 1, then the pause starts. About **3 to 4 hours a week**, as 45 to 60 minute sessions.

**How it fits your week**
- Hook sessions to habits you already keep: right after a gym day, or after cooking, before the evening starts. A walk is the warm-up, not the session.
- **Bad day? 20 minutes counts.** Read the exercise instructions, or watch one video. Then stop, guilt-free.
- **Gaming is in the plan.** Session first, then game as much as you like. Missed a day? Just pick up the next box.
- Skip for now: M11, M13, M15 (MVC views, forms, Thymeleaf) and M23 (SpEL).

### Week 1 (Dec 8 to 13) · ~3 h
- [x] M3: DI refactor (notification service) *(Dec 8)*
- [ ] M5 lesson: bean lifecycle and scopes
- [ ] M5 exercise: pool, cart, request context. Nail the prototype-in-singleton `Provider` lookup.
- [ ] 20 min: write 3 lines in `NOTES.md` ("Changed since Spring 2004")

### Week 2 (Dec 14 to 20) · ~4 h
- [ ] M7 lesson + exercise: profiles, config precedence (bookmark service)
- [ ] M9 lesson + exercise: validated `@ConfigurationProperties` (payment config)
- [ ] M17 lesson + exercise: `@ControllerAdvice` + correlation IDs

### Week 3 (Dec 21 to 26) · ~3 h, then Christmas
- [ ] M19: Actuator, secured (one session)
- [ ] M21: AOP logging and timing aspects (two sessions; this is the `@Transactional` proxy groundwork for course 2)
- [x] **Pause is set:** Dec 26, 2026 to Mar 27, 2027. If momentum is good by Dec 23, resume it in Udacity settings. No guilt either way.
- [ ] Dec 24 to 26: off. Fully.

---

## Purpose

**Primary goal:** meet the Fed readiness condition.

> Walk someone through a Spring Boot + Kafka service I built myself, and defend the design: transaction boundaries, why the consumer is idempotent, duplicate delivery, poison messages.

**Second goal:** AI in Java (Spring AI, LangChain4j, RAG).

The certificate doesn't matter. Nobody checks it.

---

## Ground rules

No week numbers, no quotas. Progress is measured by checkpoints, not dates.

| When | What |
|---|---|
| Mornings | Lessons (cognitive energy) |
| Weekends | Exercises and projects on the Legion |
| Walks | Matching audiobook chapters ([table below](#walk-pairing-audiobooks)) |
| Weekday evenings | Off |

- **One course at a time.** The Udemy agentic course and the Manning projects wait until this is done or dropped.
- **Write the code yourself.** Use Claude as a tutor and reviewer, not as the author (see [Using Claude](#using-claude-while-studying)).
- **Two-week test:** if lessons are happening without forcing, continue. If they feel like an obligation, cancel before the next billing date. No guilt.

---

## Priority by course

| Course | Hours | Treatment |
|---|---:|---|
| 1. Spring Framework & Spring Boot | 19 | Skim, except for the delta since 2004 |
| 2. Hibernate & JPA | 20 | **Core: do everything, including the project** |
| 3. REST, Microservices, AI, Kafka | 24 | **Core: do almost everything, including the project** |
| 4. Security, DevOps, Production | 24 | Selective; project optional |

### Course 1: Spring Framework & Spring Boot *(skim)*

**Do properly** (this is the delta since 2004):

- [ ] Spring Boot fundamentals: starters, **auto-configuration and the back-off model**, Boot 4 modular starters
- [ ] Externalized configuration: precedence, profiles, **`@ConfigurationProperties` over `@Value`**
- [ ] DI with constructor injection, `@Primary`, `@Qualifier`
- [ ] Bean scopes: prototype injected into a singleton (the `Provider` lookup)
- [ ] `@ControllerAdvice` exception handling
- [ ] Actuator
- [ ] **AOP and proxies.** Needed to understand the `@Transactional` self-invocation trap in course 2.

**Skim or skip:** Thymeleaf, MVC form binding with views, SpEL.

**Project (TalkBoard):** optional. Do it only if the lessons went fast. It's a cheap way to get used to the review cycle.

### Course 2: Hibernate & JPA *(core)*

Do all lessons and the project (**Transactional Banking Persistence Platform**).

**You must be able to explain, without notes:**

- [ ] The four entity states and what moves an entity between them
- [ ] Why LAZY is the default, how N+1 happens, and the fixes: JOIN FETCH, `@EntityGraph`, `@BatchSize`, DTO projections
- [ ] **`@Transactional`: proxy mechanics, the self-invocation trap, propagation (`REQUIRED` vs `REQUIRES_NEW`), isolation, rollback rules**
- [ ] Optimistic (`@Version`) vs pessimistic locking, and when `SKIP LOCKED` fits (work queues)
- [ ] Keyset vs offset pagination
- [ ] Connection pool sizing (HikariCP)

**Translate to your world:**

| Course concept | Your world |
|---|---|
| Optimistic locking | Order versioning |
| `REQUIRES_NEW` for audit records | The "audit survives rollback" pattern |

### Course 3: REST, Microservices, AI, Kafka *(core)*

Do all lessons and the project (**AI-powered RMA engine**). Skim GraphQL and gateway/discovery.

**Highest value:**

- [ ] REST design, DTOs with records, MapStruct, **RFC 9457 Problem Details**
- [ ] **WebFlux vs virtual threads.** Your concurrency vocabulary gap. Pair it with Goetz ch. 16 and JEP 444.
- [ ] Resilience4j: circuit breaker, retry with backoff, bulkhead
- [ ] **Kafka: consumer groups, retries, dead-letter topics**
- [ ] **Event sourcing, CQRS, sagas.** Home turf. Practise saying it in mainstream vocabulary (see table below).
- [ ] Spring AI (ChatClient, structured output, tools) and LangChain4j (AI services, memory, tools)
- [ ] RAG: chunking, embeddings, vector search, re-ranking
- [ ] OpenAPI, MockMvc slice tests, integration tests

| Neeve term | Mainstream vocabulary |
|---|---|
| Neeve journals | Event store |
| Replay | Projection rebuild |
| Cancel/bust | Compensating step |

➡️ After this course, run the [readiness check](#readiness-check-after-course-3).

### Course 4: Security, DevOps, Production *(selective)*

**Do:**

- [ ] Spring Security 7 architecture: filter chain, lambda DSL
- [ ] OAuth2 resource server with JWT and scopes
- [ ] Structured logging with correlation IDs, W3C Trace Context
- [ ] Metrics and tracing with OpenTelemetry, Prometheus, Grafana
- [ ] Multi-stage Dockerfile
- [ ] JVM profiling on JDK 25

**Skim:** Kubernetes basics, OWASP Top 10.

**Skip unless curious:** form login with remember-me, Vault, Spring Cloud Config, ELK (you know Kibana from work), Jenkins blue-green deployment.

**Project (Udapay):** optional.

---

## Walk pairing (audiobooks)

| While studying | Listen to |
|---|---|
| Course 2: transactions, locking | DDIA, transactions chapter |
| Course 3: microservices, sagas, CQRS | Richardson, *Microservices Patterns*: decomposition, sagas, event sourcing, CQRS chapters |
| Course 3: Kafka | DDIA, stream processing chapter |
| Course 4: observability | Richardson: observability patterns |

---

## Personal build (the portfolio piece)

Start **after course 3**, on the Legion, in your own GitHub repo, built fresh against the public FIX spec. **Nothing from work.**

1. **Execution-report consumer:** Spring Boot 4 + Kafka. Parse raw FIX, persist `35=8` messages.
   - Idempotency: unique constraint on **`SenderCompID` + `ExecID`**, in the same transaction as the write. Commit the offset after the DB commit.
   - Unparseable messages go to a dead-letter topic.
   - Why not `MsgSeqNum`: it resets per session.
2. **Explain endpoint:** parse locally first, then Spring AI narrates the structured message (FIX Explorer).
3. **MCP server:** expose order-timeline tools over the persisted data (Spring AI has MCP server support; check the current starter name).
4. **Small eval set:** known questions with expected answers, scored automatically.
5. **AWS later:** Richardson's Manning project (*Deploy Services*, project 4, EKS) covers the gap this course leaves.

---

## Readiness check (after course 3)

Answer out loud, without notes, as if to an interviewer:

- [ ] Where does the transaction start and end in your consumer, and why there?
- [ ] What happens if the consumer crashes after the DB commit but before the offset commit?
- [ ] Why is the consumer idempotent, and what is the key?
- [ ] What happens to a poison message? How do you replay it after a fix?
- [ ] How does a saga compensate a failed step? Give the trading example.
- [ ] Why does `@Transactional` not work on a call from the same class?
- [ ] Optimistic vs pessimistic locking: which one, where, and why?
- [ ] Virtual threads vs WebFlux: when would you pick each? When should you avoid virtual threads?

> ✅ If all of these hold up, the Fed condition is met. Start watching the FRS Workday portal in earnest.

---

## Using Claude while studying

| ✅ Do | ❌ Don't |
|---|---|
| Explain an error | Generate project code for submission |
| Review your code *after* you've written it | |
| Quiz you on a lesson | |
| Play interviewer on the readiness check | |
| Translate a concept into Neeve/Solace terms | |

Why not generate code: Udacity reviews may have rules on AI use (check), and generated code defeats the purpose.

**Notes:** keep one `NOTES.md` per course with two sections:

```markdown
## Changed since Spring 2004

## Interview answers in my own words
```

---

## Checkpoints

- [ ] **Two weeks in:** lessons happening without forcing? If not, cancel.
- [ ] **After course 2:** can explain `@Transactional` proxies, N+1 fixes, locking choices.
- [ ] **After course 3:** readiness check passes. Fed condition met.
- [ ] **After course 4 (selective):** decide whether to keep the subscription. Keep it only if you'd actually use the agentic AI courses next. Otherwise cancel.

---

## Billing

- [ ] Confirm the resumed rate matches the old frozen rate (~$85/mo), not the Black Friday plan that converts to a higher month-to-month price.
- [ ] Cancel the month you stop using it.

---

## Now redundant

**Covered by this course:**

- Manning *REST with Spring*
- Manning *Kafka and Spark*

**Still useful:**

- Manning Python Kafka series (Python refresh, later)
- Richardson *Deploy Services* (AWS)
- Udemy agentic course (after this course, one at a time)
