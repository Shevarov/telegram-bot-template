package by.ilya.telegrambot.bot.settings.action.impl;

import by.ilya.telegrambot.bot.settings.action.SettingsAction;
import by.ilya.telegrambot.bot.service.KeyBoardService;
import by.ilya.telegrambot.bot.service.LocalizationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;

@Component
@AllArgsConstructor
public class LanguageSettingsAction implements SettingsAction {
    private final LocalizationService localizationService;
    private final KeyBoardService keyBoardService;

    @Override
    public String getKey() {
        return "language";
    }

    @Override
    public EditMessageText handle(long chatId, int messageId) {
        return EditMessageText.builder()
                .chatId(chatId)
                .messageId(messageId)
                .text(localizationService.getLocalizedMessage(chatId, "language.select"))
                .replyMarkup(keyBoardService.languageMenu(chatId))
                .build();
    }

    @Override
    public String getLabelKey() {
        return "settings.language";
    }

    @Override
    public int getMenuOrder() {
        return 1;
    }
}
