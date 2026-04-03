package ru.irlix.partners.bot.e2e;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import ru.irlix.partners.bot.BotComponent;
import ru.irlix.partners.bot.util.DefaultGenerator;

@Component
public class Step {

    void successRegisterStep(Update testUpdate, BotComponent botComponent) {
        testUpdate.getMessage().setText("/start");
        botComponent.onUpdateReceived(testUpdate);
        testUpdate.getMessage().setText("test_name_organization");
        botComponent.onUpdateReceived(testUpdate);
        testUpdate.getMessage().setText("test_mail@mail.ru");
        botComponent.onUpdateReceived(testUpdate);
    }

    void badRegisterMailStep(Update testUpdate, BotComponent botComponent) {
        testUpdate.getMessage().setText("/start");
        botComponent.onUpdateReceived(testUpdate);
        testUpdate.getMessage().setText("test_name_organization");
        botComponent.onUpdateReceived(testUpdate);
        testUpdate.getMessage().setText("BAD_MAIL");
        botComponent.onUpdateReceived(testUpdate);
    }

    void skipRegisterStep(Update testUpdate, BotComponent botComponent, DefaultGenerator defaultGenerator) {
        testUpdate.getMessage().setText("/start");
        botComponent.onUpdateReceived(testUpdate);
        testUpdate = defaultGenerator.getDefaultCallbackUpdate("skipRegister", testUpdate.getMessage());
        botComponent.onUpdateReceived(testUpdate);
    }

    void waitEditUserAccountData(Update testUpdate, BotComponent botComponent,
                                 DefaultGenerator defaultGenerator, String fieldName) {
        testUpdate.getMessage().setText("/edit");
        botComponent.onUpdateReceived(testUpdate);
        testUpdate = defaultGenerator.getDefaultCallbackUpdate("requestField " + fieldName, testUpdate.getMessage());
        botComponent.onUpdateReceived(testUpdate);
    }

    void successEditUserAccountData(Update testUpdate, BotComponent botComponent,
                                    DefaultGenerator defaultGenerator, String fieldName, String value) {
        waitEditUserAccountData( testUpdate,  botComponent, defaultGenerator,fieldName);
        testUpdate.getMessage().setText(value);
        botComponent.onUpdateReceived(testUpdate);
    }
}
