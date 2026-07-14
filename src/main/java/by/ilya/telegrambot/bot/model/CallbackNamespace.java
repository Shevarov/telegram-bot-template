package by.ilya.telegrambot.bot.model;

public enum CallbackNamespace {
    LANGUAGE,
    SETTINGS;

    public String value() {
        return name().toLowerCase();
    }
}
