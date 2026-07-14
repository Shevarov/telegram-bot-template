package by.ilya.telegrambot.bot.command.registrar;

import by.ilya.telegrambot.bot.command.Command;

import java.util.List;

public interface CommandRegistry {
    List<Command> getAllCommands();
    List<Command> getAllHelpEntries();
}
