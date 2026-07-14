package by.ilya.telegrambot.bot.command.impl;

import by.ilya.telegrambot.bot.command.HelpEntry;
import by.ilya.telegrambot.bot.events.MessageEvent;
import by.ilya.telegrambot.bot.model.CommandName;
import by.ilya.telegrambot.bot.service.KeyBoardService;
import by.ilya.telegrambot.bot.service.LocalizationService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class SettingsCommand extends AbstractMenuCommand implements HelpEntry {
    private final ApplicationEventPublisher applicationEventPublisher;
    private final KeyBoardService keyBoardService;

    public SettingsCommand(LocalizationService localizationService,
                           ApplicationEventPublisher applicationEventPublisher,
                           KeyBoardService keyBoardService) {
        super(localizationService);
        this.applicationEventPublisher = applicationEventPublisher;
        this.keyBoardService = keyBoardService;
    }

    @Override
    public void handle(Update update) {
        long chatId = update.getMessage().getChatId();

        String localizedMessage = localizationService.getLocalizedMessage(chatId, "settings.title");

        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(localizedMessage)
                .replyMarkup(keyBoardService.settingsMenu(chatId))
                .build();

        applicationEventPublisher.publishEvent(new MessageEvent(this, message));
    }

    @Override
    public String getCommand() {
        return CommandName.SETTINGS.getName();
    }

    @Override
    public String getDescriptionKey() {
        return "settings.description";
    }

    @Override
    public String getLabelKey() {
        return "menu.settings";
    }

    @Override
    public int getMenuOrder() {
        return 5;
    }
}
