package ru.irlix.partners.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.keycloak.common.util.CollectionUtil;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.model.User;
import ru.irlix.partners.model.statistic.ClickCommandType;
import ru.irlix.partners.service.LogService;

@Aspect
@Component
@RequiredArgsConstructor
public class Logger {

    private final LogService logService;

    @Pointcut("execution(* ru.irlix.partners.bot.Command.getAnswer(..))")
    public void tgCall() {
    }

    @Before(value = "tgCall()")
    public void beforeTgCall(JoinPoint joinPoint) {
        if (joinPoint.getArgs().length < 2) {
            return;
        }

        String parameter = "";
        ClassifiedUpdate classifiedUpdate = (ClassifiedUpdate) joinPoint.getArgs()[0];
        User user = (User) joinPoint.getArgs()[1];
        if (CollectionUtil.isNotEmpty(classifiedUpdate.getArgs())) {
            parameter = classifiedUpdate.getArgs().get(0);
        }

        if (joinPoint.getTarget().getClass().getSimpleName().equals("TextCommand")) {
            logService.updateLastItemParameter(parameter, user);
        } else {
            logService.add(ClickCommandType.getValue(joinPoint.getTarget().getClass().getSimpleName()), parameter, user);
        }
    }

}
