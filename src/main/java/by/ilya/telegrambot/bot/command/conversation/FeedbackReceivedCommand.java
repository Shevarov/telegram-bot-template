package by.ilya.telegrambot.bot.command.conversation;

import by.ilya.telegrambot.bot.command.Command;
import by.ilya.telegrambot.bot.events.MessageEvent;
import by.ilya.telegrambot.bot.model.UserState;
import by.ilya.telegrambot.bot.repository.state.StateRepository;
import by.ilya.telegrambot.bot.service.LocalizationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
@AllArgsConstructor
@Slf4j
public class FeedbackReceivedCommand implements Command {

    private final ApplicationEventPublisher applicationEventPublisher;
    private final LocalizationService localizationService;
    private final StateRepository stateRepository;

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return false;
        }
        long chatId = update.getMessage().getChatId();
        boolean awaitingFeedback = stateRepository.getState(chatId)
                .filter(UserState.AWAITING_FEEDBACK::equals)
                .isPresent();
        boolean looksLikeCommand = update.getMessage().getText().startsWith("/");
        return awaitingFeedback && !looksLikeCommand;
    }

    @Override
    public void handle(Update update) {
        long chatId = update.getMessage().getChatId();
        String feedbackText = update.getMessage().getText();

        log.info("Feedback from chatId={}: {}", chatId, feedbackText);

        stateRepository.clear(chatId);

        String localizedMessage = localizationService.getLocalizedMessage(chatId, "feedback.thanks");
        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(localizedMessage)
                .build();

        applicationEventPublisher.publishEvent(new MessageEvent(this, message));
    }

}
