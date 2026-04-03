package ru.irlix.partners.bot.keyboard;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import ru.irlix.partners.bot.keyboard.impl.CVSendInlineKeyboardFactory;
import ru.irlix.partners.bot.keyboard.impl.EditUserInlineKeyboardFactory;
import ru.irlix.partners.bot.keyboard.impl.RegisteryInlineKeyboardFactory;
import ru.irlix.partners.bot.keyboard.impl.SubscribeInlineKeyboardFactory;
import ru.irlix.partners.bot.keyboard.impl.TechnologyInlineKeyboardFactory;
import ru.irlix.partners.bot.keyboard.impl.VacancyInlineKeyboardFactory;
import ru.irlix.partners.model.Subscription;
import ru.irlix.partners.model.Technology;
import ru.irlix.partners.model.User;
import ru.irlix.partners.model.Vacancy;

import java.util.List;

import static ru.irlix.partners.bot.constants.Const.SKIP_REGISTER;
import static ru.irlix.partners.bot.constants.Const.UPLOAD_TEXT;

@Component
@RequiredArgsConstructor
public class InlineKeyboardMaker {
    private final VacancyInlineKeyboardFactory vacancyInlineKeyboardFactory;
    private final CVSendInlineKeyboardFactory cvSendInlineKeyboardFactory;
    private final EditUserInlineKeyboardFactory userInlineKeyboardFactory;
    private final TechnologyInlineKeyboardFactory technologyInlineKeyboardFactory;
    private final RegisteryInlineKeyboardFactory registeryInlineKeyboardFactory;
    private final SubscribeInlineKeyboardFactory subscribeInlineKeyboardFactory;

    public InlineKeyboardMarkup getKeyboard(Object element) {
        if (element instanceof List<?> list) {
            if (!list.isEmpty() && list.get(0) instanceof Vacancy) {
                return vacancyInlineKeyboardFactory.createKeyboard((List<Vacancy>) element);
            } else if (!list.isEmpty() && list.get(0) instanceof Technology) {
                return technologyInlineKeyboardFactory.createKeyboard((List<Technology>) element);
            } else if (!list.isEmpty() && list.get(0) instanceof Subscription) {
                return subscribeInlineKeyboardFactory.createKeyboard((List<Subscription>) element);
            } else {
                throw new IllegalArgumentException("Список не является списком вакансий");
            }
        } else if (element instanceof Long) {
            return cvSendInlineKeyboardFactory.createKeyboard((Long) element);
        } else if (element instanceof User) {
            return userInlineKeyboardFactory.createKeyboard((User) element);

        } else if (element instanceof String) {
            if (element.equals(SKIP_REGISTER)) {
                return registeryInlineKeyboardFactory.createKeyboard((String) element);
            } else if (element.equals(UPLOAD_TEXT)) {
                return cvSendInlineKeyboardFactory.createKeyboard();
            } else {
                throw new IllegalArgumentException("Переданная строка не обработана как тип клавиатуры");
            }
        } else {
            throw new IllegalArgumentException("Такой тип кл-ы еще не поддерживается");
        }
    }
}
