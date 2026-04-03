package ru.irlix.partners.bot;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.irlix.partners.model.Response;
import ru.irlix.partners.model.Setting;
import ru.irlix.partners.service.SettingService;

import javax.annotation.PostConstruct;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

@Component
@RequiredArgsConstructor
public class SendDocumentActionListener implements PropertyChangeListener {

    private final SettingService settingService;
    private BotComponent botComponent;

    private final String TG_USER_CODE = "tg_user";

    @Autowired
    public void setBotComponent(BotComponent botComponent) {
       this.botComponent = botComponent;
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {

        Response response = (Response) evt.getNewValue();

        Setting setting = settingService.getByCode(TG_USER_CODE);
        SendMessage sendMessage = new SendMessage();
        sendMessage.setText(
                "Пользователь " + response.getUser().getName()
                        + " откликнулся на вакансию " + response.getVacancy().getTitle()
        );
        sendMessage.setChatId(setting.getValue());

        try {
            botComponent.execute(sendMessage);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}
