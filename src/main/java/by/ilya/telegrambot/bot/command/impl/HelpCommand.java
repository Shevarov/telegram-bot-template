package by.ilya.telegrambot.bot.command.impl;

import by.ilya.telegrambot.bot.command.Command;
import by.ilya.telegrambot.bot.command.HelpEntry;
import by.ilya.telegrambot.bot.command.registrar.CommandRegistry;
import by.ilya.telegrambot.bot.events.MessageEvent;
import by.ilya.telegrambot.bot.model.CommandName;
import by.ilya.telegrambot.bot.service.LocalizationService;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Comparator;

@Component
@AllArgsConstructor
public class HelpCommand implements Command, HelpEntry{
    private final ApplicationEventPublisher applicationEventPublisher;
    private final LocalizationService localizationService;
    private final CommandRegistry commandRegistry;

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return false;
        }

        String message = update.getMessage().getText();
        String localizedMessage = localizationService.getLocalizedMessage(update.getMessage().getChatId(), "menu.help");
        return message.equals(localizedMessage) || message.equals(getCommand());
    }

    @Override
    public void handle(Update update) {
        long chatId = update.getMessage().getChatId();

        StringBuilder builder = new StringBuilder();
        builder.append(localizationService.getLocalizedMessage(chatId, "help.available")).append(":\n\n");

        commandRegistry.getAllHelpEntries().stream()
                .sorted(Comparator.comparing(Command::getCommand))
                .forEach(command -> builder.append(command.getCommand())
                        .append(" - ")
                        .append(localizationService.getLocalizedMessage(chatId, ((HelpEntry)command).getDescriptionKey()))
                        .append("\n"));

        SendMessage message = SendMessage // Create a message object
                .builder()
                .chatId(chatId)
                .text(builder.toString())
                .build();
        applicationEventPublisher.publishEvent(new MessageEvent(this, message));
    }

    @Override
    public String getCommand() {
        return CommandName.HELP.getName();
    }

    @Override
    public String getDescriptionKey() {
        return "help.description";
    }
}
