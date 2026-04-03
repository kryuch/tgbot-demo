package ru.irlix.partners.bot.keyboard;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public interface InlineKeyboardFactory<T> {
    InlineKeyboardMarkup createKeyboard(T data);
}