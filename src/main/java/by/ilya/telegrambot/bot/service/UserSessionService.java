package by.ilya.telegrambot.bot.service;

import by.ilya.telegrambot.bot.dto.UserSession;
import by.ilya.telegrambot.bot.repository.user.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserSessionService {

    private final UserRepository userRepository;
    private final static Locale DEFAULT_LOCALE = Locale.forLanguageTag("ru");

    private UserSession getOrCreateUserSession(Long chatId) {
        Optional<UserSession> userSession = userRepository.findByChatId(chatId);
        return userSession.orElseGet(() -> {
                    UserSession newSession = new UserSession(chatId, DEFAULT_LOCALE);
                    return userRepository.save(newSession);
                });
    }

    public Locale getLocale(Long chatId) {
        return getOrCreateUserSession(chatId).locale();
    }

    public void setLocale(Long chatId, Locale locale) {
        userRepository.save(new UserSession(chatId, locale));
    }
}
