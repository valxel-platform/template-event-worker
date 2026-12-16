# Working on this repo

Built from the Valxel template for an event worker (Java 21, Spring Kafka). README.md explains the design; this file is
what to know before changing it.

## Commands

```bash
./gradlew test        # unit and integration tests; needs Docker for Postgres and Kafka
./gradlew check
```

Run them before you call a change done.

## Where a change goes

| To change | Edit |
| --- | --- |
| What an event does to the store | an `EventHandler` per event type (`greeting/GreetingSavedHandler.java` is the example) |
| The store | `greeting/GreetingStore.java` and its JDBC, DynamoDB and Firestore versions |
| Topics and their data contracts | `events/EventContracts.java`, `contracts/` |
| Configuration | `config/WorkerProperties.java`, `src/main/resources/application.yaml` |

## Conventions

- Applying an event must be idempotent: the same event twice changes nothing (`Position`, `AppliedEventsPruner`).
- An event that breaks its contract goes to the dead-letter topic, never half-applied.
- No PHI or tokens in logs, spans or error reports.

## Don't edit

- Platform packages (`audit`, `events`, `flags`, `outcomes`, `observability`): change them in the template, not per product, so every service keeps the same contracts.
- `.github/workflows/security.yml` and `.github/scripts/`: managed by the platform.
