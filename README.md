# Telegram Bot Template

A reusable Telegram Bot template built with **Java**, **Spring Boot**, and the **TelegramBots API**.

This project demonstrates a clean and extensible architecture that can be used as a starting point for your own Telegram bots.

## Features

- Spring Boot
- TelegramBots API
- Command-based architecture
- Callback query handlers
- User localization (multi-language support)
- User settings
- Automatic `/help` generation
- Automatic `setMyCommands` registration
- Easily extensible structure
- Ready for state-based conversations

---

# Project Structure

```
src
├── command
│   ├── Command.java
│   ├── CommandHandler.java
│   ├── AbstractCommand.java
│   └── impl
│
├── callback
│   ├── Callback.java
│   ├── CallbackHandler.java
│   └── impl
│
├── localization
│
├── service
│
├── config
│
└── resources
    ├── messages_en.properties
    └── messages_ru.properties
```

---

# Requirements

- Java 21+
- Maven 3.9+
- Telegram Bot Token

---

# Creating a Telegram Bot

Open Telegram and search for **@BotFather**.

Run:

```
/newbot
```

Follow the instructions.

After creation you will receive something similar to:

```
7426387463:AAHxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
```

This is your **Bot Token**.

You will also choose a bot username, for example:

```
example_template_bot
```

---

# Configuration

The project expects property:

```properties
telegram.bot.token=YOUR_BOT_TOKEN
```

It is recommended **not** to store the real token in Git.

Instead, use environment variables:

```properties
telegram.bot.token=${BOT_TOKEN}
```

Then set:

Windows

```
BOT_TOKEN=xxxxxxxxxxxxxxxxxxxxxxxx
```

Linux / macOS

```bash
export BOT_TOKEN=xxxxxxxxxxxxxxxxxxxxxxxx
```
---

# If you want to settings bot name you can change bot name in properties

```properties
bot.name=Telegram Bot Template
```

then you should set active ```"bot-name"``` profile on application.yaml


---

# Running the project

Using Maven:

```bash
mvn spring-boot:run
```

or

```bash
./mvnw spring-boot:run
```

---

# Adding a new command

Create a new class:

```java
@Component
public class PingCommand extends AbstractCommand {

    @Override
    public boolean canHandle(Update update) {
        return "/ping".equals(text(update));
    }

    @Override
    public void handle(Update update) {
        send(update, "Pong!");
    }

    @Override
    public String getCommand() {
        return "/ping";
    }

    @Override
    public String getDescriptionKey() {
        return "command.ping";
    }
}
```

Then add localization:

```
messages_en.properties

command.ping=Check bot availability
```

```
messages_ru.properties

command.ping=Проверить доступность бота
```

That's all.

The command will automatically:

- be available to users;
- appear in `/help`;
- be registered in Telegram command menu.

---

# Adding a callback handler

Create a class implementing `Command`.

```java
@Component
public class ExampleCallback implements Command {
    
}
```

Implement:

- canHandle()
- handle()


---

# Localization

Localization files are located in

```
src/main/resources
```

```
messages_en.properties
messages_ru.properties
```

To add another language:

```
messages_de.properties
messages_fr.properties
messages_es.properties
```

---

# User settings

The template already supports storing user settings (for example language).

You can easily extend it with:

- notifications
- timezone
- theme
- custom preferences

---

# Architecture

Incoming Telegram updates are processed as follows:

```
Telegram Update
        │
        ▼
Update Dispatcher
        │
        ├── CommandHandler
        ├── CallbackHandler
        └── StateHandler
```

Each handler is responsible only for its own type of update.

---

# Best Practices

- Keep commands focused on a single responsibility.
- Put business logic into services.
- Store all user-visible strings in localization files.

---

# Technologies

- Java
- Spring Boot
- TelegramBots API
- Maven

---

# License

This project is provided as a template for educational and commercial use.

Feel free to modify and extend it for your own Telegram bots.