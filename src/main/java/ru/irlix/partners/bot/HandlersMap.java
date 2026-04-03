package ru.irlix.partners.bot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.irlix.partners.model.User;
import ru.irlix.partners.util.RegisterUtil;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Component
public class HandlersMap {
    private final HashMap<TelegramType, List<Handler>> hashMap = new HashMap<>();
    private final List<Handler> handlers;

    @Autowired
    RegisterUtil registerUtil;

    public HandlersMap(List<Handler> handlers) {
        this.handlers = handlers;
    }

    @PostConstruct
    private void init() {
        for (Handler handler : handlers) {
            if (!hashMap.containsKey(handler.getHandleType()))
                hashMap.put(handler.getHandleType(), new ArrayList<>());

            hashMap.get(handler.getHandleType()).add(handler);
        }

        hashMap.values().forEach(h -> h.sort((o1, o2) -> o2.priority() - o1.priority()));
    }

    public Answer execute(ClassifiedUpdate classifiedUpdate, User user) {
        if (!hashMap.containsKey(classifiedUpdate.getTelegramType())) {
            return new Answer();
        }
        for (Handler handler : hashMap.get(classifiedUpdate.getTelegramType())) {
            if (handler.condition(user, classifiedUpdate)) {
                if (((AbstractHandler) handler)
                        .allCommands.get(classifiedUpdate.getCommandName()) instanceof AfterRegistrable &&
                        registerUtil.checkRegisterStatus(user)) {
                    return registerUtil.getDefaultAnswer(classifiedUpdate);
                } else {
                    return handler.getAnswer(user, classifiedUpdate);
                }
            }
        }
        return null;
    }
}