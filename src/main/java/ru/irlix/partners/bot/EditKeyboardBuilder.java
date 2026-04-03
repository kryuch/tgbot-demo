package ru.irlix.partners.bot;

import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public class EditKeyboardBuilder {
    EditMessageReplyMarkup editMessageReplyMarkup;

    public EditKeyboardBuilder() {
        this.editMessageReplyMarkup = new EditMessageReplyMarkup();
    }

    public EditKeyboardBuilder chatId(Long chatId) {
        this.editMessageReplyMarkup.setChatId(chatId);
        return this;
    }

    public EditKeyboardBuilder messageId(Integer messageId) {
        this.editMessageReplyMarkup.setMessageId(messageId);
        return this;
    }

    public EditKeyboardBuilder editKeyboardMarkup(InlineKeyboardMarkup keyboardMarkup) {
        this.editMessageReplyMarkup.setReplyMarkup(keyboardMarkup);
        return this;
    }

    public Answer build() throws Exception {
        if (editMessageReplyMarkup.getChatId() == null)
            throw new Exception("Id must be not null");

        Answer answer = new Answer();
        answer.setBotApiMethod(editMessageReplyMarkup);

        return answer;
    }
}
