package by.ilya.telegrambot.bot.command.impl;

import by.ilya.telegrambot.bot.command.Command;
import by.ilya.telegrambot.bot.events.MessageEvent;
import by.ilya.telegrambot.bot.service.KeyBoardService;
import by.ilya.telegrambot.bot.service.LocalizationService;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
@Order
@AllArgsConstructor
public class UnknowCommand implements Command {

    private final ApplicationEventPublisher applicationEventPublisher;
    private final LocalizationService localizationService;
    private final KeyBoardService keyBoardService;

    @Override
    public boolean canHandle(Update update) {
        return update.hasMessage() && update.getMessage().hasText();
    }

    @Override
    public void handle(Update update) {
        long chatId = update.getMessage().getChatId();
        String localizedMessage = localizationService.getLocalizedMessage(chatId, "system.unknownCommand");

        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(localizedMessage)
                .replyMarkup(keyBoardService.mainMenu(chatId))
                .build();
        applicationEventPublisher.publishEvent(new MessageEvent(this, message));
    }

}
