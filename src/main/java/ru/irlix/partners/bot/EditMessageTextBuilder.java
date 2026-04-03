package ru.irlix.partners.bot;

import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public class EditMessageTextBuilder {

    private final EditMessageText editMessageText;

    public EditMessageTextBuilder() {
        this.editMessageText = new EditMessageText();
    }

    public EditMessageTextBuilder chatId(Long chatId) {
        this.editMessageText.setChatId(chatId);
        return this;
    }

    public EditMessageTextBuilder message(String message) {
        this.editMessageText.setText(message);
        return this;
    }

    public EditMessageTextBuilder messageId(Integer messageId) {
        this.editMessageText.setMessageId(messageId);
        return this;
    }

    public EditMessageTextBuilder editKeyboardMarkup(InlineKeyboardMarkup keyboardMarkup) {
        this.editMessageText.setReplyMarkup(keyboardMarkup);
        return this;
    }

    public Answer build() throws Exception {
        if (editMessageText.getChatId() == null)
            throw new Exception("Id must be not null");

        Answer answer = new Answer();
        answer.setBotApiMethod(editMessageText);

        return answer;
    }
}