package by.ilya.telegrambot.bot.registrar;

import by.ilya.telegrambot.bot.service.LocalizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.description.SetMyDescription;
import org.telegram.telegrambots.meta.api.methods.description.SetMyShortDescription;

import java.util.Locale;

@Component
@RequiredArgsConstructor
public class BotDescriptionRegistrar {
    private final LocalizationService localizationService;
    private final LocalizedBotSettingsRegistrar localizedBotSettingsRegistrar;
    private final RegistrarExecutor registrarExecutor;

    @EventListener(ApplicationReadyEvent.class)
    private void registerDescriptions() {
        localizedBotSettingsRegistrar.forEachLocale(this::registerDescriptionsByLocale);
    }

    private void registerDescriptionsByLocale(Locale locale, String languageCode) {
        SetMyShortDescription setMyShortDescription = SetMyShortDescription.builder()
                .shortDescription(localizationService.getLocalizedMessage(locale, "bot.shortDescription"))
                .build();

        SetMyDescription setMyDescription = SetMyDescription.builder()
                .description(localizationService.getLocalizedMessage(locale, "bot.description"))
                .build();

        if (languageCode != null) {
            setMyShortDescription.setLanguageCode(languageCode);
            setMyDescription.setLanguageCode(languageCode);
        }

        registrarExecutor.execute(setMyShortDescription);
        registrarExecutor.execute(setMyDescription);
    }
}
