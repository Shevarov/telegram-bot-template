package by.ilya.telegrambot.bot.registrar;

import by.ilya.telegrambot.bot.service.LocalizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.function.BiConsumer;

@Component
@RequiredArgsConstructor
public class LocalizedBotSettingsRegistrar {
    private final LocalizationService localizationService;
    private static final Locale DEFAULT_LOCALE = Locale.ENGLISH;

    public void forEachLocale(BiConsumer<Locale, String> consumer) {

        consumer.accept(DEFAULT_LOCALE, null);

        localizationService.getSupportedLocales()
 //               .filter(locale -> !locale.equals(DEFAULT_LOCALE))
                .forEach(locale -> consumer.accept(locale, locale.getLanguage()));
    }
}
