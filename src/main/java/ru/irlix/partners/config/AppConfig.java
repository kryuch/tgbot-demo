package ru.irlix.partners.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import ru.irlix.partners.bot.BotComponent;
import ru.irlix.partners.bot.ClassifiedUpdateHandler;
import ru.irlix.partners.bot.SendDocumentActionListener;
import ru.irlix.partners.service.*;

@Configuration
@EnableAspectJAutoProxy
public class AppConfig {

    @Bean
    public SendDocumentActionListener sendDocumentActionListener(
            SettingService settingService,
            BotConfig botConfig,
            NewsService newsService,
            VacancyService vacancyService,
            ClassifiedUpdateHandler classifiedUpdateHandler,
            ResponseService responseService
    ) {
        SendDocumentActionListener sendDocumentActionListener = new SendDocumentActionListener(settingService);
        sendDocumentActionListener.setBotComponent(botComponent(botConfig, newsService, vacancyService, classifiedUpdateHandler));
        responseService.addPropertyChangeListener(sendDocumentActionListener);
        return sendDocumentActionListener;
    }

    @Bean
    public BotComponent botComponent(
            BotConfig botConfig,
            NewsService newsService,
            VacancyService vacancyService,
            ClassifiedUpdateHandler classifiedUpdateHandler
    ) {
        return new BotComponent(botConfig, newsService, vacancyService,  classifiedUpdateHandler);
    }

}
