package ru.irlix.partners.bot;

import org.springframework.stereotype.Component;
import ru.irlix.partners.model.User;

import java.util.HashMap;

@Component
public class AttachmentHandler extends AbstractHandler {

    private final HashMap<Object, Command> hashMap = new HashMap<>();

    @Override
    protected HashMap<Object, Command> createMap() {
        return hashMap;
    }

    @Override
    public TelegramType getHandleType() {
        return TelegramType.Attachment;
    }

    @Override
    public int priority() {
        return 3;
    }

    @Override
    public boolean condition(User user, ClassifiedUpdate update) {
        return hashMap.containsKey(update.getCommandName())
                && update.getUpdate().getMessage() != null
                && update.getUpdate().getMessage().hasDocument();
    }

    @Override
    public Answer getAnswer(User user, ClassifiedUpdate update) {
        return hashMap.get(update.getCommandName()).getAnswer(update, user);
    }
}