package by.ilya.telegrambot.bot.command.impl;

import by.ilya.telegrambot.bot.command.HelpEntry;
import by.ilya.telegrambot.bot.events.MessageEvent;
import by.ilya.telegrambot.bot.model.CommandName;
import by.ilya.telegrambot.bot.service.LocalizationService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class AboutCommand extends AbstractMenuCommand implements HelpEntry {
    private final ApplicationEventPublisher applicationEventPublisher;

    public AboutCommand(LocalizationService localizationService, ApplicationEventPublisher applicationEventPublisher) {
        super(localizationService);
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public void handle(Update update) {
        long chatId = update.getMessage().getChatId();
        String localizedMessage = localizationService.getLocalizedMessage(chatId, "system.about");

        SendMessage message = SendMessage
                .builder()
                .chatId(chatId)
                .text(localizedMessage)
                .build();
        applicationEventPublisher.publishEvent(new MessageEvent(this, message));
    }

    @Override
    public String getCommand() {
        return CommandName.ABOUT.getName();
    }

    @Override
    public String getDescriptionKey() {
        return "about.description";
    }

    @Override
    public String getLabelKey() {
        return "menu.about";
    }

    @Override
    public int getMenuOrder() {
        return 1;
    }
}
