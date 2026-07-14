package by.ilya.telegrambot.bot.service;

import by.ilya.telegrambot.bot.command.MainMenuItem;
import by.ilya.telegrambot.bot.model.CallbackNamespace;
import by.ilya.telegrambot.bot.settings.action.SettingsAction;
import by.ilya.telegrambot.bot.dto.CallbackData;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.Comparator;
import java.util.List;

@Service
public class KeyBoardService {

    private final List<SettingsAction> settingsActions;
    private final List<MainMenuItem> mainMenuItems;
    private final LocalizationService localizationService;

    public KeyBoardService(@Lazy List<SettingsAction> settingsActions, @Lazy List<MainMenuItem> mainMenuItems, LocalizationService localizationService) {
        this.settingsActions = settingsActions;
        this.mainMenuItems = mainMenuItems;
        this.localizationService = localizationService;
    }

    public ReplyKeyboard mainMenu(Long chatId) {
        List<KeyboardRow> keyboardRows = mainMenuItems.stream()
                .sorted(Comparator.comparingInt(MainMenuItem::getMenuOrder))
                .map(item -> {
                    KeyboardRow row = new KeyboardRow();
                    row.add(localizationService.getLocalizedMessage(chatId, item.getLabelKey()));
                    return row;
                })
                .toList();

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup(keyboardRows);
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setOneTimeKeyboard(false);

        return replyKeyboardMarkup;
    }

    public InlineKeyboardMarkup settingsMenu(Long chatId) {
        List<InlineKeyboardRow> keyboardRows = settingsActions.stream()
                .filter(action -> action.getLabelKey() != null)
                .sorted(Comparator.comparingInt(SettingsAction::getMenuOrder))
                .map(action -> new InlineKeyboardRow(
                        InlineKeyboardButton.builder()
                                .text(localizationService.getLocalizedMessage(chatId, action.getLabelKey()))
                                .callbackData(new CallbackData(CallbackNamespace.SETTINGS.value(), action.getKey()).encode())
                                .build()
                ))
                .toList();

        return InlineKeyboardMarkup.builder().keyboard(keyboardRows).build();
    }

    public InlineKeyboardMarkup languageMenu(Long chatId) {
        List<InlineKeyboardRow> keyboardRows = localizationService.getSupportedLanguages().entrySet().stream()
                .map(entry -> new InlineKeyboardRow(
                        InlineKeyboardButton.builder()
                                .text(localizationService.getLocalizedMessage(
                                        chatId, "language." + entry.getValue().getLanguage()))
                                .callbackData(new CallbackData(CallbackNamespace.LANGUAGE.value(), entry.getKey()).encode())
                                .build()
                ))
                .toList();

        return InlineKeyboardMarkup.builder().keyboard(keyboardRows).build();
    }
}
