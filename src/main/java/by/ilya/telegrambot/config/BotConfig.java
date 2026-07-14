package by.ilya.telegrambot.config;

import by.ilya.telegrambot.bot.TelegramBot;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Configuration
public class BotConfig {

    @Bean
    public TelegramClient telegramClient(TelegramBot telegramBot) {
        return new OkHttpTelegramClient(telegramBot.getBotToken());
    }
}
