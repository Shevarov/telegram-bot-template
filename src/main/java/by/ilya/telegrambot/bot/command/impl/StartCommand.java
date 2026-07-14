package by.ilya.telegrambot.bot.command.impl;

import by.ilya.telegrambot.bot.command.Command;
import by.ilya.telegrambot.bot.command.HelpEntry;
import by.ilya.telegrambot.bot.events.MessageEvent;
import by.ilya.telegrambot.bot.model.CommandName;
import by.ilya.telegrambot.bot.service.KeyBoardService;
import by.ilya.telegrambot.bot.service.LocalizationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
@AllArgsConstructor
@Slf4j
public class StartCommand implements Command, HelpEntry {

    private final ApplicationEventPublisher applicationEventPublisher;
    private final LocalizationService localizationService;
    private final KeyBoardService keyBoardService;

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return false;
        }

        String message = update.getMessage().getText();
        String localizedMessage = getCommand();
        return message.equals(localizedMessage) || message.equals(getCommand());
    }

    @Override
    public void handle(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            long chatId = update.getMessage().getChatId();

            log.info("New user = {} start using bot", update.getMessage().getFrom().getFirstName());

            String localizedMessage = localizationService.getLocalizedMessage(chatId, "menu.welcome");

            SendMessage message = SendMessage
                    .builder()
                    .chatId(chatId)
                    .text(localizedMessage)
                    .replyMarkup(keyBoardService.mainMenu(chatId))
                    .build();
            applicationEventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }

    @Override
    public String getCommand() {
        return CommandName.START.getName();
    }

    @Override
    public String getDescriptionKey() {
        return "start.description";
    }
}
