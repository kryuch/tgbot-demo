package ru.irlix.partners.bot.actions;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import ru.irlix.partners.api.PathDto;
import ru.irlix.partners.bot.Answer;
import ru.irlix.partners.bot.AttachmentHandler;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.Command;
import ru.irlix.partners.bot.SendMessageBuilder;
import ru.irlix.partners.bot.keyboard.InlineKeyboardMaker;
import ru.irlix.partners.model.Response;
import ru.irlix.partners.model.User;
import ru.irlix.partners.model.Vacancy;
import ru.irlix.partners.service.FileService;
import ru.irlix.partners.service.ResponseService;
import ru.irlix.partners.service.UserService;
import ru.irlix.partners.service.VacancyService;

import static ru.irlix.partners.bot.constants.Const.ERROR_TEXT;
import static ru.irlix.partners.bot.constants.Const.SEND_DOCUMENT_CALLBACK_NAME;
import static ru.irlix.partners.bot.constants.Const.UPLOAD_TEXT;
import static ru.irlix.partners.bot.constants.Const.WAIT_CV_FILE;
import static ru.irlix.partners.bot.constants.Const.WAIT_SALARY_INPUT;

@Component
@RequiredArgsConstructor
public class SendDocumentAction implements Command {

    private final FileService fileService;
    private final UserService userService;
    private final VacancyService vacancyService;
    private final ResponseService responseService;
    private final InlineKeyboardMaker inlineKeyboardMaker;

    @Override
    public Class handler() {
        return AttachmentHandler.class;
    }

    @Override
    public Object getFindBy() {
        return SEND_DOCUMENT_CALLBACK_NAME;
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User userUpdate) {
        String result = WAIT_CV_FILE.equals(userUpdate.getState().getValue()) ? processCvFile(update, userUpdate) : ERROR_TEXT;
        InlineKeyboardMarkup keyboard = result.equals(UPLOAD_TEXT) ? inlineKeyboardMaker.getKeyboard(UPLOAD_TEXT) : null;

        return new SendMessageBuilder().chatId(userUpdate.getTelegramId())
                .message(result)
                .replyKeyboardMarkup(keyboard)
                .build();
    }

    private String processCvFile(ClassifiedUpdate update, User userUpdate) {
        User user = userService.get(userUpdate.getId());
        Vacancy vacancy = vacancyService.get(Long.parseLong(user.getState().getParam()));
        PathDto path = fileService.save(update.getUpdate().getMessage().getDocument(), userUpdate.getId().toString());

        Response response = new Response();
        response.setUser(user);
        response.setVacancy(vacancy);
        response.setCvUrl(path.docLink());
        response.setActual(true);
        responseService.save(response);

        userService.changeState(user, WAIT_SALARY_INPUT);

        return UPLOAD_TEXT;
    }
}