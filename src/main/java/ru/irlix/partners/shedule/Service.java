package ru.irlix.partners.shedule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.irlix.partners.bot.BotComponent;

@Component
public class Service {

    @Autowired
    BotComponent botComponent;

    @Scheduled(cron = "${cron.expression}")
    public void buildNewsStatus(){
        botComponent.sendNews();
    }
    @Scheduled(cron = "${cron.expression}")
    public void buildVacancyStatus(){
        botComponent.sendVacancy();
    }
}
