package ru.irlix.partners.bot;

import ru.irlix.partners.model.User;

public interface Command {

    Class handler();

    Object getFindBy();

    Answer getAnswer(ClassifiedUpdate update, User user);
}