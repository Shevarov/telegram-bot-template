package by.ilya.telegrambot.bot.events;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class LocaleChangedEvent extends ApplicationEvent {
    private final long chatId;

    public LocaleChangedEvent(Object source, long chatId) {
        super(source);
        this.chatId = chatId;
    }
}
