package by.ilya.telegrambot.bot.repository.user;

import by.ilya.telegrambot.bot.dto.UserSession;

import java.util.Optional;

public interface UserRepository {
    Optional<UserSession> findByChatId(long chatId);

    UserSession save(UserSession session);
}
