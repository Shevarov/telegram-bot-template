package by.ilya.telegrambot.bot.model;

import lombok.Getter;

@Getter
public enum CommandName {
    ABOUT("/about"),
    CANCEL("/cancel"),
    FEEDBACK("/feedback"),
    HELP("/help"),
    LANGUAGE("/language"),
    SETTINGS("/settings"),
    START("/start");

    private final String name;

    CommandName(String name) {
        this.name = name;
    }

}
