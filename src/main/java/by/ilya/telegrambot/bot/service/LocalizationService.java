package by.ilya.telegrambot.bot.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Locale;
import java.util.Map;

@Service
@AllArgsConstructor
public class LocalizationService {
    private final UserSessionService userSessionService;
    private final MessageSource messageSource;
    @Getter
    private final Map<String, Locale> supportedLanguages;

    public String getLocalizedMessage(Long chatId, String key, Object... args) {
        Locale locale = userSessionService.getLocale(chatId);
        return messageSource.getMessage(key, args, locale);
    }

    public String getLocalizedMessage(Locale locale, String key, Object... args) {
        return messageSource.getMessage(key, args, locale);
    }

    public Locale getLocaleByCallback(String callbackData) {
        return supportedLanguages.get(callbackData);
    }

    public Collection<Locale> getSupportedLocales() {
        return supportedLanguages.values();
    }

    public Locale getLocale(Long chatId) {
        return userSessionService.getLocale(chatId);
    }

    public void setLocale(Long chatId, Locale locale) {
        userSessionService.setLocale(chatId, locale);
    }

}
