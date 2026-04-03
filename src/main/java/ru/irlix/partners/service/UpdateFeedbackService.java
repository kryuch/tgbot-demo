package ru.irlix.partners.service;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.model.BaseModel;
import ru.irlix.partners.model.Feedback;
import ru.irlix.partners.model.User;

import static ru.irlix.partners.bot.constants.Const.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class UpdateFeedbackService {

    private final FeedbackService feedbackService;
    private final UserService userService;

    public boolean checkFeedback(User user) {
        return user.getState() != null && user.getState().getValue() != null &&
                user.getState().getValue().contains(WAIT_FEEDBACK);
    }

    @SneakyThrows
    public Answer createFeedBack(ClassifiedUpdate update, User user) {
        userService.changeState(user, FEEDBACK_SUCCESS);
        feedbackService.add(new Feedback(update.getUserId(), user, update.getUpdate().getMessage().getText()));// здесь сохраняется фидбэк который пользак вводит в телеге
        return new SendMessageBuilder().chatId(update.getUserId()).message(
                        "Спасибо за ваш отзыв!")
                .build();
    }
}
