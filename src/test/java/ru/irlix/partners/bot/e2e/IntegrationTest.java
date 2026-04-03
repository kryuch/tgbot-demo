package ru.irlix.partners.bot.e2e;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.telegram.telegrambots.meta.api.objects.Chat;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.User;
import ru.irlix.partners.PartnersApplicationTests;
import ru.irlix.partners.bot.BotComponent;
import ru.irlix.partners.bot.ClassifiedUpdate;
import ru.irlix.partners.bot.util.DefaultGenerator;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.service.UserService;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class IntegrationTest extends PartnersApplicationTests {

    @Autowired
    private BotComponent botComponent;

    @Autowired
    private UserService userService;

    private DefaultGenerator defaultGenerator;
    private Step step;

    private Update testUpdate;


    @BeforeEach
    void setUp() {
        defaultGenerator = new DefaultGenerator();

        User testUser = defaultGenerator.getDefaultUser();

        Chat testChat = defaultGenerator.getDefaultChat();

        Message testMessage = defaultGenerator.getDefaultMessage(testUser, testChat);
        step = new Step();

        testUpdate = defaultGenerator.getDefaultUpdate(testMessage);
    }

    @Test
    @Order(1)
    @DisplayName("тест на возможность пропуска регистрации")
    void testRegisterSkip() {
        step.skipRegisterStep(testUpdate, botComponent, defaultGenerator);

        assertThat(userService.findUserByUpdate(new ClassifiedUpdate(testUpdate)).getState().getRegValue())
                .isEqualTo(RegisterStateValue.SKIP_REGISTER);
    }

    @Test
    @DisplayName("тест на валидацию mail прохождения регистрации")
    @Order(2)
    void testRegisterIbvalidateMail() {
        step.badRegisterMailStep(testUpdate, botComponent);

        assertThat(userService.findUserByUpdate(new ClassifiedUpdate(testUpdate)).getState().getRegValue())
                .isEqualTo(RegisterStateValue.WAIT_EMAIL);
    }

    @Test
    @Order(3)
    @DisplayName("тест успешного прохождения регистрации")
    void testRegisterSuccess() {
        step.successRegisterStep(testUpdate, botComponent);

        assertThat(userService.findUserByUpdate(new ClassifiedUpdate(testUpdate)).getState().getRegValue())
                .isEqualTo(RegisterStateValue.REGISTER_SUCCESS);
    }


    @DisplayName("тест на статус ожидания изменения")
    @ParameterizedTest
    @ValueSource(strings = {"firstname", "lastname", "organisation", "email"})
    void testWaitEditUserAccountData(String fieldName) {
        step.waitEditUserAccountData(testUpdate, botComponent, defaultGenerator, fieldName);

        assertThat(userService.findUserByUpdate(new ClassifiedUpdate(testUpdate)).getState().getValue())
                .isEqualTo("WAIT_UPDATE_" + fieldName.toUpperCase());
    }

    @Test
    @DisplayName("тест на валидное изменения email пользователя")
    void tesEditUserEmailSuccess() {
        step.successRegisterStep(testUpdate, botComponent);
        step.successEditUserAccountData(testUpdate, botComponent, defaultGenerator,
                "email", "Test_mail@mail.ru");

        assertThat(userService.findUserByUpdate(new ClassifiedUpdate(testUpdate)).getEmail())
                .isEqualTo("Test_mail@mail.ru");
    }

    @Test
    @DisplayName("тест на валидное изменения фамилии пользователя")
    void tesEditUserLastnameSuccess() {
        step.successRegisterStep(testUpdate, botComponent);
        step.successEditUserAccountData(testUpdate, botComponent, defaultGenerator,
                "lastname", "TestLastname");

        assertThat(userService.findUserByUpdate(new ClassifiedUpdate(testUpdate)).getLastname())
                .isEqualTo("TestLastname");
    }

    @Test
    @DisplayName("тест на валидное изменения организации пользователя")
    void tesEditUserOrganisationSuccess() {
        step.successRegisterStep(testUpdate, botComponent);
        step.successEditUserAccountData(testUpdate, botComponent, defaultGenerator,
                "organisation", "TestORGName");

        assertThat(userService.findUserByUpdate(new ClassifiedUpdate(testUpdate)).getOrganisation())
                .isEqualTo("TestORGName");
    }

}