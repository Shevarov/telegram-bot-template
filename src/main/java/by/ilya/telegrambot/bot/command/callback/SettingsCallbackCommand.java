package by.ilya.telegrambot.bot.command.callback;

import by.ilya.telegrambot.bot.command.Command;
import by.ilya.telegrambot.bot.model.CallbackNamespace;
import by.ilya.telegrambot.bot.settings.action.SettingsAction;
import by.ilya.telegrambot.bot.settings.action.impl.RootSettingsAction;
import by.ilya.telegrambot.bot.dto.CallbackData;
import by.ilya.telegrambot.bot.events.MessageEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class SettingsCallbackCommand implements Command {
    private final ApplicationEventPublisher applicationEventPublisher;
    private final Map<String, SettingsAction> actionsByKey;
    private final SettingsAction fallbackAction;

    public SettingsCallbackCommand(ApplicationEventPublisher applicationEventPublisher,
                                   List<SettingsAction> actions,
                                   RootSettingsAction fallbackAction) {
        this.applicationEventPublisher = applicationEventPublisher;
        this.actionsByKey = actions.stream()
                .collect(Collectors.toMap(SettingsAction::getKey, Function.identity()));
        this.fallbackAction = fallbackAction;
    }

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasCallbackQuery()) {
            return false;
        }
        CallbackData callbackData = CallbackData.parse(update.getCallbackQuery().getData());
        return callbackData != null && CallbackNamespace.SETTINGS.value().equals(callbackData.namespace());
    }

    @Override
    public void handle(Update update) {
        long chatId = update.getCallbackQuery().getMessage().getChatId();
        int messageId = update.getCallbackQuery().getMessage().getMessageId();
        CallbackData callbackData = CallbackData.parse(update.getCallbackQuery().getData());

        SettingsAction action = actionsByKey.getOrDefault(callbackData.value(), fallbackAction);
        EditMessageText editMessage = action.handle(chatId, messageId);

        applicationEventPublisher.publishEvent(new MessageEvent(this, editMessage));
    }
}
