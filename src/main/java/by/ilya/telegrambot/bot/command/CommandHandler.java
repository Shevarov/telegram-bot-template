package by.ilya.telegrambot.bot.command;

import by.ilya.telegrambot.bot.command.registrar.CommandRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Update;

@Service
@Slf4j
public class CommandHandler {
    private final CommandRegistry commandRegistry;

    public CommandHandler(CommandRegistry commandRegistry) {
        this.commandRegistry = commandRegistry;
    }

    public void handle(Update update) {
        try {
            for (Command command : commandRegistry.getAllCommands()) {
                if (command.canHandle(update)) {
                    command.handle(update);
                    return;
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }
}
