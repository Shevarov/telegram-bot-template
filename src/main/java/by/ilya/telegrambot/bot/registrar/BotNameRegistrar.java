package by.ilya.telegrambot.bot.registrar;

import by.ilya.telegrambot.bot.service.LocalizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.name.SetMyName;

import java.util.Locale;

@Profile("bot-name")
@Component
@RequiredArgsConstructor
public class BotNameRegistrar {
    private final LocalizationService localizationService;
    private final LocalizedBotSettingsRegistrar localizedBotSettingsRegistrar;
    private final RegistrarExecutor registrarExecutor;

    @EventListener(ApplicationReadyEvent.class)
    private void registerInfo() {
        localizedBotSettingsRegistrar.forEachLocale(this::registerNameByLocale);
    }

    private void registerNameByLocale(Locale locale, String languageCode) {
        SetMyName setMyName = SetMyName.builder()
                .name(localizationService.getLocalizedMessage(locale, "bot.name"))
                .build();

        if (languageCode != null) {
            setMyName.setLanguageCode(languageCode);
        }

        registrarExecutor.execute(setMyName);
    }
}
