package ru.irlix.partners.bot.keyboard;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import ru.irlix.partners.bot.constants.Buttons;

@Component
public class BottomKeyboardMaker {

    public ReplyKeyboardMarkup getMainMenuKeyboard() {
        KeyboardRow firstRow = new KeyboardRow();
        firstRow.add(new KeyboardButton(Buttons.START));

        return ReplyKeyboardMarkup.builder()
                .keyboardRow(firstRow)
                .resizeKeyboard(true)
                .selective(true)
                .oneTimeKeyboard(false)
                .build();
    }

    public ReplyKeyboardMarkup yesNoKeyboard() {
        KeyboardRow row = new KeyboardRow();
        row.add(new KeyboardButton(Buttons.YES_BUTTON));
        row.add(new KeyboardButton(Buttons.NO_BUTTON));

        return ReplyKeyboardMarkup.builder()
                .keyboardRow(row)
                .resizeKeyboard(true)
                .selective(true)
                .oneTimeKeyboard(true)
                .build();
    }
}
