package ru.irlix.partners.bot.util;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Chat;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.User;
import ru.irlix.partners.data.entity.UserEntity;

import java.util.Random;

@Component
public class DefaultGenerator {

    private final Random random = new Random();


    /**
     * @return дефолтный пользователь
     * @apiNote метод возращает дефолтного пользователя, от которого приходит какое-либо сообщение
     */
    public User getDefaultUser() {
        return new User(568069752L,
                "Роман",
                false,
                "Вороновский",
                "v_d_roman",
                "ru",
                null,
                null,
                null,
                null,
                null);
    }

    /**
     * @return дефолтный userEntity
     * @apiNote метод возращает userEntity
     */
    public UserEntity getDefaultUserEntity() {
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setFirstname("Danil");
        userEntity.setLastname("Panfilov");
        userEntity.setOrganisation("asdfw");
        userEntity.setTelegramId(1231243543112L);
        userEntity.setUsername("@Panfilove26");
        userEntity.setEmail("asdf@mail.ru");
        userEntity.setPermissions(0L);
        return userEntity;
    }

    /**
     * @return дефолтный чат
     * @apiNote метод возращает дефолтный чат, от которого приходит какое-либо сообщение
     */
    public Chat getDefaultChat() {
        return new Chat(568069752L, "private", null, "Роман",
                "Вороновский", "v_d_roman", null, null,
                null, null, null, null,
                null, null, null, null, null,
                null, null, null,
                null, null, null,
                null, null, null,
                null, null, null);
    }

    /**
     * @param testUser пользователь,который отправлял сообщение
     * @param testChat чат, в который была реализована отправка сообщений
     * @return дефолтное сообщение
     * @apiNote метод возращает полную модель сообщения, которую отправил пользователь
     */
    public Message getDefaultMessage(User testUser, Chat testChat) {
        Message resultMessage = new Message();
        resultMessage.setMessageId(random.nextInt(100, 10000));
        resultMessage.setDate(1707467459);
        resultMessage.setFrom(testUser);
        resultMessage.setChat(testChat);
        resultMessage.setText("Test message");//todo в зависимости от теста изменять на своё
        return resultMessage;
    }

    /**
     * @param testMessage полное сообщение полученное от пользователя
     * @return апдейт
     * @apiNote метод возращает апдейт дествие, которое обрабатывается различными хэндлерами и от которого зависит поведение бота
     */
    public Update getDefaultUpdate(Message testMessage) {
        Update resultUpdate = new Update();
        resultUpdate.setUpdateId(random.nextInt(10000, 300000));
        resultUpdate.setMessage(testMessage);
        return resultUpdate;
    }


    /**
     * @param data дата коллбэк метода
     * @return апдейт
     * @apiNote метод возращает апдейт дествие, которое обрабатывается различными хэндлерами и от которого зависит поведение бота
     */
    public Update getDefaultCallbackUpdate(String data, Message testMessage) {
        Update resultUpdate = new Update();
        resultUpdate.setUpdateId(random.nextInt(10000, 300000));

        CallbackQuery callbackQuery = new CallbackQuery();
        callbackQuery.setId(String.valueOf(random.nextInt(10000, 300000)));
        callbackQuery.setData(data);
        callbackQuery.setFrom(testMessage.getFrom());
        callbackQuery.setMessage(testMessage);

        resultUpdate.setCallbackQuery(callbackQuery);
        return resultUpdate;
    }
}
