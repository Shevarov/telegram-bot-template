package by.ilya.telegrambot.bot.repository.state;

import by.ilya.telegrambot.bot.model.UserState;

import java.util.Optional;

public interface StateRepository {
    Optional<UserState> getState(long chatId);

    void setState(long chatId, UserState state);

    void clear(long chatId);
}
