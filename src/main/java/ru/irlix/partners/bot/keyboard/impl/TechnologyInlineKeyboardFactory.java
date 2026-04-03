package ru.irlix.partners.bot.keyboard.impl;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import ru.irlix.partners.bot.keyboard.InlineKeyboardFactory;
import ru.irlix.partners.model.Technology;

import java.util.Collections;
import java.util.List;

import static ru.irlix.partners.bot.constants.Const.REQUEST_TECHNOLOGY_FIELD_CALLBACK_OK;

@Component
public class TechnologyInlineKeyboardFactory implements InlineKeyboardFactory<List<Technology>> {

    @Override
    public InlineKeyboardMarkup createKeyboard(List<Technology> data) {
        InlineKeyboardMarkup.InlineKeyboardMarkupBuilder inlineKeyboardMarkupBuilder = InlineKeyboardMarkup.builder();
        for (Technology technology : data) {
            InlineKeyboardButton vacancyList = InlineKeyboardButton.builder()
                    .text(technology.getName())
                    .callbackData(REQUEST_TECHNOLOGY_FIELD_CALLBACK_OK + " " + technology.getId())
                    .build();
            inlineKeyboardMarkupBuilder
                    .keyboardRow(Collections.singletonList(vacancyList));
        }
        return inlineKeyboardMarkupBuilder.build();
    }
}
