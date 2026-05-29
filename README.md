# Locker CLI

A command-line locker management application implemented in **Java 11+** with Maven.

It supports logging in as users, registering lockers as `admin`, reserving lockers for package pickup, managing waiting queues when lockers are full, and checking user delivery status. All state is held in memory for the current process only.

---

## Requirements

- Java 11 or higher
- Maven 3.6 or higher

---

## Install dependencies

```bash
mvn compile
```

## Run the application

```bash
mvn exec:java
```

Or build a fat JAR and run it directly:

```bash
mvn package
java -jar target/locker-cli-1.0.0.jar
```

## Run tests

```bash
mvn test
```

## Commands

### Session

| Command | Description |
|---|---|
| `login <user>` | Log in (auto-creates user if new). Use `login admin` for admin. |
| `logout` | End the current session. |

### Locker management

| Command | Description |
|---|---|
| `add-locker <locker-id>` | Register a new locker. **Admin only.** |
| `list-lockers` | Show all lockers and their status. |

### Locker Reserve

| Command | Description |
|---|---|
| `reserve <locker-id>` | Reserve an available locker. |
| `release <locker-id>` | Release a locker assigned to you. Auto-assigns next in queue. |
| `queue <locker-id>` | Join the waiting queue for a reserved locker. |

### Account

| Command | Description |
|---|---|
| `status` | Show your assigned lockers and queue positions. |
| `help` | Show all commands. |
| `exit` | Quit the application. |

## Example session

```text
login admin
Hello, admin!
You have access to locker management.

add-locker A101
Locker A101 has been registered.

logout
Goodbye, admin!

login Alice
Hello, Alice!
You do not have any lockers assigned.

reserve A101
Locker A101 has been reserved for you.

status
Assigned lockers:
1. A101
```

---

## Project structure

```
src/
├── main/java/com/dxn/locker/
│   ├── Main.java                    # REPL entry point (Scanner)
│   ├── App.java                     # Wires all dependencies
│   ├── cli/
│   │   ├── Command.java             # Interface
│   │   ├── CommandParser.java
│   │   ├── CommandRouter.java
│   │   ├── ParsedCommand.java
│   │   └── handlers/                # One class per command
│   ├── domain/                      # Pure entities (User, Locker, LockerStatus)
│   ├── service/                     # Business logic
│   ├── storage/InMemoryStore.java   # HashMap-based in-memory state
│   └── exception/                   # Typed RuntimeException hierarchy
└── test/java/com/dxn/locker/
    ├── cli/CommandParserTest.java
    ├── service/                     # Unit tests per service
    └── integration/FullFlowTest.java
```
