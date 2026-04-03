package ru.irlix.partners.model.statistic;

import java.util.Arrays;

public enum ClickCommandType {

    VACANCIES("VacancyCommand", "запрос всех вакансий"),
    TECHNOLOGY_VACANCIES("TechnologyCallback", "запрос вакансий по технологии"),
    VACANCY("VacancyCallback", "запрос конкретной вакансии"),
    VACANCY_CV("RequestCVCallback", "выбор отправки CV на вакансию"),
    SEND_DOCUMENT("SendDocumentAction", "отправка документа"),
    FEEDBACK("FeedBackCommand", "написание отзыва"),
    EDIT("UserEditCommand", "редактирование профиля"),
    SUBSCRIPTION("SubscribeCommand", "просмотр подписок"),
    SUBSCRIBE("SubscribeCallback", "изменение подписки"),
    OTHER("other", "прочее");

    final String name;
    final String description;

    ClickCommandType(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public static ClickCommandType getValue(String name) {
        return Arrays.stream(ClickCommandType.values())
                .filter(item -> item.getName().equals(name))
                .findFirst().orElse(ClickCommandType.OTHER);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
