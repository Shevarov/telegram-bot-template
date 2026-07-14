package by.ilya.telegrambot.bot.service;

import by.ilya.telegrambot.bot.model.UserState;
import by.ilya.telegrambot.bot.repository.state.StateRepository;
import org.springframework.stereotype.Component;

@Component
public class FeedbackPromptService {

    private final StateRepository stateRepository;
    private final LocalizationService localizationService;

    public FeedbackPromptService(StateRepository stateRepository,
                                 LocalizationService localizationService) {
        this.stateRepository = stateRepository;
        this.localizationService = localizationService;
    }

    public String start(long chatId) {
        stateRepository.setState(chatId, UserState.AWAITING_FEEDBACK);
        return localizationService.getLocalizedMessage(chatId, "feedback.prompt");
    }
}
