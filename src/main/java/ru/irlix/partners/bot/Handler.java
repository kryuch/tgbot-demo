package ru.irlix.partners.bot;

import ru.irlix.partners.model.User;

public interface Handler {

    TelegramType getHandleType();

    int priority();

    boolean condition(User user, ClassifiedUpdate update);

    Answer getAnswer(User user, ClassifiedUpdate update);
}