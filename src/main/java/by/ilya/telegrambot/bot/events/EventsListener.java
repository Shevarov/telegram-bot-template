package by.ilya.telegrambot.bot.events;

import lombok.AllArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Component
@AllArgsConstructor
public class EventsListener {

    private final TelegramClient telegramClient;

    @EventListener
    public void on(MessageEvent event) throws TelegramApiException {
        telegramClient.execute(event.getBotApiMethod());
    }
}
