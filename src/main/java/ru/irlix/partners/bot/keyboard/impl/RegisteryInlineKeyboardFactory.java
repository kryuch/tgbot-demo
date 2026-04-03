package ru.irlix.partners.bot.keyboard.impl;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import ru.irlix.partners.bot.keyboard.InlineKeyboardFactory;

import java.util.Collections;

import static ru.irlix.partners.bot.constants.Const.SKIP_REGISTER;

@Component

public class RegisteryInlineKeyboardFactory implements InlineKeyboardFactory<String> {
    @Override
    public InlineKeyboardMarkup createKeyboard(String data) {
        InlineKeyboardMarkup.InlineKeyboardMarkupBuilder inlineKeyboardMarkupBuilder = InlineKeyboardMarkup.builder();

        InlineKeyboardButton vacancyList = InlineKeyboardButton.builder()
                .text("пропустить регистрацию")
                .callbackData(SKIP_REGISTER)
                .build();
        inlineKeyboardMarkupBuilder
                .keyboardRow(Collections.singletonList(vacancyList));

        return inlineKeyboardMarkupBuilder.build();
    }
}
