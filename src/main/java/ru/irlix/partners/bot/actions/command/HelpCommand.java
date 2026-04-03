package ru.irlix.partners.bot.actions.command;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.*;
import ru.irlix.partners.model.User;

@Component
@RequiredArgsConstructor
public class HelpCommand implements Command {

    public static final String HELP_MESSAGE = String.format("Доступные команды:\n"

                    + "%s - начать работу со мной\n",
            "/start");

    @Override
    public Class handler() {
        return CommandHandler.class;
    }

    @Override
    public Object getFindBy() {
        return "/help";
    }

    @SneakyThrows
    @Override
    public Answer getAnswer(ClassifiedUpdate update, User user) {
        return new SendMessageBuilder().chatId(update.getUserId()).message(HELP_MESSAGE).build();
    }
}