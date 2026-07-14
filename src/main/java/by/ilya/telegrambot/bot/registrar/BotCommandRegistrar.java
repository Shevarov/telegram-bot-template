package by.ilya.telegrambot.bot.registrar;

import by.ilya.telegrambot.bot.command.HelpEntry;
import by.ilya.telegrambot.bot.command.registrar.CommandRegistry;
import by.ilya.telegrambot.bot.events.LocaleChangedEvent;
import by.ilya.telegrambot.bot.service.LocalizationService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.commands.DeleteMyCommands;
import org.telegram.telegrambots.meta.api.methods.commands.SetMyCommands;
import org.telegram.telegrambots.meta.api.objects.commands.BotCommand;
import org.telegram.telegrambots.meta.api.objects.commands.scope.BotCommandScope;
import org.telegram.telegrambots.meta.api.objects.commands.scope.BotCommandScopeAllPrivateChats;
import org.telegram.telegrambots.meta.api.objects.commands.scope.BotCommandScopeChat;

import java.util.List;
import java.util.Locale;

@Component
public class BotCommandRegistrar {
    private final CommandRegistry commandRegistry;
    private final LocalizationService localizationService;
    private final LocalizedBotSettingsRegistrar localizedBotSettingsRegistrar;
    private final BotCommandScope scope;
    private final RegistrarExecutor registrarExecutor;

    public BotCommandRegistrar(CommandRegistry commandRegistry, LocalizationService localizationService,
                               LocalizedBotSettingsRegistrar localizedBotSettingsRegistrar, RegistrarExecutor registrarExecutor) {
        this.commandRegistry = commandRegistry;
        this.localizationService = localizationService;
        this.localizedBotSettingsRegistrar = localizedBotSettingsRegistrar;
        this.registrarExecutor = registrarExecutor;
        this.scope = BotCommandScopeAllPrivateChats.builder().build();
    }

    @EventListener(ApplicationReadyEvent.class)
    private void registerCommands() {
        deleteAllCommands();

        localizedBotSettingsRegistrar.forEachLocale(this::registerCommandsByLocale);
    }

    private void deleteAllCommands() {
        DeleteMyCommands deleteMyCommands = DeleteMyCommands.builder()
                .scope(scope).build();
        registrarExecutor.execute(deleteMyCommands);
    }

    private void registerCommandsByLocale(Locale locale, String languageCode) {
        List<BotCommand> botCommands = getBotCommandByLocale(locale);

        if (!botCommands.isEmpty()) {
            SetMyCommands setMyCommands = SetMyCommands.builder()
                    .commands(botCommands)
                    .scope(scope)
                    .build();

            if (languageCode != null) {
                setMyCommands.setLanguageCode(languageCode);
            }
            registrarExecutor.execute(setMyCommands);
        }
    }

    @EventListener
    public void onLocaleChanged(LocaleChangedEvent event) {
        registerCommandsForChat(event.getChatId());
    }

    private void registerCommandsForChat(long chatId) {
        Locale locale = localizationService.getLocale(chatId);
        List<BotCommand> botCommands = getBotCommandByLocale(locale);

        if (!botCommands.isEmpty()) {
            SetMyCommands setMyCommands = SetMyCommands.builder()
                    .commands(botCommands)
                    .scope(BotCommandScopeChat.builder()
                            .chatId(String.valueOf(chatId))
                            .build())
                    .build();

            registrarExecutor.execute(setMyCommands);
        }
    }

    private List<BotCommand> getBotCommandByLocale(Locale locale) {
        return commandRegistry.getAllHelpEntries().stream()
                .map(command -> new BotCommand(
                        command.getCommand().substring(1),
                        localizationService.getLocalizedMessage(locale, ((HelpEntry) command).getDescriptionKey())))
                .toList();
    }
}
