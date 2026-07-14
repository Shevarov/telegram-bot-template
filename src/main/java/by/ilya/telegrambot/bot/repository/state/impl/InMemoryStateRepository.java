package by.ilya.telegrambot.bot.repository.state.impl;

import by.ilya.telegrambot.bot.model.UserState;
import by.ilya.telegrambot.bot.repository.state.StateRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryStateRepository implements StateRepository {

    private final Map<Long, UserState> states = new ConcurrentHashMap<>();

    @Override
    public Optional<UserState> getState(long chatId) {
        return Optional.ofNullable(states.get(chatId));
    }

    @Override
    public void setState(long chatId, UserState state) {
        states.put(chatId, state);
    }

    @Override
    public void clear(long chatId) {
        states.remove(chatId);
    }
}
