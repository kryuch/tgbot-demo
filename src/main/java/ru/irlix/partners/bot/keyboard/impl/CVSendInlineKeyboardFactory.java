package ru.irlix.partners.bot.keyboard.impl;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import ru.irlix.partners.bot.keyboard.InlineKeyboardFactory;

import java.util.Collections;

import static ru.irlix.partners.bot.constants.Buttons.SEND_CV_BUTTON;
import static ru.irlix.partners.bot.constants.Const.REQUEST_CV_CALLBACK_NAME;
import static ru.irlix.partners.bot.constants.Const.SKIP_SALARY_INPUT;

@Component
public class CVSendInlineKeyboardFactory implements InlineKeyboardFactory<Long> {

    @Override
    public InlineKeyboardMarkup createKeyboard(Long vacancyId) {
        InlineKeyboardMarkup.InlineKeyboardMarkupBuilder inlineKeyboardMarkupBuilder = InlineKeyboardMarkup.builder();

        InlineKeyboardButton cvInlineButton = InlineKeyboardButton.builder()
                .text(SEND_CV_BUTTON)
                .callbackData(REQUEST_CV_CALLBACK_NAME + " " + vacancyId.toString())
                .build();
        inlineKeyboardMarkupBuilder
                .keyboardRow(Collections.singletonList(cvInlineButton));

        return inlineKeyboardMarkupBuilder.build();
    }

    public InlineKeyboardMarkup createKeyboard() {
        InlineKeyboardMarkup.InlineKeyboardMarkupBuilder inlineKeyboardMarkupBuilder = InlineKeyboardMarkup.builder();

        InlineKeyboardButton cvInlineButton = InlineKeyboardButton.builder()
                .text("пропустить заполнение ставки")
                .callbackData(SKIP_SALARY_INPUT)
                .build();
        inlineKeyboardMarkupBuilder
                .keyboardRow(Collections.singletonList(cvInlineButton));

        return inlineKeyboardMarkupBuilder.build();
    }
}
