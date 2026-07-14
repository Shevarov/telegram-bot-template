package by.ilya.telegrambot.bot.command.registrar.impl;

import by.ilya.telegrambot.bot.command.Command;
import by.ilya.telegrambot.bot.command.HelpEntry;
import by.ilya.telegrambot.bot.command.registrar.CommandRegistry;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CommandRegistryImpl implements CommandRegistry {
    private final List<Command> commands;

    public CommandRegistryImpl(@Lazy List<Command> commands) {
        this.commands = commands;
    }

    @Override
    public List<Command> getAllCommands() {
        return commands;
    }

    public List<Command> getAllHelpEntries() {
        return commands.stream()
                .filter(c -> c.getCommand() != null && c instanceof HelpEntry)
                .toList();
    }
}
