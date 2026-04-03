package ru.irlix.partners.bot.keyboard.impl;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import ru.irlix.partners.bot.keyboard.InlineKeyboardFactory;
import ru.irlix.partners.model.Subscription;

import java.util.Collections;
import java.util.List;

import static ru.irlix.partners.bot.constants.Const.SAVE_SUBSCRIBE_SUCCESS;

@Component
public class SubscribeInlineKeyboardFactory implements InlineKeyboardFactory<List<Subscription>> {

    @Override
    public InlineKeyboardMarkup createKeyboard(List<Subscription> data) {

        InlineKeyboardMarkup.InlineKeyboardMarkupBuilder inlineKeyboardMarkupBuilder = InlineKeyboardMarkup.builder();

        for (Subscription subscription : data) {

            InlineKeyboardButton technologyList = InlineKeyboardButton.builder()
                    .text(subscription.getTechnology().getName() + (subscription.getActual() ? " ✅" : " "))
                    .callbackData(SAVE_SUBSCRIBE_SUCCESS + " " + subscription.getTechnology().getId() + " " + subscription.getActual())
                    .build();
            inlineKeyboardMarkupBuilder
                    .keyboardRow(Collections.singletonList(technologyList));
        }
        return inlineKeyboardMarkupBuilder.build();
    }
}

