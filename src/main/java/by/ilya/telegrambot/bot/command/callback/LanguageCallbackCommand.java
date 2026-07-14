package by.ilya.telegrambot.bot.command.callback;

import by.ilya.telegrambot.bot.command.Command;
import by.ilya.telegrambot.bot.dto.CallbackData;
import by.ilya.telegrambot.bot.events.LocaleChangedEvent;
import by.ilya.telegrambot.bot.events.MessageEvent;
import by.ilya.telegrambot.bot.model.CallbackNamespace;
import by.ilya.telegrambot.bot.service.KeyBoardService;
import by.ilya.telegrambot.bot.service.LocalizationService;
import by.ilya.telegrambot.bot.service.UserSessionService;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Locale;

@Component
@AllArgsConstructor
public class LanguageCallbackCommand implements Command {
    private final UserSessionService userSessionService;
    private final KeyBoardService keyBoardService;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final LocalizationService localizationService;

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasCallbackQuery()) {
            return false;
        }
        CallbackData callbackData = CallbackData.parse(update.getCallbackQuery().getData());
        return callbackData != null && CallbackNamespace.LANGUAGE.value().equals(callbackData.namespace());
    }

    @Override
    public void handle(Update update) {
        Long chatId = update.getCallbackQuery().getMessage().getChatId();
        CallbackData callbackData = CallbackData.parse(update.getCallbackQuery().getData());
        Locale locale = localizationService.getLocaleByCallback(callbackData.value());

        userSessionService.setLocale(chatId, locale);
        applicationEventPublisher.publishEvent(new LocaleChangedEvent(this, chatId));
        String localizedMessage = localizationService.getLocalizedMessage(chatId, "language.switched");

        EditMessageText editMessageText = EditMessageText.builder()
                .chatId(chatId)
                .messageId(update.getCallbackQuery().getMessage().getMessageId())
                .text(localizedMessage)
                .build();

        SendMessage message = SendMessage
                .builder()
                .chatId(chatId)
                .text(localizationService.getLocalizedMessage(chatId, "menu.welcome"))
                .replyMarkup(keyBoardService.mainMenu(chatId))
                .build();
        applicationEventPublisher.publishEvent(new MessageEvent(this, editMessageText));
        applicationEventPublisher.publishEvent(new MessageEvent(this, message));
    }
}
