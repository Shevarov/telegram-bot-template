package by.ilya.telegrambot.bot.settings.action.impl;

import by.ilya.telegrambot.bot.settings.action.SettingsAction;
import by.ilya.telegrambot.bot.service.FeedbackPromptService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;

@Component
@AllArgsConstructor
public class FeedbackSettingsAction implements SettingsAction {
    private final FeedbackPromptService feedbackPromptService;

    @Override
    public String getKey() {
        return "feedback";
    }

    @Override
    public EditMessageText handle(long chatId, int messageId) {
        String prompt = feedbackPromptService.start(chatId);

        return EditMessageText.builder()
                .chatId(chatId)
                .messageId(messageId)
                .text(prompt)
                .build();
    }

    @Override
    public String getLabelKey() {
        return "settings.feedback";
    }

    @Override
    public int getMenuOrder() {
        return 5;
    }
}
