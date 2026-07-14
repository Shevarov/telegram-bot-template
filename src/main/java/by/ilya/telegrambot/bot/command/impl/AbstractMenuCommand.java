package by.ilya.telegrambot.bot.command.impl;

import by.ilya.telegrambot.bot.command.Command;
import by.ilya.telegrambot.bot.command.MainMenuItem;
import by.ilya.telegrambot.bot.service.LocalizationService;
import org.telegram.telegrambots.meta.api.objects.Update;

public abstract class AbstractMenuCommand implements Command, MainMenuItem {
    protected final LocalizationService localizationService;

    protected AbstractMenuCommand(LocalizationService localizationService) {
        this.localizationService = localizationService;
    }

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return false;
        }
        String message = update.getMessage().getText();

        if (message.equals(getCommand())) {
            return true;
        }
        long chatId = update.getMessage().getChatId();
        String buttonLabel = localizationService.getLocalizedMessage(chatId, getLabelKey());
        return message.equals(buttonLabel);
    }
}
