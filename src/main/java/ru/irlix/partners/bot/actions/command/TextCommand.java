package ru.irlix.partners.bot.actions.command;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.Command;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.bot.TextHandler;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.CvService;
import ru.irlix.partners.service.RegisterService;
import ru.irlix.partners.service.UpdateFeedbackService;
import ru.irlix.partners.service.UpdateService;

import static ru.irlix.partners.bot.constants.Const.TEXT_COMMAND_NAME;

@Component
@RequiredArgsConstructor
public class TextCommand implements Command {

    private final RegisterService registerService;
    private final UpdateService updateService;
    private final UpdateFeedbackService feedbackService;
    private final CvService cvService;

    @Override
    public Class handler() {
        return TextHandler.class;
    }

    @Override
    public Object getFindBy() {
        return TEXT_COMMAND_NAME;
    }

    @Override
    @SneakyThrows
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        if (registerService.checkUserRegister(user)) {//todo если пользователь зарегистрирован то обрабатываем текстовые сообщения
            if (updateService.checkUpdate(user)) {
                return updateService.updateUser(update, user);
            }
            if (feedbackService.checkFeedback(user)) {
                return feedbackService.createFeedBack(update, user);
            }
            if (cvService.checkWaitCvSalaryInput(user)) {
                return cvService.addInputSalary(update, user);
            }
            return defaultMessage(update, user);
        } else {//todo если нет то заканчиваем регистрацию
            return registerService.continueRegister(update, user);
        }
    }

    /**
     * @param update данные получаемые из тг
     * @param user   пользователь из нашей бд
     * @return объект типа Answer, представляющий собой сообщение приветствия от бота
     * @apiNote стандартный ответ, если зарегистрированный пользователь вводит простые текстовые сообщения без надобности
     */
    @SneakyThrows
    private static Answer defaultMessage(ClassifiedUpdate update, User user) {
        StringBuilder str = new StringBuilder("Привет, ");
        if (user.getFirstname() != null) {
            str.append(user.getFirstname());
        }
        if (user.getLastname() != null) {
            str.append(" ").append(user.getLastname());
        }
        str.append("! \nВыбери необходимое действие из меню");

        return new SendMessageBuilder().chatId(update.getUserId()).message(str.toString()).build();
    }


}
