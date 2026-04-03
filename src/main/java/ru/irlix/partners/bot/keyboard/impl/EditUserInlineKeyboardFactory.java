package ru.irlix.partners.bot.keyboard.impl;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import ru.irlix.partners.bot.keyboard.InlineKeyboardFactory;
import ru.irlix.partners.model.User;
import ru.irlix.partners.util.FieldTranslator;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;

import static ru.irlix.partners.bot.constants.Const.REQUEST_UPDATE_FIELD_CALLBACK_OK;

@Component
public class EditUserInlineKeyboardFactory implements InlineKeyboardFactory<User> {
    private static final Map<String, String> fieldTranslations = FieldTranslator.translateFields(User.class);

    @Override
    public InlineKeyboardMarkup createKeyboard(User data) {
        InlineKeyboardMarkup.InlineKeyboardMarkupBuilder inlineKeyboardMarkupBuilder = InlineKeyboardMarkup.builder();

        for (Map.Entry<String, String> entry : fieldTranslations.entrySet()) {
            String fieldName = entry.getKey();
            String fieldTranslation = entry.getValue();
            if (fieldName.equals("comebackFlag")) {
                fieldTranslation = addEmojiCurrentStatus(data, fieldTranslation);
            } else {
                fieldTranslation = addOtherFieldValue(data, fieldName, fieldTranslation);
            }
            InlineKeyboardButton button = InlineKeyboardButton.builder()
                    .text(fieldTranslation)
                    .callbackData(REQUEST_UPDATE_FIELD_CALLBACK_OK + " " + fieldName)
                    .build();
            inlineKeyboardMarkupBuilder.keyboardRow(Collections.singletonList(button));
        }

        return inlineKeyboardMarkupBuilder.build();
    }

    private static String addOtherFieldValue(User data, String fieldName, String fieldTranslation) {
        try {
            Field field = User.class.getDeclaredField(fieldName);
            field.setAccessible(true);
            Object value = field.get(data);
            fieldTranslation += value != null ? " : " + value : "";
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
        return fieldTranslation;
    }

    private static String addEmojiCurrentStatus(User data, String fieldTranslation) {
        if (data.isComebackFlag()) {
            fieldTranslation += " ✅";
        } else {
            fieldTranslation += " ❌";
        }
        return fieldTranslation;
    }
}
