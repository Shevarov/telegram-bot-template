package by.ilya.telegrambot.bot.command;

import org.telegram.telegrambots.meta.api.objects.Update;

public interface Command {
    boolean canHandle(Update update);

    void handle(Update update);

    default String getCommand() {
        return null;
    }
}
