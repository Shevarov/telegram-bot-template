package by.ilya.telegrambot.bot.command.impl;

import by.ilya.telegrambot.bot.command.Command;
import by.ilya.telegrambot.bot.command.HelpEntry;
import by.ilya.telegrambot.bot.events.MessageEvent;
import by.ilya.telegrambot.bot.model.CommandName;
import by.ilya.telegrambot.bot.service.FeedbackPromptService;
import by.ilya.telegrambot.bot.service.LocalizationService;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
@AllArgsConstructor
public class FeedbackCommand implements Command, HelpEntry {

    private final ApplicationEventPublisher applicationEventPublisher;
    private final LocalizationService localizationService;
    private final FeedbackPromptService feedbackPromptService;

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return false;
        }

        String message = update.getMessage().getText();
        String localizedMessage = localizationService.getLocalizedMessage(update.getMessage().getChatId(), "feedback.title");
        return message.equals(localizedMessage) || message.equals(getCommand());
    }

    @Override
    public void handle(Update update) {
        long chatId = update.getMessage().getChatId();
        String prompt = feedbackPromptService.start(chatId);

        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(prompt)
                .build();

        applicationEventPublisher.publishEvent(new MessageEvent(this, message));
    }

    @Override
    public String getCommand() {
        return CommandName.FEEDBACK.getName();
    }

    @Override
    public String getDescriptionKey() {
        return "feedback.description";
    }
}
