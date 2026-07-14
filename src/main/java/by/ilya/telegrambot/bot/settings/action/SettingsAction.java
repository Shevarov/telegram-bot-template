package by.ilya.telegrambot.bot.settings.action;

import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;

public interface SettingsAction {
    String getKey();

    EditMessageText handle(long chatId, int messageId);

    default String getLabelKey() {
        return null;
    }

    default int getMenuOrder() {
        return 0;
    }
}
