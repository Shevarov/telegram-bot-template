package by.ilya.telegrambot.bot.events;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import org.telegram.telegrambots.meta.api.methods.botapimethods.BotApiMethod;

import java.io.Serializable;

@Getter
public class MessageEvent extends ApplicationEvent {

    private final BotApiMethod<? extends Serializable> botApiMethod;

    public MessageEvent(Object source, BotApiMethod<? extends Serializable> botApiMethod) {
        super(source);
        this.botApiMethod = botApiMethod;
    }

}
