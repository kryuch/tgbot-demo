package ru.irlix.partners.model;

public enum RegisterStateValue {

    REGISTER_OPENED("registerOpened", "открыл бота, начало регистрации"),
    REGISTER_SUCCESS("registerSuccess", "регистрация успешна"),
    WAIT_ORGANIZATION("waitOrganization", "ожидание ввода организации"),
    WAIT_EMAIL("waitEmail", "ожидание ввода mail адреса"),
    SKIP_REGISTER("skipRegister", "пользователь пропустил регистрацию");

    final String enValue;
    final String ruValue;

    RegisterStateValue(String enValue, String ruValue) {
        this.enValue = enValue;
        this.ruValue = ruValue;
    }

    public String getEnValue() {
        return enValue;
    }

    public String getRuValue() {
        return ruValue;
    }
}
