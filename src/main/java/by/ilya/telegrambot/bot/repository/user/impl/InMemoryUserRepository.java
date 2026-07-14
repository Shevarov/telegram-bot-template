package by.ilya.telegrambot.bot.repository.user.impl;

import by.ilya.telegrambot.bot.dto.UserSession;
import by.ilya.telegrambot.bot.repository.user.UserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Primary
public class InMemoryUserRepository implements UserRepository {

    private final Map<Long, UserSession> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<UserSession> findByChatId(long chatId) {
        return Optional.ofNullable(storage.get(chatId));
    }

    @Override
    public UserSession save(UserSession session) {
        storage.put(session.chatId(), session);
        return session;
    }
}
