package ru.irlix.partners.bot;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.commands.SetMyCommands;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.commands.BotCommand;
import org.telegram.telegrambots.meta.api.objects.commands.scope.BotCommandScopeDefault;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.irlix.partners.config.BotConfig;
import ru.irlix.partners.service.NewsService;
import ru.irlix.partners.service.VacancyService;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class BotComponent extends TelegramLongPollingBot {

    private final BotConfig botConfig;

    private final NewsService newsService;
    private final VacancyService vacancyService;
    private final ClassifiedUpdateHandler classifiedUpdateHandler;

    public BotComponent(BotConfig botConfig, NewsService newsService, VacancyService vacancyService, ClassifiedUpdateHandler classifiedUpdateHandler) {
        super(botConfig.getToken());
        this.botConfig = botConfig;
        this.newsService = newsService;
        this.vacancyService = vacancyService;
        this.classifiedUpdateHandler = classifiedUpdateHandler;

        initMenu();
    }

    @SneakyThrows
    @Override
    public void onUpdateReceived(Update update) {
        BotApiMethod<?> botApiMethod = classifiedUpdateHandler.request(new ClassifiedUpdate(update)).getBotApiMethod();
        if (botApiMethod != null) {
            execute(botApiMethod);
        } else {
            log.error("BotApiMethod is null");
        }
    }

    public void sendNews() {
        newsService.getForSend().stream().forEach(item -> {
            SendMessage newsMessage = new SendMessage();
            newsMessage.setText(item.getText());
            for (Long chatId : item.getUserIds()) {
                newsMessage.setChatId(chatId);
                try {
                    execute(newsMessage);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    public void sendVacancy() {
        vacancyService.getForSend().stream().forEach(item -> {
            List<Long> userIds = item.getUserIds();
            if (userIds != null && !userIds.isEmpty()) {
                SendMessage vacancy = new SendMessage();
                vacancy.setText(item.getText());
                vacancy.setReplyMarkup(item.getInlineKeyboardMarkup());
                vacancy.setChatId(userIds.get(0));

                try {
                    execute(vacancy);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    /**
     * метод необходим для возврата пользователей к боту (оповещает раз в две недели)
     *
     * @param sendMessageList письма для рассылки пользователям
     */
    public void sendComeBackMessage(List<SendMessage> sendMessageList) {
        for (SendMessage sendMessage : sendMessageList) {
            try {
                execute(sendMessage);
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public String getBotUsername() {
        return botConfig.getBotName();
    }

    private void initMenu() {
        List<BotCommand> listOfCommands = new ArrayList<>();
        listOfCommands.add(new BotCommand("/start", "Регистрация в боте"));
        listOfCommands.add(new BotCommand("/vacancies", "Посмотреть список вакансий"));
        listOfCommands.add(new BotCommand("/help", "Помощь"));
        listOfCommands.add(new BotCommand("/edit", "Изменить данные профиля"));
        listOfCommands.add(new BotCommand("/feedback", "Написать отзыв"));
        listOfCommands.add(new BotCommand("/subscribe", "Подписка на технологии"));
        try {
            this.execute(new SetMyCommands(listOfCommands, new BotCommandScopeDefault(), null));
        } catch (TelegramApiException e) {
            log.error("Error setting bot's command list: " + e.getMessage());
        }
    }
}