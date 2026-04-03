package ru.irlix.partners.model;

import lombok.Data;
import ru.irlix.partners.util.FieldTranslation;

@Data
public class User extends BaseModel {

    private Long id;

    @FieldTranslation("Имя пользователя")
    private String firstname;

    @FieldTranslation("Фамилия пользователя")
    private String lastname;

    @FieldTranslation("Наименование организации")
    private String organisation;

    private Long telegramId;

    private String username;

    @FieldTranslation("Почтовый адрес организации")
    private String email;

    private Long permissions;

    private State state;

    private Integer stateid;

    @FieldTranslation("Получение уведомлений")
    private boolean comebackFlag = true;

    public String getName() {
        return firstname + " " + lastname + " (" + username + ")";
    }
}