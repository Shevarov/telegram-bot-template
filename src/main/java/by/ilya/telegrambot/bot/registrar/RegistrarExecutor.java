package by.ilya.telegrambot.bot.registrar;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.botapimethods.BotApiMethod;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.io.Serializable;

@Component
@RequiredArgsConstructor
@Slf4j
public class RegistrarExecutor {
    private final TelegramClient telegramClient;

    public void execute(BotApiMethod<? extends Serializable> method) {
        try {
            telegramClient.execute(method);
            log.info("Execute {}", method.getClass().getSimpleName());
        } catch (Exception e) {
            log.error("Failed to execute method {}", method.getClass().getName(), e);
        }
    }
}
